package ft2;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.StatFs;
import android.preference.PreferenceManager;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import wq4.kp3;
import wq4.lp3;

/* loaded from: classes8.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public int f233513a;

    /* renamed from: b, reason: collision with root package name */
    public final r6 f233514b;

    /* renamed from: c, reason: collision with root package name */
    public SparseArray f233515c;

    /* renamed from: d, reason: collision with root package name */
    public SparseArray f233516d;

    /* renamed from: e, reason: collision with root package name */
    public int f233517e;

    public s0() {
        long blockCountLong;
        this.f233513a = 5;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(a3.f181960a);
        if (defaultSharedPreferences.getInt("com.tencent.mm.plugin.gallery.cache.cache-up-to-date", 0) == 0) {
            defaultSharedPreferences.edit().putInt("com.tencent.mm.plugin.gallery.cache.cache-up-to-date", 1).apply();
            String str = vj0.b.D() + "diskcache";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DiskCache", str, null);
            w6.f(str);
        }
        try {
            StatFs statFs = new StatFs(vj0.b.f0());
            blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Exception unused) {
            blockCountLong = 0;
        }
        int i16 = (int) (((blockCountLong / 1024.0f) / 1024.0f) / 1024.0f);
        if (i16 < 64) {
            this.f233513a = 5;
        } else if (i16 < 128) {
            this.f233513a = 10;
        }
        int i17 = PreferenceManager.getDefaultSharedPreferences(a3.f181960a).getInt("com.tencent.mm.plugin.gallery.cache.cache-file-num", 0);
        if (i17 == 0 || i17 != this.f233513a) {
            String strE = e();
            if (strE != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DiskCache", "cache path: %s.", strE);
                w6.f(strE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "shared storage is not currently available.", null);
            }
        }
        PreferenceManager.getDefaultSharedPreferences(a3.f181960a).edit().putInt("com.tencent.mm.plugin.gallery.cache.cache-file-num", this.f233513a).apply();
        String strE2 = e();
        if (strE2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DiskCache", "use old dir!!!", null);
            strE2 = vj0.b.D() + "diskcache";
        }
        r6 r6Var = x8.K0(strE2) ? null : new r6(strE2);
        if (r6Var == null) {
            throw new IllegalArgumentException("save dir is null");
        }
        if (!r6Var.w()) {
            r6Var.H();
            r6Var.o();
        }
        this.f233514b = r6Var;
        this.f233516d = new SparseArray();
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "want close %s fail: %s", closeable.getClass().getName(), e16.getMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e16, "", new Object[0]);
            }
        }
    }

    public final void b() throws IOException {
        SparseArray sparseArray = this.f233515c;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return;
        }
        for (int i16 = 0; i16 < this.f233515c.size(); i16++) {
            a((RandomAccessFile) this.f233515c.valueAt(i16));
        }
        this.f233515c.clear();
    }

    public final void c(int i16) {
        SparseArray sparseArray = this.f233515c;
        if (sparseArray == null || sparseArray.size() <= 0) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f233515c == null);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DiskCache", "file map is invalid, is null? [%s]", objArr);
            return;
        }
        r6 r6Var = this.f233514b;
        if (i16 < 0) {
            String strK = e8.k("cache.idx", false, true);
            z7 z7Var = r6Var == null ? z7.f199962i : r6Var.f199852d;
            if (strK != null && !strK.isEmpty()) {
                String str = z7Var.f199965f;
                z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str + '/' + strK, z7Var.f199966g, z7Var.f199967h);
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
            }
            this.f233516d.clear();
        } else {
            SparseArray sparseArray2 = new SparseArray();
            for (int i17 = 0; i17 < this.f233516d.size(); i17++) {
                lp3 lp3Var = (lp3) this.f233516d.valueAt(i17);
                if (lp3Var.f404301g != i16) {
                    sparseArray2.put(this.f233516d.keyAt(i17), lp3Var);
                }
            }
            this.f233516d = sparseArray2;
            i();
        }
        if (i16 >= 0) {
            a((Closeable) this.f233515c.get(i16));
            String strK2 = e8.k(f(i16), false, true);
            z7 z7Var2 = r6Var == null ? z7.f199962i : r6Var.f199852d;
            if (strK2 != null && !strK2.isEmpty()) {
                String str2 = z7Var2.f199965f;
                z7Var2 = new z7(z7Var2.f199963d, z7Var2.f199964e, str2 + '/' + strK2, z7Var2.f199966g, z7Var2.f199967h);
            }
            z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7Var2, null);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.e(z2VarO2.f199953b);
                return;
            }
            return;
        }
        b();
        int i18 = 0;
        while (true) {
            int i19 = this.f233513a;
            if (i18 >= i19) {
                return;
            }
            String strK3 = e8.k(f(i19), false, true);
            z7 z7Var3 = r6Var == null ? z7.f199962i : r6Var.f199852d;
            if (strK3 != null && !strK3.isEmpty()) {
                String str3 = z7Var3.f199965f;
                z7Var3 = new z7(z7Var3.f199963d, z7Var3.f199964e, str3 + '/' + strK3, z7Var3.f199966g, z7Var3.f199967h);
            }
            z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7Var3, null);
            if (z2VarO3.a()) {
                z2VarO3.f199952a.e(z2VarO3.f199953b);
            }
            i18++;
        }
    }

    public Bitmap d(int i16) {
        SparseArray sparseArray = this.f233515c;
        if (sparseArray == null || sparseArray.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "want to get bitmap, but data file is null", null);
            return null;
        }
        lp3 lp3Var = (lp3) this.f233516d.get(i16);
        if (lp3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DiskCache", "oh!!! indexNode is null!!!", null);
            return null;
        }
        try {
            byte[] bArr = new byte[lp3Var.f404300f];
            RandomAccessFile randomAccessFile = (RandomAccessFile) this.f233515c.get(lp3Var.f404301g);
            randomAccessFile.seek(lp3Var.f404299e);
            randomAccessFile.read(bArr, 0, lp3Var.f404300f);
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
            if (bitmapC != null) {
                bitmapC.getWidth();
                bitmapC.getHeight();
            } else {
                this.f233516d.remove(i16);
            }
            return bitmapC;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DiskCache", "read data fail, key[%d]: %s", Integer.valueOf(i16), th6.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", th6, "", new Object[0]);
            this.f233516d.remove(i16);
            return null;
        }
    }

    public final String e() {
        try {
            return r6.j(a3.f181960a.getExternalCacheDir()).o() + "/imgcache";
        } catch (Exception unused) {
            return null;
        }
    }

    public String f(int i16) {
        StringBuilder sb6 = new StringBuilder("cache.data");
        String str = "";
        if (i16 != 0) {
            str = "" + i16;
        }
        sb6.append(str);
        return sb6.toString();
    }

    public final void g(int i16) {
        try {
            SparseArray sparseArray = this.f233515c;
            r6 r6Var = this.f233514b;
            if (sparseArray == null) {
                this.f233515c = new SparseArray();
                for (int i17 = 0; i17 < this.f233513a; i17++) {
                    this.f233515c.put(i17, w6.C(r6Var + "/" + f(i17), true));
                }
                return;
            }
            if (i16 >= 0) {
                RandomAccessFile randomAccessFileC = w6.C(r6Var + "/" + f(i16), true);
                a((Closeable) this.f233515c.get(i16));
                this.f233515c.put(i16, randomAccessFileC);
                return;
            }
            b();
            for (int i18 = 0; i18 < this.f233513a; i18++) {
                this.f233515c.put(i18, w6.C(r6Var + "/" + f(i18), true));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "load data file error: %s", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e16, "", new Object[0]);
            this.f233515c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public void h(int i16, Bitmap bitmap) throws IOException {
        SparseArray sparseArray = this.f233515c;
        if (sparseArray == null || sparseArray.size() <= 0) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f233515c != null ? 0 : 1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "want to put bitmap, but data file is invalid, is null?[%s]", objArr);
            return;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = Boolean.valueOf(bitmap != null ? 0 : 1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "put bmp, value error, bmp is null? [%s]", objArr2);
            return;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        SparseArray sparseArray2 = this.f233515c;
        int i17 = -1;
        if (sparseArray2 != null && sparseArray2.size() > 0) {
            SparseArray sparseArray3 = this.f233515c;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                int i18 = 0;
                while (true) {
                    try {
                        if (i18 >= this.f233515c.size()) {
                            break;
                        }
                        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f233515c.valueAt(i18);
                        randomAccessFile.length();
                        if (randomAccessFile.length() < 52428800) {
                            i17 = i18;
                            break;
                        }
                        i18++;
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e16, "", new Object[0]);
                    }
                }
            }
            if (i17 < 0) {
                int i19 = this.f233517e + 1;
                i17 = i19 >= this.f233513a ? 0 : i19;
                c(i17);
                g(i17);
            }
        }
        if (i17 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "impossible!!! put bmp, file suffix < 0", null);
            return;
        }
        lp3 lp3Var = (lp3) this.f233516d.get(i16);
        if (lp3Var == null) {
            lp3Var = new lp3();
            lp3Var.f404298d = i16;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            System.currentTimeMillis();
            RandomAccessFile randomAccessFile2 = (RandomAccessFile) this.f233515c.get(i17);
            lp3Var.f404299e = randomAccessFile2.length();
            lp3Var.f404301g = i17;
            lp3Var.f404300f = byteArrayOutputStream.size();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            randomAccessFile2.seek(lp3Var.f404299e);
            randomAccessFile2.write(byteArray);
            this.f233517e = i17;
            System.currentTimeMillis();
            this.f233516d.put(i16, lp3Var);
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void i() throws Throwable {
        lp3 lp3Var;
        kp3 kp3Var = new kp3();
        for (int i16 = 0; i16 < this.f233516d.size(); i16++) {
            try {
                lp3Var = (lp3) this.f233516d.valueAt(i16);
            } catch (ClassCastException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e16, "saveIndex ClassCastException.", new Object[0]);
                lp3Var = null;
            }
            if (lp3Var != null) {
                kp3Var.f403325d.add(lp3Var);
                int i17 = lp3Var.f404298d;
            }
        }
        try {
            x8.X1(new r6(this.f233514b, "cache.idx").o(), kp3Var.toByteArray());
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "save index data error: %s", e17.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e17, "", new Object[0]);
        }
    }
}
