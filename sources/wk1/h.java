package wk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import kotlin.jvm.internal.o;
import wq4.uk3;
import wq4.us3;
import wq4.vs3;
import wq4.yk3;

/* loaded from: classes15.dex */
public final class h extends g {

    /* renamed from: b, reason: collision with root package name */
    public final int f392769b;

    /* renamed from: c, reason: collision with root package name */
    public final String f392770c;

    /* renamed from: d, reason: collision with root package name */
    public final int f392771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, String cgiUrl, int i17, vk1.c tokenManager) {
        super(tokenManager);
        o.g(cgiUrl, "cgiUrl");
        o.g(tokenManager, "tokenManager");
        this.f392769b = i16;
        this.f392770c = cgiUrl;
        this.f392771d = i17;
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
        uk3Var.f411706o = this.f392771d;
        String str = transferRequestInfo.f88506s;
        if (!(str == null || str.length() == 0)) {
            uk3Var.f411707p = transferRequestInfo.f88506s;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = uk3Var;
        lVar.f66575b = new yk3();
        lVar.f66576c = this.f392770c;
        int i16 = this.f392769b;
        lVar.f66577d = i16;
        lVar.f66578e = i16;
        lVar.f66579f = 0;
        return lVar.a();
    }

    @Override // wk1.g
    public String d() {
        return this.f392770c;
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
        return "DynamicRoutingTransferRequester";
    }
}
