package vd4;

import android.opengl.GLES20;
import android.util.Size;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public abstract class r1 extends rm0.a {
    public int C;
    public lm0.c D;
    public final int E;
    public final int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f381122J;
    public boolean K;
    public final String L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final String P;

    public r1(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        this.C = -1;
        this.E = 36784;
        this.F = 36787;
        String strE = um0.n.f374270d.e();
        this.L = strE;
        this.M = strE != null ? wk5.n0.y(strE, "Imagination Technologies", false) : false;
        this.N = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_render_imagination_delay, false);
        this.O = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_render_use_direct, false);
        this.P = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_voip_render_use_direct_lists, "QUALCOMM Adreno(TM) 750$QUALCOMM Adreno(TM) 732$QUALCOMM Adreno(TM) 735", true);
    }

    public Size A() {
        return new Size(this.f346931a, this.f346932b);
    }

    public boolean B() {
        return yc4.v.aa().f269431k;
    }

    public void C(int i16) {
    }

    public void D(int i16) {
    }

    public void E(int i16) {
    }

    public void F(boolean z16) {
    }

    @Override // rm0.a
    public void g() {
        boolean z16;
        if (B()) {
            if (!this.K || ((z16 = this.M) && !(z16 && this.N))) {
                super.u(this.I, this.f381122J);
            } else {
                super.u(this.G, this.H);
            }
            this.K = false;
        }
        super.g();
    }

    @Override // rm0.a
    public void n() {
        super.n();
        if (x()) {
            GLES20.glDisable(this.E);
        }
    }

    @Override // rm0.a
    public void p() {
        if (x()) {
            int i16 = this.E;
            GLES20.glEnable(i16);
            GLES20.glHint(i16, this.F);
        }
    }

    @Override // rm0.a
    public void u(int i16, int i17) {
        if (B() && (i16 != this.I || i17 != this.f381122J)) {
            int i18 = this.f346933c;
            this.G = i18;
            int i19 = this.f346934d;
            this.H = i19;
            this.I = i16;
            this.f381122J = i17;
            this.K = (i18 == 0 || i19 == 0 || (i16 == i18 && i17 == i19)) ? false : true;
        }
        super.u(i16, i17);
    }

    public final boolean x() {
        String str;
        if (this.O && (str = this.P) != null) {
            for (String str2 : wk5.n0.b0(str, new String[]{"$"}, false, 0, 6, null)) {
                String str3 = this.L;
                if ((str3 != null && wk5.n0.y(str3, str2, false)) && !kotlin.jvm.internal.o.b(str2, "")) {
                    return true;
                }
            }
        }
        return false;
    }

    public void y(ByteBuffer pBuff, int i16, int i17) {
        kotlin.jvm.internal.o.g(pBuff, "pBuff");
    }

    public void z(byte[] pBuff, int i16, int i17) {
        kotlin.jvm.internal.o.g(pBuff, "pBuff");
    }
}
