package vf2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;

/* loaded from: classes9.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyHomeUIC f381364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381365e;

    public p0(NearbyHomeUIC nearbyHomeUIC, int i16) {
        this.f381364d = nearbyHomeUIC;
        this.f381365e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ea.i iVarK;
        NearbyHomeUIC nearbyHomeUIC = this.f381364d;
        AppCompatActivity activity = nearbyHomeUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(m0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int i16 = this.f381365e;
        int iC3 = nearbyHomeUIC.C3(i16);
        TabLayout tabLayoutE3 = ((m0) c1VarA).E3();
        if (tabLayoutE3 != null && (iVarK = tabLayoutE3.k(iC3)) != null && !iVarK.a()) {
            iVarK.b();
        }
        nearbyHomeUIC.f114541i.onPageSelected(nearbyHomeUIC.C3(i16));
    }
}
