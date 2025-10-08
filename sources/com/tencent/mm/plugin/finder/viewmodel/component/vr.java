package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class vr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cs f128130d;

    public vr(cs csVar) {
        this.f128130d = csVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        qi qiVar;
        qi qiVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderNegativeFeedBackUIC$feedBackClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cs csVar = this.f128130d;
        pi piVar = csVar.f126023h;
        if (((piVar == null || (qiVar2 = piVar.f127422k) == null) ? null : qiVar2.f127515a) != oi.f127299e) {
            StringBuilder sb6 = new StringBuilder("feedBack click but displayStatus=");
            pi piVar2 = csVar.f126023h;
            sb6.append((piVar2 == null || (qiVar = piVar2.f127422k) == null) ? null : qiVar.f127515a);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.s("FinderNegativeFeedBackUIC", sb6.toString(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNegativeFeedBackUIC$feedBackClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Fragment fragment = csVar.getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        pi piVar3 = csVar.f126023h;
        if (finderHomeTabFragment == null || piVar3 == null) {
            f0Var = null;
        } else {
            View view2 = piVar3.f127412a.f219940f;
            if (view2 != null) {
                view2.removeCallbacks(csVar.f126025m);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            tr trVar = csVar.f126022g;
            if (trVar == null) {
                trVar = new tr(new WeakReference(csVar));
                u70 u70Var = (u70) d05.z.f207384a.b(finderHomeTabFragment).a(u70.class);
                u70Var.getClass();
                com.tencent.mm.plugin.finder.feed.or orVar = u70Var.f127987e;
                if (orVar == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                ((com.tencent.mm.plugin.finder.feed.gz) orVar).f101004s = trVar;
            }
            csVar.f126022g = trVar;
            trVar.f127941b = jCurrentTimeMillis;
            csVar.C3();
            finderHomeTabFragment.Z(new l75.a(4, jCurrentTimeMillis, 2));
            com.tencent.mm.sdk.platformtools.m2.j("FinderNegativeFeedBackUIC", "request id=" + jCurrentTimeMillis, null);
            csVar.F3(piVar3, oi.f127300f, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderNegativeFeedBackUIC", "request fail,fragment is null!", null);
        }
        csVar.D3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNegativeFeedBackUIC$feedBackClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
