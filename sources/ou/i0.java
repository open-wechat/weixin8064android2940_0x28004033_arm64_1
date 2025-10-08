package ou;

import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.event.OnBrandServiceEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f322394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322395e;

    public i0(o0 o0Var, String str) {
        this.f322394d = o0Var;
        this.f322395e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        o0 o0Var = this.f322394d;
        c0 c0Var = o0Var.f322418e;
        if (c0Var != null) {
            c0Var.d0(new OnBrandServiceEvent().f139165d, this.f322395e);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(o0Var.Ra(), "brandServiceBiz is null!", null);
        }
    }
}
