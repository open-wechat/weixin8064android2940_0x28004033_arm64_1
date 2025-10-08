package com.tencent.mm.vfs;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import android.system.StructTimespec;
import com.tencent.stubs.logger.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class h4 extends a {

    /* renamed from: e */
    public final String f199661e;

    /* renamed from: f */
    public boolean f199662f;

    /* renamed from: g */
    public final /* synthetic */ NativeFileSystem f199663g;

    public h4(NativeFileSystem nativeFileSystem, String str) throws IOException {
        String absolutePath;
        this.f199663g = nativeFileSystem;
        if (str.isEmpty()) {
            absolutePath = "";
        } else {
            Pattern pattern = e8.f199603a;
            File file = new File(str);
            try {
                absolutePath = file.getCanonicalPath();
            } catch (IOException unused) {
                absolutePath = file.getAbsolutePath();
            }
        }
        String str2 = absolutePath.equals("/") ? "" : absolutePath;
        this.f199661e = str2;
        if (str2.isEmpty()) {
            this.f199662f = true;
            return;
        }
        File file2 = new File(str2);
        if (file2.isDirectory()) {
            this.f199662f = true;
            return;
        }
        if (file2.exists()) {
            Log.e("VFS.NativeFileSystem", "Base directory exists but is not a directory, delete and proceed.Base path: " + file2.getPath());
            file2.delete();
        }
        this.f199662f = false;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean B(String str) {
        String strZ = z(str, false);
        return strZ != null && new File(strZ).exists();
    }

    @Override // com.tencent.mm.vfs.a
    public boolean E(String str, q2 q2Var, String str2) {
        if ((q2Var.p() & 2) != 0) {
            String strZ = q2Var.z(str2, false);
            String strZ2 = z(str, true);
            if (strZ != null && strZ2 != null) {
                return z3.a(strZ, strZ2);
            }
        }
        return false;
    }

    public final x1 H(File file) throws ErrnoException {
        long j16;
        String path = file.getPath();
        String str = this.f199661e;
        if (!path.startsWith(str)) {
            throw new RuntimeException("Illegal file: " + file + " (base: " + str + ")");
        }
        String strSubstring = file.getPath().length() == str.length() ? "" : file.getPath().substring(str.length() + 1);
        String name = file.getName();
        int i16 = Build.VERSION.SDK_INT;
        String path2 = file.getPath();
        try {
            StructStat structStatLstat = Os.lstat(path2);
            if (structStatLstat == null) {
                return null;
            }
            StructStat structStatStat = OsConstants.S_ISLNK(structStatLstat.st_mode) ? Os.stat(path2) : structStatLstat;
            if (i16 >= 27) {
                StructTimespec structTimespec = structStatLstat.st_mtim;
                j16 = (structTimespec.tv_sec * 1000) + (structTimespec.tv_nsec / 1000000);
            } else {
                j16 = structStatLstat.st_mtime * 1000;
            }
            return new x1(this, strSubstring, name, structStatStat.st_size, 512 * structStatLstat.st_blocks, j16, OsConstants.S_ISDIR(structStatStat.st_mode));
        } catch (ErrnoException unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public InputStream a(String str) throws FileNotFoundException {
        String strZ = z(str, false);
        if (strZ == null) {
            throw new FileNotFoundException("Invalid path: ".concat(str));
        }
        try {
            return new f4(strZ);
        } catch (Exception e16) {
            throw NativeFileSystem.c(e16);
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws FileNotFoundException {
        String strZ = z(str, true);
        if (strZ == null) {
            throw new FileNotFoundException("Invalid path: ".concat(str));
        }
        try {
            return new FileOutputStream(strZ, z16);
        } catch (Exception e16) {
            throw NativeFileSystem.c(e16);
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        String strZ = z(str, false);
        if (strZ == null) {
            return false;
        }
        boolean z17 = str.isEmpty() || str.equals("/");
        File file = new File(strZ);
        if (!file.isDirectory()) {
            return false;
        }
        boolean zF = z16 ? NativeFileSystem.f(file) : file.delete();
        if (z17 && zF) {
            this.f199662f = false;
        }
        return zF;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean e(String str) {
        String strZ = z(str, false);
        if (strZ == null) {
            return false;
        }
        return new File(strZ).delete();
    }

    public boolean equals(Object obj) {
        if (obj instanceof h4) {
            if (this.f199661e.equals(((h4) obj).f199661e)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public o2 g(String str) {
        try {
            StatFs statFs = new StatFs(z(str, false));
            o2 o2Var = new o2();
            o2Var.f199788a = statFs.getBlockSizeLong();
            o2Var.f199789b = statFs.getAvailableBlocksLong();
            long blockCountLong = statFs.getBlockCountLong();
            long j16 = o2Var.f199789b;
            long j17 = o2Var.f199788a;
            o2Var.f199790c = j16 * j17;
            o2Var.f199791d = blockCountLong * j17;
            return o2Var;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) throws FileNotFoundException {
        String strZ = z(str, true);
        if (strZ == null) {
            throw new FileNotFoundException("Invalid path: ".concat(str));
        }
        try {
            return new FileOutputStream(strZ, z16).getChannel();
        } catch (Exception e16) {
            throw NativeFileSystem.c(e16);
        }
    }

    public int hashCode() {
        return h4.class.hashCode() ^ this.f199661e.hashCode();
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        String strZ = z(str, false);
        if (strZ == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path pathA = c4.a(strZ);
            if (pathA == null) {
                return null;
            }
            return new a4(pathA, this);
        }
        File file = new File(strZ);
        String[] list = file.list();
        if (list == null) {
            return null;
        }
        return new j65.l(Arrays.asList(list), new g4(this, file), null, false);
    }

    @Override // com.tencent.mm.vfs.q2
    public x1 m(String str) {
        String strZ = z(str, false);
        if (strZ == null) {
            return null;
        }
        return H(new File(strZ));
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        String strZ = z(str, true);
        if (strZ == null) {
            return false;
        }
        return new File(strZ).setLastModified(j16);
    }

    @Override // com.tencent.mm.vfs.q2
    public int p() {
        return 31;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean t(String str) throws IOException {
        Path path;
        String strZ = z(str, true);
        if (strZ == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return new File(strZ).mkdirs();
        }
        try {
            path = Paths.get(strZ, new String[0]);
        } catch (Exception e16) {
            Log.e("VFS.NativeFileSystem", e16, "Cannot create directory.");
        }
        if (Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
            return false;
        }
        Files.createDirectories(path, new FileAttribute[0]);
        return true;
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return this.f199661e;
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws FileNotFoundException {
        String strZ = z(str, false);
        if (strZ == null) {
            throw new FileNotFoundException("Invalid path: ".concat(str));
        }
        try {
            return new FileInputStream(strZ).getChannel();
        } catch (Exception e16) {
            throw NativeFileSystem.c(e16);
        }
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) throws FileNotFoundException {
        String strZ = z(str, true);
        if (strZ == null) {
            throw new FileNotFoundException("Invalid path: ".concat(str));
        }
        try {
            return ParcelFileDescriptor.open(new File(strZ), NativeFileSystem.d(str2));
        } catch (Exception e16) {
            throw NativeFileSystem.c(e16);
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199663g;
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        String strZ = z(str, false);
        if (strZ == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path pathA = c4.a(strZ);
            if (pathA == null) {
                return null;
            }
            return new b4(pathA, this);
        }
        String[] list = new File(strZ).list();
        if (list == null) {
            return null;
        }
        return Arrays.asList(list);
    }

    @Override // com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        String str2 = this.f199661e;
        if (str2 == null) {
            throw new IllegalStateException("Base path cannot be resolved: " + this.f199663g.f199423e);
        }
        if (z16 && !this.f199662f) {
            new File(str2).mkdirs();
            this.f199662f = true;
        }
        if (str.isEmpty()) {
            return str2;
        }
        return str2 + '/' + str;
    }
}
