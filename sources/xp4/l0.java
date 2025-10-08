package xp4;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes14.dex */
public class l0 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final int f426024a;

    /* renamed from: b, reason: collision with root package name */
    public final int f426025b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f426026c;

    /* renamed from: d, reason: collision with root package name */
    public p3 f426027d;

    /* renamed from: e, reason: collision with root package name */
    public final int f426028e;

    /* renamed from: f, reason: collision with root package name */
    public int f426029f;

    /* renamed from: g, reason: collision with root package name */
    public long f426030g;

    /* renamed from: h, reason: collision with root package name */
    public long f426031h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f426032i;

    public l0(int i16, int i17, float[] fArr, p3 p3Var) {
        this.f426028e = 0;
        this.f426029f = 0;
        this.f426030g = 0L;
        this.f426031h = 0L;
        this.f426028e = 0;
        this.f426024a = i16;
        this.f426025b = i17;
        this.f426027d = p3Var;
        this.f426026c = fArr;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b bVar) {
        String str = bVar.f439716e;
        Bitmap bitmap = bVar.f439715d;
        boolean z16 = false;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f426027d = null;
            Bitmap bitmap2 = bVar.f439715d;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.f426031h = System.currentTimeMillis();
                if (x.f426171a.a(this.f426028e) && bVar.f439713b == 2) {
                    w wVar = w.f426165a;
                    wVar.d(this.f426029f, false, this.f426031h - this.f426030g);
                    wVar.c(this.f426029f, false);
                }
            }
        } else {
            j0 j0Var = new j0(this, bVar);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                j0Var.run();
            } else {
                com.tencent.mm.sdk.platformtools.q3 q3Var = this.f426032i;
                if (q3Var != null) {
                    q3Var.post(j0Var);
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(j0Var);
                }
            }
        }
        if (bVar.f439713b != 2) {
            return;
        }
        x xVar = x.f426171a;
        kotlin.jvm.internal.o.g(url, "url");
        if (com.tencent.mm.modelimage.o2.g()) {
            String str2 = bVar.f439716e;
            if ((!(str2 == null || str2.length() == 0) && kotlin.jvm.internal.o.b(str2, "image/webp")) && vj.c.h(url)) {
                z16 = true;
            }
        }
        int i16 = bVar.f439712a;
        if (i16 == 0) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(86L, 13L, 1L, false);
            }
        } else {
            if (i16 != 1) {
                if (i16 == 3 && z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(86L, 14L, 1L, false);
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(86L, 2L, 1L, false);
            if (z16) {
                g0Var.idkeyStat(86L, 15L, 1L, false);
            }
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap;
        int i16 = this.f426025b;
        int i17 = this.f426024a;
        float[] fArr = this.f426026c;
        if (fArr == null) {
            return null;
        }
        if (bVar == null || (bitmap = bVar.f439715d) == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingBizImageDownloadListener", "onProcessBitmap bitmap is null", null);
            return null;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingBizImageDownloadListener", "onProcessBitmap url is null", null);
            return null;
        }
        try {
            Bitmap bitmapF0 = com.tencent.mm.sdk.platformtools.x.f0(bVar.f439715d, i17, i16, true);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapF0, i17, i16, true);
            if (bitmapCreateScaledBitmap != bitmapF0 && bitmapF0 != null && !bitmapF0.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBizImageDownloadListener", "bitmap recycle %s", bitmapF0.toString());
                bitmapF0.recycle();
            }
            Bitmap bitmapQ0 = com.tencent.mm.sdk.platformtools.x.q0(bitmapCreateScaledBitmap, true, fArr, true);
            if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBizImageDownloadListener", "bitmap recycle %s", bitmapCreateScaledBitmap.toString());
                bitmapCreateScaledBitmap.recycle();
            }
            p3 p3Var = this.f426027d;
            if (p3Var instanceof q3) {
                ((com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t0) ((q3) p3Var)).a(bitmapQ0);
            }
            return bitmapQ0;
        } catch (OutOfMemoryError e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingBizImageDownloadListener", "onProcessBitmap OutOfMemoryError %s", e16.getMessage());
            return null;
        }
    }

    @Override // xu0.h
    public void c(String url, View view) {
        p3 p3Var = this.f426027d;
        if (p3Var != null) {
            p3Var.onStart();
        }
        x xVar = x.f426171a;
        kotlin.jvm.internal.o.g(url, "url");
        if (vj.c.f() && vj.c.g(url)) {
            this.f426029f = 1;
        } else {
            if (com.tencent.mm.modelimage.o2.g() && vj.c.h(url)) {
                this.f426029f = 2;
            } else {
                this.f426029f = 0;
            }
        }
        this.f426030g = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(86L, 0L, 1L, false);
    }

    public l0(int i16, int i17, int i18, float[] fArr, p3 p3Var) {
        this.f426028e = 0;
        this.f426029f = 0;
        this.f426030g = 0L;
        this.f426031h = 0L;
        this.f426028e = i16;
        this.f426024a = i17;
        this.f426025b = i18;
        this.f426027d = p3Var;
        this.f426026c = fArr;
    }

    public l0(int i16, int i17, int i18, boolean z16, boolean z17, float f16, p3 p3Var) {
        this(i16, i17, i18, z16, z17, f16, p3Var, null, false, false);
    }

    public l0(int i16, int i17, int i18, boolean z16, boolean z17, float f16, p3 p3Var, com.tencent.mm.sdk.platformtools.q3 q3Var, boolean z18, boolean z19) {
        this.f426028e = 0;
        this.f426029f = 0;
        this.f426030g = 0L;
        this.f426031h = 0L;
        this.f426028e = i16;
        this.f426024a = i17;
        this.f426025b = i18;
        this.f426027d = p3Var;
        this.f426032i = q3Var;
        if (z16 || z17) {
            if (this.f426026c == null) {
                this.f426026c = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
            }
            if (z16) {
                float[] fArr = this.f426026c;
                fArr[1] = f16;
                fArr[0] = f16;
            }
            if (z17) {
                float[] fArr2 = this.f426026c;
                fArr2[3] = f16;
                fArr2[2] = f16;
            }
        }
        if (z18 || z19) {
            if (this.f426026c == null) {
                this.f426026c = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
            }
            float[] fArr3 = this.f426026c;
            fArr3[3] = 0.0f;
            fArr3[2] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[0] = 0.0f;
            if (z18) {
                fArr3[0] = f16;
            }
            if (z19) {
                fArr3[1] = f16;
            }
        }
        if (z16 || z17 || z18 || z19) {
            return;
        }
        this.f426026c = null;
    }
}
