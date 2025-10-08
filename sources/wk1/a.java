package wk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import kotlin.jvm.internal.o;
import wq4.uk3;
import wq4.us3;
import wq4.vk3;
import wq4.vs3;

/* loaded from: classes15.dex */
public final class a extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(vk1.c tokenManager) {
        super(tokenManager);
        o.g(tokenManager, "tokenManager");
    }

    @Override // wk1.g
    public com.tencent.mm.modelbase.o c(TransferRequestInfo transferRequestInfo) {
        o.g(transferRequestInfo, "transferRequestInfo");
        uk3 uk3Var = new uk3();
        uk3Var.f411701g = transferRequestInfo.f88495e;
        uk3Var.f411699e = transferRequestInfo.f88497g;
        uk3Var.f411703i = transferRequestInfo.f88496f;
        uk3Var.f411700f = transferRequestInfo.f88500m;
        uk3Var.f411702h = 400;
        us3 us3Var = transferRequestInfo.f88498h;
        if (us3Var == null) {
            us3Var = new us3();
        }
        uk3Var.f411698d = us3Var;
        uk3Var.f411704m = transferRequestInfo.f88503p;
        uk3Var.f411705n = transferRequestInfo.f88502o;
        uk3Var.f411706o = 1;
        uk3Var.f411707p = transferRequestInfo.f88506s;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = uk3Var;
        lVar.f66575b = new vk3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/maexttransfer";
        lVar.f66577d = 9940;
        lVar.f66578e = 9940;
        lVar.f66579f = 0;
        return lVar.a();
    }

    @Override // wk1.g
    public String d() {
        return "/cgi-bin/micromsg-bin/maexttransfer";
    }

    @Override // wk1.g
    public vs3 e(com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        vk3 vk3Var = fVar instanceof vk3 ? (vk3) fVar : null;
        if (vk3Var != null) {
            return vk3Var.f412594d;
        }
        return null;
    }

    @Override // wk1.g
    public String f() {
        return "AppBrandH5ExtTransfer";
    }
}
