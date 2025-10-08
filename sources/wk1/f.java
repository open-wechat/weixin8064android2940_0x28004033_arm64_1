package wk1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import kotlinx.coroutines.h2;
import rd5.t0;
import rg0.j1;
import sj1.z;
import vk1.n;
import wq4.vs3;

/* loaded from: classes6.dex */
public final class f implements h3 {

    /* renamed from: d */
    public final /* synthetic */ g f392765d;

    /* renamed from: e */
    public final /* synthetic */ z f392766e;

    /* renamed from: f */
    public final /* synthetic */ TransferRequestInfo f392767f;

    public f(g gVar, z zVar, TransferRequestInfo transferRequestInfo) {
        this.f392765d = gVar;
        this.f392766e = zVar;
        this.f392767f = transferRequestInfo;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        String str2;
        String str3;
        String str4;
        s1 s1VarD;
        s sVar;
        g gVar = this.f392765d;
        gVar.getClass();
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (v9.f182561c && (s1VarD = j1.d()) != null && (sVar = s1VarD.f66669d) != null) {
            sVar.g1(gVar.d(), "", 0);
        }
        z zVar = this.f392766e;
        boolean z16 = true;
        if (i16 == 0 && i17 == 0) {
            vs3 vs3VarE = gVar.e(oVar);
            if (vs3VarE == null) {
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    str4 = "transfer failed invalid jsApiResponse";
                } else {
                    kotlin.jvm.internal.o.d(str);
                    str4 = str;
                }
                if (zVar != null) {
                    TransferResultInfo transferResultInfo = new TransferResultInfo();
                    transferResultInfo.f88507d = 3;
                    transferResultInfo.f88508e = "[" + i16 + ", " + i17 + ", " + str4 + ']';
                    zVar.b(transferResultInfo);
                }
            } else if (zVar != null) {
                TransferResultInfo transferResultInfo2 = new TransferResultInfo();
                transferResultInfo2.f88507d = 0;
                transferResultInfo2.f88508e = "";
                transferResultInfo2.f88509f = vs3VarE;
                zVar.b(transferResultInfo2);
            }
        } else if (i17 == -262 || i17 == -263) {
            ((vk1.s) gVar.f392768a).getClass();
            m2.j("MicroMsg.TransferRequestTokenManager", "clearToken", null);
            ((t0) t0.f344539d).h(n.f383692d, "TransferRequestTokenManager");
            TransferRequestInfo transferRequestInfo = this.f392767f;
            if (transferRequestInfo.f88504q) {
                m2.s("MicroMsg.BaseTransferRequest", "[transferRequest-" + gVar.f() + "] transfer failed, token expire and retry failed", null);
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    str2 = "transfer failed, token expire and retry failed";
                } else {
                    kotlin.jvm.internal.o.d(str);
                    str2 = str;
                }
                if (zVar != null) {
                    TransferResultInfo transferResultInfo3 = new TransferResultInfo();
                    transferResultInfo3.f88507d = 4;
                    transferResultInfo3.f88508e = "[" + i16 + ", " + i17 + ", " + str2 + ']';
                    zVar.b(transferResultInfo3);
                }
            } else {
                m2.j("MicroMsg.BaseTransferRequest", "[transferRequest-" + gVar.f() + "] h5Session timeout and retry", null);
                transferRequestInfo.f88504q = true;
                g.a(gVar, transferRequestInfo);
                kotlinx.coroutines.l.d(h2.f293122d, null, null, new e(gVar, transferRequestInfo, zVar, null), 3, null);
            }
        } else {
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                str3 = "transfer failed";
            } else {
                kotlin.jvm.internal.o.d(str);
                str3 = str;
            }
            if (zVar != null) {
                TransferResultInfo transferResultInfo4 = new TransferResultInfo();
                transferResultInfo4.f88507d = 5;
                transferResultInfo4.f88508e = "[" + i16 + ", " + i17 + ", " + str3 + ']';
                zVar.b(transferResultInfo4);
            }
        }
        return 0;
    }
}
