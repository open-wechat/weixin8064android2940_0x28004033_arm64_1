package pv;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.pigeon.biz.BizTransferResponse;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Result;
import wq4.km3;

/* loaded from: classes6.dex */
public final class h3 implements sj1.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f330886a;

    public h3(di5.l lVar) {
        this.f330886a = lVar;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) {
        kotlin.jvm.internal.o.g(result, "result");
        HashMap map = new HashMap();
        LinkedList<km3> header = result.f88509f.f412797g;
        kotlin.jvm.internal.o.f(header, "header");
        for (km3 km3Var : header) {
            map.put(km3Var.f403255d, km3Var.f403256e);
        }
        boolean z16 = result.f88507d == 0 && result.f88509f.f412794d == 0;
        String str = result.f88509f.f412795e;
        if (str == null) {
            str = result.f88508e;
        }
        this.f330886a.invoke(Result.m310boximpl(Result.m311constructorimpl(new BizTransferResponse(z16, result.f88507d, str, result.f88509f.f412796f, map))));
    }
}
