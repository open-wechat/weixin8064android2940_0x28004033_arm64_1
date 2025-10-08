package wk1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import kotlin.jvm.internal.o;
import rg0.j1;
import sj1.z;
import wq4.hs6;
import wq4.nh5;
import wq4.us3;
import wq4.vs3;
import xc3.r;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final vk1.c f392768a;

    public g(vk1.c tokenManager) {
        o.g(tokenManager, "tokenManager");
        this.f392768a = tokenManager;
    }

    public static final void a(g gVar, TransferRequestInfo transferRequestInfo) {
        m2.j("MicroMsg.BaseTransferRequest", "[transferRequest-" + gVar.f() + "] needClientCheckData: " + transferRequestInfo.f88499i, null);
        if (transferRequestInfo.f88499i && transferRequestInfo.f88500m == null) {
            hs6 hs6Var = new hs6();
            System.currentTimeMillis();
            nh5 nh5Var = new nh5();
            nh5Var.d(r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            System.currentTimeMillis();
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(hs6Var.toByteArray());
            transferRequestInfo.f88500m = nh5Var2;
        }
    }

    public static final void b(g gVar, TransferRequestInfo transferRequestInfo, z zVar) {
        s sVar;
        StringBuilder sb6 = new StringBuilder("[transferRequest-");
        sb6.append(gVar.f());
        sb6.append("] method: ");
        us3 us3Var = transferRequestInfo.f88498h;
        sb6.append(us3Var != null ? Integer.valueOf(us3Var.f411929h) : null);
        sb6.append(", h5Url: ");
        sb6.append(transferRequestInfo.f88495e);
        sb6.append(", reqUrl: ");
        us3 us3Var2 = transferRequestInfo.f88498h;
        sb6.append(us3Var2 != null ? us3Var2.f411925d : null);
        m2.j("MicroMsg.BaseTransferRequest", sb6.toString(), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (v9.f182561c) {
            String str2 = transferRequestInfo.f88505r;
            if (!(str2 == null || str2.length() == 0)) {
                m2.j("MicroMsg.BaseTransferRequest", "[transferRequest-" + gVar.f() + "] cgi: " + gVar.d() + ", debugIP: " + transferRequestInfo.f88505r, null);
                s1 s1VarD = j1.d();
                if (s1VarD != null && (sVar = s1VarD.f66669d) != null) {
                    sVar.g1(gVar.d(), transferRequestInfo.f88505r, 0);
                }
            }
        }
        c3.d(gVar.c(transferRequestInfo), new f(gVar, zVar, transferRequestInfo), false);
    }

    public abstract com.tencent.mm.modelbase.o c(TransferRequestInfo transferRequestInfo);

    public abstract String d();

    public abstract vs3 e(com.tencent.mm.modelbase.o oVar);

    public abstract String f();
}
