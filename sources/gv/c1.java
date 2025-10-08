package gv;

import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.event.OnBrandServiceEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f256255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256256e;

    public c1(i1 i1Var, String str) {
        this.f256255d = i1Var;
        this.f256256e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        i1 i1Var = this.f256255d;
        v0 v0Var = i1Var.f256284e;
        if (v0Var != null) {
            v0Var.d0(new OnBrandServiceEvent().f139165d, this.f256256e);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(i1Var.hb(), "brandServiceBiz is null!", null);
        }
    }
}
