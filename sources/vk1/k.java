package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lvk1/k;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/brandservice/api/TransferRequestInfo;", "Lcom/tencent/mm/plugin/brandservice/api/TransferResultInfo;", "<init>", "()V", "vk1/i", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
public final class k implements com.tencent.mm.ipcinvoker.j {
    static {
        new i(null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        TransferRequestInfo transferRequestInfo = (TransferRequestInfo) obj;
        if (transferRequestInfo != null) {
            kotlinx.coroutines.l.d(m.f383691d, null, null, new h(transferRequestInfo, new j(rVar), null), 3, null);
        } else if (rVar != null) {
            TransferResultInfo transferResultInfo = new TransferResultInfo();
            transferResultInfo.f88507d = 1;
            transferResultInfo.f88508e = "request invalid";
            rVar.a(transferResultInfo);
        }
    }
}
