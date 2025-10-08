package ne;

import android.app.Activity;

/* loaded from: classes8.dex */
public final class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f310606d;

    public k1(s1 s1Var) {
        this.f310606d = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activityL0;
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) this.f310606d.f310637e.F();
        if (bVar == null || (activityL0 = bVar.L0()) == null) {
            return;
        }
        s35.m.b(activityL0).e();
    }
}
