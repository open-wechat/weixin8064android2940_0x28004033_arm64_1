package wk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import kotlin.jvm.internal.o;
import wq4.us3;
import wq4.vs3;
import wq4.xk3;
import wq4.yk3;

/* loaded from: classes15.dex */
public final class l extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(vk1.c tokenManager) {
        super(tokenManager);
        o.g(tokenManager, "tokenManager");
    }

    @Override // wk1.g
    public com.tencent.mm.modelbase.o c(TransferRequestInfo transferRequestInfo) {
        o.g(transferRequestInfo, "transferRequestInfo");
        xk3 xk3Var = new xk3();
        xk3Var.f414419g = transferRequestInfo.f88495e;
        xk3Var.f414417e = transferRequestInfo.f88497g;
        xk3Var.f414421i = transferRequestInfo.f88496f;
        xk3Var.f414418f = transferRequestInfo.f88500m;
        xk3Var.f414422m = transferRequestInfo.f88503p;
        xk3Var.f414420h = 400;
        us3 us3Var = transferRequestInfo.f88498h;
        if (us3Var == null) {
            us3Var = new us3();
        }
        xk3Var.f414416d = us3Var;
        xk3Var.f414424o = 0;
        String str = transferRequestInfo.f88506s;
        if (!(str == null || str.length() == 0)) {
            xk3Var.f414425p = transferRequestInfo.f88506s;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xk3Var;
        lVar.f66575b = new yk3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/h5webtransfer";
        lVar.f66577d = 6601;
        lVar.f66578e = 6601;
        lVar.f66579f = 0;
        return lVar.a();
    }

    @Override // wk1.g
    public String d() {
        return "/cgi-bin/micromsg-bin/h5webtransfer";
    }

    @Override // wk1.g
    public vs3 e(com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        yk3 yk3Var = fVar instanceof yk3 ? (yk3) fVar : null;
        if (yk3Var != null) {
            return yk3Var.f415297d;
        }
        return null;
    }

    @Override // wk1.g
    public String f() {
        return "h5WebTransfer";
    }
}
