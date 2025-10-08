package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.x0;
import sj1.z;
import wq4.h74;

/* loaded from: classes6.dex */
public final class g implements a {

    /* renamed from: a */
    public final /* synthetic */ TransferRequestInfo f383684a;

    /* renamed from: b */
    public final /* synthetic */ z f383685b;

    /* renamed from: c */
    public final /* synthetic */ long f383686c;

    public g(TransferRequestInfo transferRequestInfo, z zVar, long j16) {
        this.f383684a = transferRequestInfo;
        this.f383685b = zVar;
        this.f383686c = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11, types: [wk1.k] */
    /* JADX WARN: Type inference failed for: r13v5, types: [wk1.i] */
    /* JADX WARN: Type inference failed for: r13v6, types: [wk1.l] */
    /* JADX WARN: Type inference failed for: r13v7, types: [wk1.a] */
    /* JADX WARN: Type inference failed for: r13v8, types: [wk1.b] */
    /* JADX WARN: Type inference failed for: r13v9, types: [wk1.j] */
    @Override // vk1.a
    public void a(b bVar, boolean z16) {
        wk1.h hVar;
        wk1.h iVar;
        TransferRequestInfo transferRequestInfo = this.f383684a;
        boolean zA = s.a(bVar, transferRequestInfo);
        m2.j("MicroMsg.TransferRequestServiceImpl", "[transferRequestInMM] getToken onResult tokenValid: " + zA + ", fromCache: " + z16, null);
        int i16 = 2;
        z zVar = this.f383685b;
        if (!zA) {
            m2.e("MicroMsg.TransferRequestServiceImpl", "[transferRequestInMM] onResult getToken failed", null);
            if (zVar != null) {
                TransferResultInfo transferResultInfo = new TransferResultInfo();
                transferResultInfo.f88507d = 2;
                transferResultInfo.f88508e = "transfer get token failed";
                transferResultInfo.f88510g = !z16;
                transferResultInfo.f88511h = transferRequestInfo.f88504q;
                zVar.b(transferResultInfo);
                return;
            }
            return;
        }
        f fVar = new f(zVar, z16, this.f383686c);
        x0 x0Var = m.f383691d;
        int i17 = transferRequestInfo.f88494d;
        String str = transferRequestInfo.f88496f;
        s sVar = s.f383698a;
        h74 h74Var = str == null ? null : (h74) s.f383702e.get(str);
        if (h74Var == null) {
            hVar = null;
        } else {
            if (i17 == 3 || i17 == 4) {
                i16 = 1;
            } else if (i17 != 5 && i17 != 6) {
                i16 = 0;
            }
            int i18 = h74Var.f400592e;
            String cgiUrl = h74Var.f400593f;
            kotlin.jvm.internal.o.f(cgiUrl, "cgiUrl");
            hVar = new wk1.h(i18, cgiUrl, i16, sVar);
        }
        if (hVar == null) {
            switch (i17) {
                case 1:
                    iVar = new wk1.i(sVar);
                    hVar = iVar;
                    break;
                case 2:
                    iVar = new wk1.l(sVar);
                    hVar = iVar;
                    break;
                case 3:
                    iVar = new wk1.a(sVar);
                    hVar = iVar;
                    break;
                case 4:
                    iVar = new wk1.b(sVar);
                    hVar = iVar;
                    break;
                case 5:
                    iVar = new wk1.j(sVar);
                    hVar = iVar;
                    break;
                case 6:
                    iVar = new wk1.k(sVar);
                    hVar = iVar;
                    break;
                default:
                    hVar = null;
                    break;
            }
        } else {
            m2.j("MicroMsg.TransferRequestServiceImpl", "createTransferRequester scope:" + str + " use dynamicRoutingRequester, cgiId:" + hVar.f392769b + ", cgiUrl:" + hVar.f392770c, null);
        }
        if (hVar == null) {
            m2.e("MicroMsg.TransferRequestServiceImpl", "transferRequest invalid transfer type", null);
        } else {
            kotlinx.coroutines.l.d(h2.f293122d, null, null, new wk1.e(hVar, transferRequestInfo, new e(fVar), null), 3, null);
        }
    }
}
