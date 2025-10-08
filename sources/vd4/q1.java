package vd4;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;

/* loaded from: classes13.dex */
public class q1 extends rm0.a {
    public ud4.c C;
    public lm0.c D;
    public lm0.c E;
    public int F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J */
    public boolean f381119J;
    public boolean K;

    public q1(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        this.F = -1;
        nd4.b0.h();
    }

    @Override // rm0.a
    public void n() {
        sd4.d dVar;
        super.n();
        ud4.c cVar = this.C;
        if (cVar != null && (dVar = cVar.f372495a) != null) {
            dVar.a();
        }
        sd4.c cVar2 = sd4.c.f354941a;
        sd4.c.f354942b = null;
        sd4.c.f354943c = false;
    }

    @Override // rm0.a
    public void p() {
        int i16;
        lm0.c cVar;
        sd4.c cVar2 = sd4.c.f354941a;
        if (!sd4.c.f354943c) {
            m2.j("MicroMsg.VirtualBackgroundFilter", "initRenderProc", null);
            sd4.c.f354943c = true;
            sd4.c.f354944d = new JSONArray();
        }
        lm0.c cVar3 = this.D;
        boolean z16 = false;
        if ((cVar3 != null && cVar3.f298745d) || (i16 = this.F) < 0 || !GLES20.glIsTexture(i16)) {
            m2.e("MicroMsg.VoipRenderProcExternalTexture", "render error externalTexture already released", null);
            return;
        }
        lm0.c cVar4 = this.D;
        if (cVar4 == null || (cVar = this.f346939i) == null) {
            return;
        }
        if (!this.K) {
            if (this.G) {
                ud4.c cVar5 = this.C;
                if (cVar5 != null && cVar5.a(cVar4.f298746e, cVar, true)) {
                    z16 = true;
                }
                if (z16) {
                    ud4.c cVar6 = this.C;
                    if (cVar6 != null) {
                        int i17 = this.f346933c;
                        int i18 = this.f346934d;
                        int i19 = cVar4.f298746e;
                        int i26 = this.H;
                        int i27 = this.I;
                        boolean z17 = this.f381119J;
                        sd4.d dVar = cVar6.f372495a;
                        if (dVar == null) {
                            m2.e("MicroMsg.YTFaceBeautyProgram", "error init filterProcessTex process and try refresh", null);
                        } else {
                            dVar.d(i17, i18);
                            dVar.f354945a = i19;
                            dVar.b(i26, i27, z17);
                        }
                    }
                    cVar4 = cVar;
                } else {
                    this.K = true;
                }
            } else {
                if (sd4.c.f354942b != null) {
                    if (this.C == null) {
                        this.C = new ud4.c();
                    }
                    ud4.c cVar7 = this.C;
                    if (cVar7 != null && cVar7.a(cVar4.f298746e, cVar, false)) {
                        z16 = true;
                    }
                    if (z16) {
                        ud4.c cVar8 = this.C;
                        if (cVar8 != null) {
                            int i28 = this.f346933c;
                            int i29 = this.f346934d;
                            int i36 = cVar4.f298746e;
                            int i37 = this.H;
                            int i38 = this.I;
                            boolean z18 = this.f381119J;
                            sd4.d dVar2 = cVar8.f372495a;
                            if (dVar2 == null) {
                                m2.e("MicroMsg.YTFaceBeautyProgram", "error init filterProcessTex process and try refresh", null);
                            } else {
                                dVar2.d(i28, i29);
                                dVar2.f354945a = i36;
                                dVar2.b(i37, i38, z18);
                            }
                        }
                        cVar4 = cVar;
                    } else {
                        this.K = true;
                    }
                }
            }
        }
        this.E = cVar4;
    }

    public void x(lm0.c texture) {
        kotlin.jvm.internal.o.g(texture, "texture");
        this.D = texture;
        this.F = texture.f298746e;
        m2.j("MicroMsg.VoipRenderProcExternalTexture", "externalGLTextureID:" + this.F, null);
    }
}
