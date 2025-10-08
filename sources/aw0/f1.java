package aw0;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class f1 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ u0 f9746d;

    public f1(u0 u0Var) {
        this.f9746d = u0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        int i17;
        int i18;
        u0 u0Var = this.f9746d;
        u0Var.Q();
        if (i16 == -21005) {
            return 0;
        }
        if (i16 != 0) {
            b3.H(u0Var.f9992f);
            fs4.d0.f233201a.k(null, u0Var.f9992f, 3, 0L, 0L, 0L, 0L, false, i16);
            u0Var.f9990d.onSceneEnd(3, i16, "", u0Var);
            return 0;
        }
        t2 t2VarG = b3.g(u0Var.f9992f);
        u0Var.f9997n = t2VarG;
        if (t2VarG != null && t2VarG.f9972i != 105) {
            if (gVar != null) {
                if (gVar.field_retCode != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "%s cdntra sceneResult.retCode :%d arg[%s] info[%s]", u0Var.Q(), Integer.valueOf(gVar.field_retCode), gVar.field_arg, gVar.field_transInfo);
                    b3.H(u0Var.f9992f);
                    fs4.d0.f233201a.k(null, u0Var.f9992f, 3, 0L, 0L, 0L, 0L, false, gVar.field_retCode);
                    u0Var.f9990d.onSceneEnd(3, gVar.field_retCode, "", u0Var);
                } else {
                    com.tencent.mm.modelimage.n2 n2VarJ = com.tencent.mm.modelimage.n2.j();
                    n2VarJ.f66998o = u0Var.f9992f;
                    n2VarJ.f66999p = 0;
                    n2VarJ.f67000q = gVar;
                    n2VarJ.f67004u = u0Var.f10000q;
                    n2VarJ.f67001r = new e1(this, gVar);
                    n2VarJ.f216438i = 20;
                    n2VarJ.a().a();
                }
            }
            return 0;
        }
        int i19 = t2VarG == null ? -1 : t2VarG.f9972i;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s info is null or has paused, status:%d", u0Var.Q(), Integer.valueOf(i19));
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(u0Var.f10001r);
        if (u0Var.f9997n != null) {
            fs4.d0 d0Var = fs4.d0.f233201a;
            String str2 = u0Var.f9992f;
            if (str2 != null) {
                ((rd5.t0) rd5.t0.f344539d).b(new fs4.y(str2), "MicroMsg.VideoSendReporter");
            }
            i17 = i19;
            i18 = 0;
        } else {
            i17 = i19;
            i18 = 0;
            fs4.d0.f233201a.k(null, u0Var.f9992f, 5, 0L, 0L, 0L, 0L, false, i16);
        }
        u0Var.f9990d.onSceneEnd(3, i16, "info is null or has paused, status" + i17, u0Var);
        return i18;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
