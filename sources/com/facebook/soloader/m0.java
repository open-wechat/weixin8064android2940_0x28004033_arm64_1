package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class m0 extends f {

    /* renamed from: c, reason: collision with root package name */
    public final Context f25677c;

    /* renamed from: d, reason: collision with root package name */
    public String f25678d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f25679e;

    public m0(Context context, String str) {
        super(i(context, str), 1);
        this.f25679e = new HashMap();
        this.f25677c = context;
    }

    public static File i(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    public static void m(File file, byte b16) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.write(b16);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th8) {
                    th6.addSuppressed(th8);
                }
                throw th7;
            }
        }
    }

    @Override // com.facebook.soloader.f, com.facebook.soloader.d0
    public int a(String str, int i16, StrictMode.ThreadPolicy threadPolicy) {
        int iC;
        synchronized (h(str)) {
            iC = c(str, i16, this.f25651a, threadPolicy);
        }
        return iC;
    }

    @Override // com.facebook.soloader.d0
    public void b(int i16) throws IOException {
        File file = this.f25651a;
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException("cannot mkdir: " + file);
        }
        t tVar = new t(new File(file, "dso_lock"));
        try {
            Objects.toString(file);
            if (k(tVar, i16, g())) {
                tVar = null;
            } else {
                Objects.toString(file);
            }
            if (tVar != null) {
                return;
            }
            Objects.toString(file);
        } finally {
            Objects.toString(file);
            tVar.close();
        }
    }

    public final void d(g0[] g0VarArr) throws IOException {
        File file = this.f25651a;
        String[] list = file.list();
        if (list == null) {
            throw new IOException("unable to list directory " + file);
        }
        for (String str : list) {
            if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_deps") && !str.equals("dso_manifest")) {
                boolean z16 = false;
                for (int i16 = 0; !z16 && i16 < g0VarArr.length; i16++) {
                    if (g0VarArr[i16].f25659d.equals(str)) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    File file2 = new File(file, str);
                    file2.toString();
                    e0.a(file2);
                }
            }
        }
    }

    public final void e(i0 i0Var, byte[] bArr) throws IOException {
        File file = this.f25651a;
        String str = ((k0) i0Var).f25673d.f25659d;
        try {
            if (file.setWritable(true)) {
                f(i0Var, bArr);
            } else {
                throw new IOException("cannot make directory writable for us: " + file);
            }
        } finally {
            if (!file.setWritable(false)) {
                file.getCanonicalPath();
            }
        }
    }

    public final void f(i0 i0Var, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile;
        File file = new File(this.f25651a, ((k0) i0Var).f25673d.f25659d);
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (file.exists() && !file.setWritable(true)) {
                    file.toString();
                }
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (IOException unused) {
                    file.toString();
                    e0.a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                }
                randomAccessFile2 = randomAccessFile;
                int iAvailable = ((k0) i0Var).f25674e.available();
                if (iAvailable > 1) {
                    SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile2.getFD(), iAvailable);
                }
                k0 k0Var = (k0) i0Var;
                int i16 = 0;
                while (i16 < Integer.MAX_VALUE) {
                    int i17 = k0Var.f25674e.read(bArr, 0, Math.min(bArr.length, Integer.MAX_VALUE - i16));
                    if (i17 == -1) {
                        break;
                    }
                    randomAccessFile2.write(bArr, 0, i17);
                    i16 += i17;
                }
                randomAccessFile2.setLength(randomAccessFile2.getFilePointer());
                if (file.setExecutable(true, false)) {
                    if (!file.setWritable(false)) {
                        file.toString();
                    }
                    randomAccessFile2.close();
                } else {
                    throw new IOException("cannot make file executable: " + file);
                }
            } catch (IOException e16) {
                e0.a(file);
                throw e16;
            }
        } catch (Throwable th6) {
            if (!file.setWritable(false)) {
                file.toString();
            }
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th6;
        }
    }

    public byte[] g() {
        Parcel parcelObtain = Parcel.obtain();
        l0 l0VarJ = j();
        try {
            g0[] g0VarArr = l0VarJ.a().f25664a;
            parcelObtain.writeByte((byte) 1);
            parcelObtain.writeInt(g0VarArr.length);
            for (int i16 = 0; i16 < g0VarArr.length; i16++) {
                parcelObtain.writeString(g0VarArr[i16].f25659d);
                parcelObtain.writeString(g0VarArr[i16].f25660e);
            }
            l0VarJ.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                if (l0VarJ != null) {
                    try {
                        l0VarJ.close();
                    } catch (Throwable th8) {
                        th6.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        }
    }

    public final Object h(String str) {
        Object obj;
        synchronized (this.f25679e) {
            obj = ((HashMap) this.f25679e).get(str);
            if (obj == null) {
                obj = new Object();
                ((HashMap) this.f25679e).put(str, obj);
            }
        }
        return obj;
    }

    public abstract l0 j();

    public final boolean k(t tVar, int i16, byte[] bArr) throws IOException {
        byte b16;
        h0 h0VarA;
        File file = this.f25651a;
        File file2 = new File(file, "dso_state");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            b16 = randomAccessFile.readByte();
        } catch (EOFException unused) {
        } catch (Throwable th6) {
            try {
                throw th6;
            } finally {
            }
        }
        if (b16 != 1) {
            Objects.toString(file);
            b16 = 0;
        }
        randomAccessFile.close();
        File file3 = new File(file, "dso_deps");
        randomAccessFile = new RandomAccessFile(file3, "rw");
        try {
            int length = (int) randomAccessFile.length();
            if (randomAccessFile.read(new byte[length]) != length) {
                b16 = 0;
            }
            if (!Arrays.equals(r6, bArr)) {
                b16 = 0;
            }
            if (b16 == 0 || (i16 & 2) != 0) {
                m(file2, (byte) 0);
                l0 l0VarJ = j();
                try {
                    h0VarA = l0VarJ.a();
                    try {
                        l(b16, h0VarA, l0VarJ.b());
                        l0VarJ.close();
                    } finally {
                    }
                } finally {
                }
            } else {
                h0VarA = null;
            }
            randomAccessFile.close();
            if (h0VarA == null) {
                return false;
            }
            f0 f0Var = new f0(this, file3, bArr, h0VarA, file2, tVar);
            if ((i16 & 1) != 0) {
                new Thread(f0Var, "SoSync:" + file.getName()).start();
            } else {
                f0Var.run();
            }
            return true;
        } catch (Throwable th62) {
            try {
                throw th62;
            } finally {
            }
        }
    }

    public final void l(byte b16, h0 h0Var, j0 j0Var) throws IOException {
        h0 h0VarA;
        File file = this.f25651a;
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "dso_manifest"), "rw");
        if (b16 == 1) {
            try {
                try {
                    h0VarA = h0.a(randomAccessFile);
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th8) {
                            th6.addSuppressed(th8);
                        }
                        throw th7;
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            h0VarA = null;
        }
        if (h0VarA == null) {
            h0VarA = new h0(new g0[0]);
        }
        d(h0Var.f25664a);
        byte[] bArr = new byte[32768];
        while (j0Var.a()) {
            i0 i0VarB = j0Var.b();
            boolean z16 = true;
            int i16 = 0;
            while (z16) {
                try {
                    g0[] g0VarArr = h0VarA.f25664a;
                    if (i16 >= g0VarArr.length) {
                        break;
                    }
                    if (g0VarArr[i16].f25659d.equals(((k0) i0VarB).f25673d.f25659d) && h0VarA.f25664a[i16].f25660e.equals(((k0) i0VarB).f25673d.f25660e)) {
                        z16 = false;
                    }
                    i16++;
                } finally {
                }
            }
            if (!new File(file, ((k0) i0VarB).f25673d.f25659d).exists()) {
                z16 = true;
            }
            if (z16) {
                e(i0VarB, bArr);
            }
            ((k0) i0VarB).close();
        }
        randomAccessFile.close();
    }
}
