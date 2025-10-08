package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import sj1.z;

/* loaded from: classes6.dex */
public final class e implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f383681a;

    public e(z zVar) {
        this.f383681a = zVar;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) {
        kotlin.jvm.internal.o.g(result, "result");
        z zVar = this.f383681a;
        if (zVar != null) {
            zVar.b(result);
        }
    }
}
