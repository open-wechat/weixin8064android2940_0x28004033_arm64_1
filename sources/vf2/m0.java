package vf2;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.extension.reddot.w9;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.HardTouchableLayout;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import pp2.z8;
import rg0.j1;
import wq4.al2;

/* loaded from: classes9.dex */
public final class m0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public pg2.g f381347d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f381348e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f381349f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f381350g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f381351h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f381352i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f381353m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f381348e = oh5.h.a(new r(activity));
        this.f381349f = oh5.h.a(new k0(activity));
        this.f381350g = oh5.h.a(new v(activity));
        this.f381351h = oh5.h.a(new w(activity));
        this.f381352i = oh5.h.a(new x(activity));
        this.f381353m = oh5.h.a(new l0(activity));
    }

    public static final ea.i B3(m0 m0Var, TabLayout tabLayout, Object obj) {
        m0Var.getClass();
        int tabCount = tabLayout.getTabCount();
        int i16 = 0;
        while (true) {
            if (i16 >= tabCount) {
                return null;
            }
            ea.i iVarK = tabLayout.k(i16);
            if ((iVarK != null ? iVarK.f219935a : null) instanceof q) {
                Object obj2 = iVarK.f219935a;
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.NearbyActionBarUIC.NearbyTab");
                q qVar = (q) obj2;
                if (obj instanceof Integer) {
                    if (qVar.f381367b == ((Number) obj).intValue()) {
                        return iVarK;
                    }
                } else {
                    continue;
                }
            }
            i16++;
        }
    }

    public static final void C3(m0 m0Var, int i16) {
        if (i16 == 1) {
            View view = (View) ((oh5.n) m0Var.f381350g).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) m0Var.f381351h).getValue()).setVisibility(8);
            View view2 = (View) ((oh5.n) m0Var.f381352i).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 2) {
            View view3 = (View) ((oh5.n) m0Var.f381350g).getValue();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 != 3) {
            m0Var.getClass();
            return;
        }
        View view4 = (View) ((oh5.n) m0Var.f381350g).getValue();
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) ((oh5.n) m0Var.f381351h).getValue()).setVisibility(8);
        View view5 = (View) ((oh5.n) m0Var.f381352i).getValue();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/nearby/NearbyActionBarUIC", "setMenuType", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void D3() {
        if (((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).aa()) {
            m2.j("NearbyActionBarUIC", "checkAddFootPrintRedDot: clear footprint red dot", null);
            z8.y(((w6) bv4.n0.c(w6.class)).ke(), 1014, null, null, 6, null);
        } else {
            m2.j("NearbyActionBarUIC", "checkAddFootPrintRedDot: add footprint red dot", null);
            ((w9) ((w6) bv4.n0.c(w6.class)).ke().j0()).a();
        }
    }

    public final TabLayout E3() {
        return (TabLayout) ((oh5.n) this.f381353m).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        al2 al2VarJ3;
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ((View) ((oh5.n) this.f381348e).getValue()).setOnClickListener(new y(this));
        oh5.g gVar = this.f381349f;
        ((HardTouchableLayout) ((oh5.n) gVar).getValue()).setOnSingleClickListener(new a0(this));
        ((HardTouchableLayout) ((oh5.n) gVar).getValue()).setOnDoubleClickListener(new c0(this));
        ((View) ((oh5.n) this.f381350g).getValue()).setOnClickListener(new e0(this));
        TextView textView = (TextView) ((oh5.n) this.f381351h).getValue();
        if (textView != null) {
            textView.setTextSize(1, 15.0f);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (((NearbyHomeUIC) zVar.a(activity).a(NearbyHomeUIC.class)).f114537e.size() == 2) {
            ViewGroup.LayoutParams layoutParams = ((HardTouchableLayout) ((oh5.n) gVar).getValue()).getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).leftMargin = 0;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        int i16 = 0;
        for (Object obj : ((NearbyHomeUIC) zVar.a(activity2).a(NearbyHomeUIC.class)).f114537e) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            AbsNearByFragment absNearByFragment = (AbsNearByFragment) obj;
            q qVar = new q(E3().l(), absNearByFragment.f114546p);
            boolean zIsEmpty = TextUtils.isEmpty(absNearByFragment.f114545o);
            TextView textView2 = qVar.f381368c;
            if (zIsEmpty) {
                String string = getContext().getString(absNearByFragment.f114544n);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                if (textView2 != null) {
                    textView2.setText(string);
                }
            } else {
                String title = absNearByFragment.f114545o;
                kotlin.jvm.internal.o.g(title, "title");
                if (textView2 != null) {
                    textView2.setText(title);
                }
            }
            E3().d(qVar.f381366a, false);
            i16 = i17;
        }
        E3().a(new s(this));
        ah0.v.x(k9.F, getActivity(), new f0(this));
        ah0.v.x(k9.G, getActivity(), new g0(this));
        ah0.v.x(k9.H, getActivity(), new h0(this));
        Fragment fragment = getFragment();
        if (fragment != null) {
            al2VarJ3 = ((jz) d05.z.f207384a.b(fragment).a(jz.class)).J3();
        } else {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            al2VarJ3 = ((jz) d05.z.f207384a.a(activity3).a(jz.class)).J3();
        }
        if (this.f381347d == null) {
            this.f381347d = new pg2.g(getContext(), 0, "", "", "", "");
        }
        pg2.g gVar2 = this.f381347d;
        if (gVar2 != null) {
            gVar2.a(al2VarJ3, true, true, new u(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        pg2.g gVar = this.f381347d;
        if (gVar != null) {
            j1.d().s(4210, gVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
