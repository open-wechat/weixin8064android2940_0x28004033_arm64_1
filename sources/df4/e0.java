package df4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j93;
import wq4.ra4;

/* loaded from: classes6.dex */
public final class e0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ af4.o f210957a;

    /* renamed from: b */
    public final /* synthetic */ i0 f210958b;

    /* renamed from: c */
    public final /* synthetic */ Context f210959c;

    public e0(af4.o oVar, i0 i0Var, Context context) {
        this.f210957a = oVar;
        this.f210958b = i0Var;
        this.f210959c = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WeCoinMidasInitializer", "CgiGetMidasSdkInfoRequest errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        boolean zH = ff4.h.h(fVar);
        af4.o oVar = this.f210957a;
        if (!zH) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 != null) {
                ra4 ra4Var = ((j93) fVar2).f402187d;
                if (ra4Var != null) {
                    ff4.h.k("MicroMsg.WeCoinMidasInitializer", fVar2);
                    i0 i0Var = this.f210958b;
                    i0Var.f210987a = ra4Var;
                    i0Var.a(this.f210959c, ra4Var);
                    if (oVar != null) {
                        oVar.onSuccess(Boolean.TRUE);
                    }
                }
            } else if (oVar != null) {
                oVar.a(3, -2, "");
            }
        } else if (oVar != null) {
            int i16 = fVar.f66520a;
            int i17 = fVar.f66521b;
            String str = fVar.f66522c;
            oVar.a(i16, i17, str != null ? str : "");
        }
        return oh5.f0.f319900a;
    }
}
