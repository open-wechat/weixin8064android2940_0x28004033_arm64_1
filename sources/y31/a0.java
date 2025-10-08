package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.ArrayList;
import lb1.l2;

/* loaded from: classes8.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a41.d f428943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f428944e;

    public a0(a41.d dVar, p5 p5Var) {
        this.f428943d = dVar;
        this.f428944e = p5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f428943d.setPhoneItems((ArrayList) lb1.o0.f297233a.b());
        String appId = this.f428944e.getAppId();
        if (appId != null) {
            l2.f297218a.b(appId);
        }
    }
}
