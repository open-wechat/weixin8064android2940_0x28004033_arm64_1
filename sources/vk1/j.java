package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import sj1.z;

/* loaded from: classes6.dex */
public final class j implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f383689a;

    public j(com.tencent.mm.ipcinvoker.r rVar) {
        this.f383689a = rVar;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) {
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.ipcinvoker.r rVar = this.f383689a;
        if (rVar != null) {
            rVar.a(result);
        }
    }
}
