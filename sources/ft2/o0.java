package ft2;

import android.graphics.Bitmap;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumDiskCache;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.kp3;
import wq4.lp3;

/* loaded from: classes10.dex */
public final class o0 {

    /* renamed from: b */
    public s0 f233464b;

    /* renamed from: c */
    public final ht4.t0 f233465c = new i0(this);

    /* renamed from: d */
    public final CopyOnWriteArrayList f233466d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final ConcurrentHashMap f233467e = new ConcurrentHashMap();

    /* renamed from: f */
    public final byte[] f233468f = new byte[0];

    /* renamed from: a */
    public rj.j f233463a = new mn0.h(200, new j0(this), o0.class);

    public o0() throws Throwable {
        s0 s0Var = new s0();
        s0Var.f233517e = a3.f181960a.getSharedPreferences(a3.e(), 0).getInt("com.tencent.mm.gallery.cache.suffix", 0);
        r6 r6Var = new r6(s0Var.f233514b, "cache.idx");
        kp3 kp3Var = new kp3();
        String strO = r6Var.o();
        if (!x8.K0(strO)) {
            try {
                byte[] bArrX1 = x8.x1(strO);
                if (bArrX1 != null) {
                    kp3Var.parseFrom(bArrX1);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "load index file error", null);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e16, "", new Object[0]);
                s0Var.c(-1);
                kp3Var = new kp3();
            } catch (OutOfMemoryError e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DiskCache", "load index file error, OOM, index length %s", Long.valueOf(r6Var.z()));
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DiskCache", e17, "", new Object[0]);
                s0Var.c(-1);
                kp3Var = new kp3();
            }
        }
        s0Var.f233516d.clear();
        Iterator it = kp3Var.f403325d.iterator();
        while (it.hasNext()) {
            lp3 lp3Var = (lp3) it.next();
            s0Var.f233516d.put(lp3Var.f404298d, lp3Var);
        }
        s0Var.g(-1);
        this.f233464b = s0Var;
        this.f233465c.a(new k0(this), null);
    }

    public Bitmap a(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryCache", "null filepath", null);
            return null;
        }
        rj.j jVar = this.f233463a;
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryCache", "want to get bitmap, but gallery cache is null", null);
            return null;
        }
        if (jVar.k(str)) {
            m0 m0Var = (m0) this.f233463a.i(str);
            if (m0Var == null) {
                this.f233463a.remove(str);
                return null;
            }
            Bitmap bitmap = m0Var.f233454a;
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCache", "cache bitmap has recycled: %s", str);
                    this.f233463a.remove(str);
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCache", "get cached bitmap:" + str, null);
                return bitmap;
            }
            this.f233463a.remove(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCache", "get bitmap is null! %s", str);
        }
        return null;
    }

    public Bitmap b(String str, String str2, long j16, i2 i2Var, long j17) {
        if (!(qy1.d.g().d(new RepairerConfigAlbumDiskCache(), false, false) == 0)) {
            return null;
        }
        synchronized (this.f233468f) {
            if (this.f233464b == null) {
                return null;
            }
            if (x8.K0(str)) {
                str = str2;
            }
            return this.f233464b.d(st2.a0.c(str, i2Var, j17).hashCode());
        }
    }

    public void c(String str, String str2, long j16, Bitmap bitmap, i2 i2Var, long j17) {
        if (qy1.d.g().d(new RepairerConfigAlbumDiskCache(), false, false) == 0) {
            synchronized (this.f233468f) {
                if (bitmap != null) {
                    if (!bitmap.isRecycled()) {
                        if (this.f233464b == null) {
                            return;
                        }
                        if (x8.K0(str)) {
                            str = str2;
                        }
                        this.f233464b.h(st2.a0.c(str, i2Var, j17).hashCode(), com.tencent.mm.sdk.platformtools.x.f(bitmap));
                        return;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryCache", "saveBitmapToDiskCache bmp is null. tell pennqin!!!", null);
            }
        }
    }

    public void d(String str, Bitmap bitmap, int i16, i2 i2Var, boolean z16, int i17, long j16) {
        rj.j jVar = this.f233463a;
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryCache", "cache is null", null);
            return;
        }
        ((mn0.h) jVar).j(st2.a0.c(str, i2Var, j16), new m0(this, com.tencent.mm.sdk.platformtools.x.f(bitmap), i16));
        if (z16) {
            return;
        }
        ht4.t0 t0Var = this.f233465c;
        t0Var.d(st2.a0.d(str, i2Var, i17));
        t0Var.c();
    }
}
