package sd4;

import android.opengl.GLES20;
import android.os.SystemClock;
import bv4.n0;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import lc0.u;
import lc0.w;
import lc0.y;
import nd4.b0;
import wm4.k4;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f354945a;

    /* renamed from: b, reason: collision with root package name */
    public lm0.c f354946b;

    /* renamed from: c, reason: collision with root package name */
    public int f354947c;

    /* renamed from: d, reason: collision with root package name */
    public int f354948d;

    /* renamed from: e, reason: collision with root package name */
    public k4 f354949e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f354950f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f354951g = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_voip_virtual_background_use_gpu, false);

    /* renamed from: h, reason: collision with root package name */
    public final XEffectConfig f354952h = b0.k();

    public final void a() {
        m2.j("MicroMsg.VoipFilterProcessTex", "clear %s %d", this, Long.valueOf(Thread.currentThread().getId()));
        try {
            lm0.c cVar = this.f354946b;
            if (cVar != null) {
                cVar.close();
            }
            k4 k4Var = this.f354949e;
            if (k4Var != null) {
                o.d(k4Var);
                k4Var.o();
                this.f354949e = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipFilterProcessTex", e16, "clear error: %s", e16.getMessage());
        }
    }

    public final void b(int i16, int i17, boolean z16) {
        int i18;
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        try {
            int i19 = z16 ? ((i16 + v2helper.VOIP_ENC_HEIGHT_LV1) - i17) % v2helper.VOIP_ENC_HEIGHT_LV1 : (i16 + i17) % v2helper.VOIP_ENC_HEIGHT_LV1;
            c cVar = c.f354941a;
            k4 k4Var = this.f354949e;
            o.d(k4Var);
            w wVar = c.f354942b;
            if (wVar != null) {
                k4Var.J(true, 1.0f, wVar);
            } else {
                k4Var.J(false, 1.0f, w.f297422d);
            }
            k4 k4Var2 = this.f354949e;
            if (k4Var2 != null) {
                y.a(k4Var2, this.f354945a, false, i19, false, 8, null);
            }
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindTexture(3553, 0);
            lm0.c cVar2 = this.f354946b;
            if (cVar2 != null) {
                cVar2.a(this.f354947c, this.f354948d, NativeBitmapStruct.GLFormat.GL_RGBA, null, 9729, 10497);
            }
            GLES20.glViewport(0, 0, this.f354947c, this.f354948d);
            k4 k4Var3 = this.f354949e;
            if (k4Var3 != null) {
                int i26 = this.f354945a;
                lm0.c cVar3 = this.f354946b;
                o.d(cVar3);
                int i27 = i19;
                i18 = 3553;
                k4Var3.w(i26, cVar3.f298746e, 0L, 360 - i19, i27, true, false, false, this.f354947c, this.f354948d);
            } else {
                i18 = 3553;
            }
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindTexture(i18, 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipFilterProcessTex", e16, "filterProcess error", new Object[0]);
        }
        SystemClock.elapsedRealtime();
    }

    public final boolean c(int i16, lm0.c outputTexture, boolean z16) {
        o.g(outputTexture, "outputTexture");
        try {
            m2.j("MicroMsg.VoipFilterProcessTex", ">>initial %s, %d, beauytParams:%s, runWithGPU:%b", this, Long.valueOf(Thread.currentThread().getId()), 1, Boolean.valueOf(this.f354951g));
            if (this.f354949e != null) {
                m2.s("MicroMsg.VoipFilterProcessTex", "initial xLabEffect: again", null);
                k4 k4Var = this.f354949e;
                o.d(k4Var);
                k4Var.o();
            }
            this.f354949e = new k4(1, false, z16, true, this.f354951g, true, u.f297410e, null, false, 386, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipFilterProcessTex", e16, "initial error", new Object[0]);
        }
        if (!r6.s()) {
            m2.e("MicroMsg.VoipFilterProcessTex", "init x3dHandle failed and stop render", null);
            a();
            return false;
        }
        k4 k4Var2 = this.f354949e;
        o.d(k4Var2);
        k4Var2.I(false);
        k4 k4Var3 = this.f354949e;
        o.d(k4Var3);
        k4Var3.F.f60017d = 4;
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_lut_color_weight, 0);
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_smooth_weight, -1);
        int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_skin_bright_weight, -1);
        int iSa4 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bigger_weight, -1);
        int iSa5 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_eye_bright_weight, -1);
        int iSa6 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.wevis_android_voip_face_thin_weight, -1);
        m2.j("MicroMsg.VoipFilterProcessTex", "Face beauty config: lutWeight: %d, skinSmooth: %d, skinBright: %d, eyeMorph: %d, eyeBright: %d, faceMorph: %d", Integer.valueOf(iSa), Integer.valueOf(iSa2), Integer.valueOf(iSa3), Integer.valueOf(iSa4), Integer.valueOf(iSa5), Integer.valueOf(iSa6));
        k4 k4Var4 = this.f354949e;
        if (k4Var4 != null) {
            k4Var4.B(iSa2, iSa4, iSa6, iSa3, iSa5);
        }
        Boolean bool = Boolean.FALSE;
        m2.j("MicroMsg.VoipFilterProcessTex", "initial, needSkin:%s, needShape:%s, needFilter:%s", Boolean.TRUE, bool, bool);
        k4 k4Var5 = this.f354949e;
        o.d(k4Var5);
        k4Var5.L(true);
        k4 k4Var6 = this.f354949e;
        if (k4Var6 != null) {
            k4Var6.r();
        }
        this.f354945a = i16;
        this.f354946b = outputTexture;
        this.f354950f = true;
        return true;
    }

    public final void d(int i16, int i17) {
        if (i17 != this.f354948d || i16 != this.f354947c) {
            m2.j("MicroMsg.VoipFilterProcessTex", "updateTextureSize:%s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        }
        this.f354947c = i16;
        this.f354948d = i17;
        k4 k4Var = this.f354949e;
        if (k4Var != null) {
            k4Var.K(i16, i17);
        }
    }
}
