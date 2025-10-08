package rl;

import bu0.v0;
import bv4.n0;
import com.tencent.mm.brandService.GetBizResponse;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.iam.biz.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sv.q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lrl/l;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "Lcom/tencent/mm/brandService/GetBizResponse;", "<init>", "()V", "biz-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class l implements com.tencent.mm.ipcinvoker.i<IPCBoolean, GetBizResponse> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCBoolean data = (IPCBoolean) obj;
        o.g(data, "data");
        try {
            if (data.f64400d) {
                u.f203017b.a(true, new k(rVar));
                return;
            }
            ((q) ((n) n0.c(n.class))).getClass();
            String str = v0.f17959c;
            ((q) ((n) n0.c(n.class))).getClass();
            com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
            GetBizResponse getBizResponse = new GetBizResponse(true, str, (bVar == null || !bVar.f203057p) ? 0 : 1, "");
            if (rVar != null) {
                rVar.a(getBizResponse);
            }
        } catch (Exception e16) {
            m2.n("GetPersonalCenterBizTask", e16, "getBiz exception", new Object[0]);
            if (rVar != null) {
                rVar.a(new GetBizResponse(false, "", 0, "getBiz exception"));
            }
        }
    }
}
