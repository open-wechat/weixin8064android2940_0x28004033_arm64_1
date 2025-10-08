package se0;

import com.tencent.mars.mmdns.MMDnsLogic;
import com.tencent.mm.ipc.GetSimpleDnsRequest;
import com.tencent.mm.ipc.GetSimpleDnsResponse;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lse0/c;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipc/GetSimpleDnsRequest;", "Lcom/tencent/mm/ipc/GetSimpleDnsResponse;", "<init>", "()V", "feature-cronet_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class c implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        ArrayList<String> host;
        GetSimpleDnsRequest request = (GetSimpleDnsRequest) obj;
        o.g(request, "request");
        boolean z16 = request.f64323h;
        String str = request.f64319d;
        if (z16) {
            host = MMDnsLogic.getHostWithParam(str, request.f64320e, request.f64321f, request.f64322g);
        } else {
            host = MMDnsLogic.getHost(str);
        }
        if (host == null) {
            host = new ArrayList<>();
        }
        if (rVar != null) {
            rVar.a(new GetSimpleDnsResponse(host));
        }
    }
}
