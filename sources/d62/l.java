package d62;

import androidx.lifecycle.k0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import yd2.h0;
import zd2.e0;

/* loaded from: classes3.dex */
public final class l implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f208372d;

    public l(q qVar) {
        this.f208372d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        boolean z16;
        yd2.k0 k0Var;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
        String str = "redDotObserver redDotMap: " + concurrentHashMap.size();
        kotlin.jvm.internal.o.g(str, "str");
        m2.j("FinderLiveViewPagerComm", "liveDataLog ".concat(str), null);
        q qVar = this.f208372d;
        c62.a aVar = (c62.a) n0.Y(qVar.f208383v.f226097e, 1);
        TabLayout tabLayout = qVar.f208380s;
        if (aVar == null || (k0Var = (yd2.k0) concurrentHashMap.get(aVar.f19811d)) == null || !k0Var.f434928a) {
            z16 = false;
        } else {
            StringBuilder sb6 = new StringBuilder("observed, show reddot:");
            sb6.append(!((e0) qVar.P0(e0.class)).D3());
            String str2 = sb6.toString();
            kotlin.jvm.internal.o.g(str2, "str");
            m2.j("FinderLiveViewPagerComm", "redDotFlowLog ".concat(str2), null);
            if (((e0) qVar.P0(e0.class)).D3()) {
                k0Var.f434928a = false;
                z16 = false;
            } else {
                ea.i iVarK = tabLayout.k(1);
                Object obj2 = iVarK != null ? iVarK.f219935a : null;
                f62.e eVar = obj2 instanceof f62.e ? (f62.e) obj2 : null;
                if (eVar != null) {
                    eVar.c(true);
                }
                e0 e0Var = (e0) qVar.P0(e0.class);
                m2.j("Finder.LiveBoxSlice", "redDotFlowLog ".concat("pauseRedDotPolling"), null);
                h0 h0Var = e0Var.f443740s;
                if (h0Var != null) {
                    h0Var.f434911f = false;
                }
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        ea.i iVarK2 = tabLayout.k(1);
        Object obj3 = iVarK2 != null ? iVarK2.f219935a : null;
        f62.e eVar2 = obj3 instanceof f62.e ? (f62.e) obj3 : null;
        if (eVar2 != null) {
            eVar2.c(false);
        }
    }
}
