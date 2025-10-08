package lh2;

import android.view.View;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import tw4.e1;

/* loaded from: classes9.dex */
public final class q implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298163d;

    public q(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298163d = nearbyPersonV1UIC;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298163d;
        if (nearbyPersonV1UIC.f115166u) {
            return false;
        }
        nearbyPersonV1UIC.f115166u = true;
        if (nearbyPersonV1UIC.f115169x) {
            m2.j("NearbyPersonUIC", "dismissTipDialog", null);
            r3 r3Var = nearbyPersonV1UIC.f115158m;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            nearbyPersonV1UIC.f115158m = null;
            f0.e(11);
            return false;
        }
        if (z16) {
            r3 r3Var2 = nearbyPersonV1UIC.f115158m;
            if (r3Var2 != null) {
                r3Var2.setMessage(nearbyPersonV1UIC.getString(R.string.h61));
            }
            nearbyPersonV1UIC.f115167v = new b(f17, f16, (int) d17);
            e60.e eVar = (e60.e) n0.c(e60.e.class);
            int i17 = nearbyPersonV1UIC.f115163r;
            b bVar = nearbyPersonV1UIC.f115167v;
            kotlin.jvm.internal.o.d(bVar);
            float f18 = bVar.f298122b;
            b bVar2 = nearbyPersonV1UIC.f115167v;
            kotlin.jvm.internal.o.d(bVar2);
            float f19 = bVar2.f298121a;
            b bVar3 = nearbyPersonV1UIC.f115167v;
            kotlin.jvm.internal.o.d(bVar3);
            int i18 = bVar3.f298123c;
            ((d60.e) eVar).getClass();
            nearbyPersonV1UIC.f298125d = new sb3.f(i17, f18, f19, i18, i16, "", "");
            s1 s1VarD = j1.d();
            Object obj = nearbyPersonV1UIC.f298125d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            s1VarD.g((n1) obj);
            m2.j("NearbyPersonUIC", "onGetLocation doScene", null);
        } else {
            f0.e(11);
            m2.j("NearbyPersonUIC", "dismissTipDialog", null);
            r3 r3Var3 = nearbyPersonV1UIC.f115158m;
            if (r3Var3 != null) {
                r3Var3.dismiss();
            }
            nearbyPersonV1UIC.f115158m = null;
            View viewFindViewById = nearbyPersonV1UIC.getRootView().findViewById(R.id.k5p);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$onLocationGet$1", "onGetLocation", "(ZFFIDDD)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$onLocationGet$1", "onGetLocation", "(ZFFIDDD)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ListView listView = nearbyPersonV1UIC.f115156h;
            kotlin.jvm.internal.o.d(listView);
            listView.setVisibility(8);
            nearbyPersonV1UIC.f115164s = true;
            if (!nearbyPersonV1UIC.f115168w && !l2.a()) {
                nearbyPersonV1UIC.f115168w = true;
                e1.B(nearbyPersonV1UIC.getActivity(), nearbyPersonV1UIC.getString(R.string.fs_), nearbyPersonV1UIC.getString(R.string.yv), nearbyPersonV1UIC.getString(R.string.g6z), nearbyPersonV1UIC.getString(R.string.sg), false, new p(nearbyPersonV1UIC), null);
            }
        }
        return false;
    }
}
