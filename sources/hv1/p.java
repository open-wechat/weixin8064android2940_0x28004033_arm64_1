package hv1;

import android.opengl.GLES20;
import android.os.SystemClock;
import bv4.n0;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import lc0.u;
import lc0.y;
import wm4.k4;

/* loaded from: classes13.dex */
public abstract class p extends rm0.a implements r, q {
    public final int C;
    public final int D;
    public final lm0.c E;
    public wu1.a F;
    public boolean G;
    public boolean H;
    public ou4.j I;

    /* renamed from: J, reason: collision with root package name */
    public final rm0.a f265313J;

    public p(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        int i28 = xu1.o.f427660d;
        this.C = i28;
        this.D = i28;
        this.G = true;
        this.E = lm0.b.b(true, -1L);
        this.f265313J = new o(i28, i28, i18, i19, 1, 1);
    }

    @Override // hv1.r
    public void a() {
        this.G = true;
    }

    @Override // hv1.r
    public void b(boolean z16) {
        this.H = z16;
        x();
        wu1.a aVar = this.F;
        if (aVar != null) {
            m2.j("MicroMsg.EmojiFilterProcess", "setRemoveBg: " + z16, null);
            k4 k4Var = aVar.f417336e;
            if (k4Var != null) {
                k4Var.I(z16);
            }
        }
    }

    @Override // hv1.q
    public lm0.c c() {
        rm0.a aVar = ((a) this).K;
        if (aVar != null) {
            return aVar.f346939i;
        }
        return null;
    }

    @Override // hv1.r
    public void d(ou4.j jVar) {
        this.I = jVar;
        x();
        wu1.a aVar = this.F;
        if (aVar != null) {
            aVar.a(jVar);
        }
    }

    @Override // hv1.r
    public void e() {
        this.G = false;
        wu1.a aVar = this.F;
        if (aVar != null) {
            aVar.b();
        }
        this.F = null;
    }

    @Override // rm0.a
    public void n() {
        super.n();
        lm0.c cVar = this.E;
        if (cVar != null) {
            cVar.close();
        }
        rm0.a aVar = this.f265313J;
        if (aVar != null) {
            aVar.n();
        }
        wu1.a aVar2 = this.F;
        if (aVar2 != null) {
            aVar2.b();
        }
        this.F = null;
    }

    @Override // rm0.a
    public void p() {
        int i16;
        rm0.a aVar = ((a) this).K;
        if (aVar != null) {
            aVar.w(this.f346931a, this.f346932b);
        }
        if (aVar != null) {
            aVar.f346944n = this.f346944n;
        }
        if (aVar != null) {
            aVar.f346946p = this.f346946p;
        }
        if (aVar != null) {
            aVar.o();
            lm0.c cVar = aVar.f346939i;
            i16 = cVar != null ? cVar.f298746e : -1;
        } else {
            i16 = 0;
        }
        x();
        wu1.a aVar2 = this.F;
        if (aVar2 != null) {
            int i17 = this.C;
            aVar2.f417334c = i17;
            int i18 = this.D;
            aVar2.f417335d = i18;
            k4 k4Var = aVar2.f417336e;
            if (k4Var != null) {
                k4Var.K(i17, i18);
            }
            aVar2.f417332a = i16;
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            try {
            } catch (Exception e16) {
                m2.n("MicroMsg.EmojiFilterProcess", e16, "filterProcess error", new Object[0]);
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markSdkDrawFailed", null);
                g0.INSTANCE.B(1012L, 14L, 1L);
            }
            if (aVar2.f417338g) {
                k4 k4Var2 = aVar2.f417336e;
                if (k4Var2 != null) {
                    y.a(k4Var2, aVar2.f417332a, false, 0, false, 14, null);
                }
                int i19 = aVar2.f417333b;
                int i26 = aVar2.f417334c;
                int i27 = aVar2.f417335d;
                GLES20.glBindTexture(3553, i19);
                GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i26, i27, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                GLES20.glBindTexture(3553, 0);
                k4 k4Var3 = aVar2.f417336e;
                if (k4Var3 != null) {
                    y.c(k4Var3, aVar2.f417332a, aVar2.f417333b, 0L, 0, false, false, false, 124, null);
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glBindTexture(3553, 0);
                SystemClock.elapsedRealtime();
            } else {
                GLES20.glBindFramebuffer(36160, aVar2.f417337f);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, aVar2.f417332a, 0);
                int i28 = aVar2.f417333b;
                int i29 = aVar2.f417334c;
                int i36 = aVar2.f417335d;
                GLES20.glBindTexture(3553, i28);
                GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i29, i36, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindTexture(3553, aVar2.f417333b);
                GLES20.glCopyTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, 0, 0, aVar2.f417334c, aVar2.f417335d, 0);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glBindTexture(3553, 0);
            }
        }
        lm0.c cVar2 = this.E;
        int i37 = cVar2 != null ? cVar2.f298746e : 0;
        rm0.a aVar3 = this.f265313J;
        if (aVar3 != null) {
            ((o) aVar3).L = i37;
        }
        if (aVar3 != null) {
            aVar3.o();
        }
    }

    public final void x() {
        int i16;
        rm0.a aVar = ((a) this).K;
        if (aVar != null) {
            lm0.c cVar = aVar.f346939i;
            i16 = cVar != null ? cVar.f298746e : -1;
        } else {
            i16 = 0;
        }
        if (this.F == null && this.G) {
            wu1.a aVar2 = new wu1.a();
            this.F = aVar2;
            lm0.c cVar2 = this.E;
            int i17 = cVar2 != null ? cVar2.f298746e : 0;
            aVar2.f417332a = i16;
            aVar2.f417333b = i17;
            try {
                m2.j("MicroMsg.EmojiFilterProcess", "initial %s, %d, " + aVar2.f417338g, aVar2, Long.valueOf(Thread.currentThread().getId()));
                k4 k4Var = new k4(0, false, false, false, false, false, u.f297411f, null, false, 445, null);
                aVar2.f417336e = k4Var;
                k4Var.F.f60017d = 5;
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_smooth_weight, -1);
                int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_bright_weight, -1);
                int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bigger_weight, -1);
                int iSa4 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bright_weight, -1);
                int iSa5 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_face_thin_weight, -1);
                m2.j("MicroMsg.EmojiFilterProcess", "Face beauty config: skinSmooth: %d, skinBright: %d, eyeMorph: %d, eyeBright: %d, faceMorph: %d", Integer.valueOf(iSa), Integer.valueOf(iSa2), Integer.valueOf(iSa3), Integer.valueOf(iSa4), Integer.valueOf(iSa5));
                k4 k4Var2 = aVar2.f417336e;
                if (k4Var2 != null) {
                    k4Var2.B(iSa, iSa3, iSa5, iSa2, iSa4);
                }
                k4 k4Var3 = aVar2.f417336e;
                if (k4Var3 != null) {
                    k4Var3.D(true);
                }
                k4 k4Var4 = aVar2.f417336e;
                if (k4Var4 != null) {
                    k4Var4.I(false);
                }
                k4 k4Var5 = aVar2.f417336e;
                if (k4Var5 != null) {
                    k4Var5.r();
                }
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                int i18 = iArr[0];
                if (i18 == 0) {
                    m2.e("MicroMsg.EmojiCaptureGLUtil", "gen frame buffer error", null);
                    i18 = 0;
                }
                aVar2.f417337f = i18;
            } catch (Exception e16) {
                m2.n("MicroMsg.EmojiFilterProcess", e16, "initial error", new Object[0]);
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markSdkInitFailed", null);
                g0.INSTANCE.B(1012L, 13L, 1L);
            }
            wu1.a aVar3 = this.F;
            if (aVar3 != null) {
                boolean z16 = this.H;
                m2.j("MicroMsg.EmojiFilterProcess", "setRemoveBg: " + z16, null);
                k4 k4Var6 = aVar3.f417336e;
                if (k4Var6 != null) {
                    k4Var6.I(z16);
                }
            }
            wu1.a aVar4 = this.F;
            if (aVar4 != null) {
                aVar4.a(this.I);
            }
        }
    }
}
