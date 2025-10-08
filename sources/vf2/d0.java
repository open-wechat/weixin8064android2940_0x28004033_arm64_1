package vf2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;

/* loaded from: classes3.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f381320d;

    public d0(m0 m0Var) {
        this.f381320d = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity activity = this.f381320d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        AbsNearByFragment absNearByFragmentB3 = ((NearbyHomeUIC) d05.z.f207384a.a(activity).a(NearbyHomeUIC.class)).B3();
        if (absNearByFragmentB3 != null) {
            absNearByFragmentB3.f0();
        }
    }
}
