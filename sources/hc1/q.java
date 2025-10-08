package hc1;

import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimeCheckResetToTopOfStackMessage;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str) {
        super(1);
        this.f260513d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s it = (com.tencent.luggage.sdk.processes.s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.f29200a;
        String str2 = this.f260513d;
        if (kotlin.jvm.internal.o.b(str2, str)) {
            return new AppBrandRuntimeCheckResetToTopOfStackMessage(str2);
        }
        return null;
    }
}
