package vn;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.zip.CRC32;

/* loaded from: classes8.dex */
public class u0 extends q0 {

    /* renamed from: g */
    public static final Set f384918g = new HashSet();

    /* renamed from: d */
    public final int f384919d;

    /* renamed from: e */
    public final File f384920e;

    /* renamed from: f */
    public final v0 f384921f;

    public u0(String str, int i16) {
        super(null);
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("id is null or empty.");
        }
        if (i16 <= 0) {
            throw new IllegalArgumentException("cacheFileCount is less or equal than zero.");
        }
        HashSet hashSet = (HashSet) f384918g;
        if (hashSet.contains(str)) {
            throw new IllegalArgumentException("name: " + str + " is duplicated.");
        }
        hashSet.add(str);
        String string = UUID.nameUUIDFromBytes(str.getBytes(Charset.forName(rv.f32703b))).toString();
        this.f384919d = i16;
        v0 v0Var = new v0(str);
        this.f384921f = v0Var;
        synchronized (this) {
            try {
                v0Var.a();
                File file = new File(a3.f181960a.getFilesDir().getParentFile(), ".auth_cache/" + string);
                this.f384920e = file;
                if (!file.exists() && !file.mkdirs()) {
                    m2.e("MicroMsg.DeviceInfo", "[-] Fail to make base dir: %s", file.getAbsolutePath());
                }
                v0Var.c();
            } catch (Throwable th6) {
                this.f384921f.c();
                throw th6;
            }
        }
    }

    @Override // vn.q0
    public synchronized String b() {
        try {
            this.f384921f.a();
            if (!this.f384920e.exists()) {
                m2.e("MicroMsg.DeviceInfo", "[-] Base dir does not exist, base cache will return defValue.", null);
                return null;
            }
            int i16 = this.f384919d;
            int i17 = 0;
            for (int i18 = 0; i18 < this.f384919d; i18++) {
                File file = new File(this.f384920e, String.valueOf(i18));
                if (file.exists()) {
                    String strG = g(file);
                    if (strG != null) {
                        return strG;
                    }
                    i17++;
                } else {
                    i16--;
                }
            }
            if (i17 > 0) {
                f(i17 == i16);
            }
            m2.s("MicroMsg.DeviceInfo", "[!] Cache missed, base cache will return defValue.", null);
            return null;
        } catch (Throwable th6) {
            try {
                m2.n("MicroMsg.DeviceInfo", th6, "[-] Exception occurred when fetch value, base cache will return defValue.", new Object[0]);
                return null;
            } finally {
                this.f384921f.c();
            }
        }
    }

    @Override // vn.q0
    public synchronized void c(String str) {
        int i16;
        try {
            this.f384921f.a();
            if (!this.f384920e.exists()) {
                m2.e("MicroMsg.DeviceInfo", "[-] Base dir does not exist, skip rest logic.", null);
                e();
                return;
            }
            int i17 = 0;
            int i18 = 0;
            while (true) {
                i16 = this.f384919d;
                if (i17 >= i16) {
                    break;
                }
                File file = new File(this.f384920e, String.valueOf(i17));
                if (file.isDirectory()) {
                    m2.s("MicroMsg.DeviceInfo", "[!] Cache file %s is occupied by a directory, try to delete it first.", null);
                    file.delete();
                }
                if (!h(file, str)) {
                    i18++;
                }
                i17++;
            }
            if (i18 == i16) {
                e();
            }
        } finally {
            this.f384921f.c();
        }
    }

    public void e() {
    }

    public void f(boolean z16) {
    }

    public final String g(File file) {
        BufferedReader bufferedReader;
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader);
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedReader = null;
            fileReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                m2.s("MicroMsg.DeviceInfo", "[-] Illegal cached data. Maybe reset before.", null);
            } else {
                int iLastIndexOf = line.lastIndexOf(44);
                if (iLastIndexOf < 0) {
                    m2.e("MicroMsg.DeviceInfo", "[-] Illegal cached data.", null);
                } else {
                    String strSubstring = line.substring(0, iLastIndexOf);
                    String strSubstring2 = line.substring(iLastIndexOf + 1);
                    CRC32 crc32 = new CRC32();
                    crc32.update(strSubstring.getBytes(Charset.forName(rv.f32703b)));
                    if (crc32.getValue() == Long.parseLong(strSubstring2)) {
                        return strSubstring;
                    }
                    m2.e("MicroMsg.DeviceInfo", "[-] crc32 of data mismatch.", null);
                }
            }
        } catch (Throwable th8) {
            th = th8;
            try {
                m2.n("MicroMsg.DeviceInfo", th, "[-] Exception occurred when read from cache file.", new Object[0]);
                return null;
            } finally {
                x8.v1(bufferedReader);
                x8.v1(fileReader);
            }
        }
        return null;
    }

    public final boolean h(File file, String str) {
        PrintWriter printWriter = null;
        try {
            if (str == null) {
                if (file.exists()) {
                    new PrintWriter(new FileWriter(file)).close();
                }
                boolean z16 = x8.f182599a;
                return true;
            }
            PrintWriter printWriter2 = new PrintWriter(new FileWriter(file));
            try {
                CRC32 crc32 = new CRC32();
                crc32.update(str.getBytes(Charset.forName(rv.f32703b)));
                printWriter2.print(str + "," + crc32.getValue());
                x8.v1(printWriter2);
                return true;
            } catch (Throwable th6) {
                th = th6;
                printWriter = printWriter2;
                try {
                    m2.n("MicroMsg.DeviceInfo", th, "[-] Exception occurred when store value to file: %s", file.getAbsolutePath());
                    return false;
                } finally {
                    x8.v1(printWriter);
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
