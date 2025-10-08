package vk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import sj1.z;

/* loaded from: classes6.dex */
public final class f implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f383682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f383683b;

    public f(z zVar, boolean z16, long j16) {
        this.f383682a = zVar;
        this.f383683b = z16;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        z zVar = this.f383682a;
        if (zVar != null) {
            return zVar.a(transferRequestInfo);
        }
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) {
        kotlin.jvm.internal.o.g(result, "result");
        result.f88510g = !this.f383683b;
        System.currentTimeMillis();
        result.toString();
        z zVar = this.f383682a;
        if (zVar != null) {
            zVar.b(result);
        }
    }
}
