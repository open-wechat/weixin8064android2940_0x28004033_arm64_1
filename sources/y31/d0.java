package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.ArrayList;
import lb1.l2;

/* loaded from: classes8.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a41.d f428953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f428954e;

    public d0(a41.d dVar, p5 p5Var) {
        this.f428953d = dVar;
        this.f428954e = p5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f428953d.setPhoneItems((ArrayList) lb1.o0.f297233a.b());
        l2 l2Var = l2.f297218a;
        String appId = this.f428954e.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        l2Var.b(appId);
    }
}
