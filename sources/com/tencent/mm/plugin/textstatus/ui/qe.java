package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class qe extends UIComponent implements ht4.o0, h54.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164274d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f164275e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f164276f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f164277g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f164278h;

    /* renamed from: i, reason: collision with root package name */
    public int f164279i;

    /* renamed from: m, reason: collision with root package name */
    public int f164280m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f164281n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164274d = oh5.h.a(new me(this, activity));
        this.f164275e = oh5.h.a(new le(this));
        this.f164276f = oh5.h.a(he.f164052d);
        this.f164277g = true;
        this.f164278h = oh5.h.a(new pe(this));
        oh5.h.a(new oe(this));
        this.f164281n = oh5.h.a(new ne(this));
    }

    public static final int B3(qe qeVar, ea.i iVar) {
        ce ceVar;
        qeVar.getClass();
        Object obj = iVar.f219935a;
        ge geVar = obj instanceof ge ? (ge) obj : null;
        if (geVar == null || (ceVar = geVar.f164009e) == null) {
            return 0;
        }
        return ceVar.f163861b;
    }

    public static final void C3(qe qeVar, ea.i iVar, boolean z16) {
        MMActivity mMActivity;
        qeVar.getClass();
        Object obj = iVar.f219935a;
        if (obj instanceof ge) {
            if (!z16) {
                ge geVar = (ge) obj;
                geVar.b(R.color.f35705jj);
                geVar.a(false);
                return;
            }
            ge geVar2 = (ge) obj;
            geVar2.b(R.color.a0c);
            geVar2.a(true);
            if (iVar.f219939e == 0) {
                AppCompatActivity activity = qeVar.getActivity();
                mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
                if (mMActivity != null) {
                    mMActivity.showOptionMenu(true);
                    return;
                }
                return;
            }
            AppCompatActivity activity2 = qeVar.getActivity();
            mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
            if (mMActivity != null) {
                mMActivity.showOptionMenu(false);
            }
        }
    }

    public final void D3(ea.i iVar, ce ceVar) {
        ViewGroup.LayoutParams layoutParams;
        int i16 = iVar.f219939e;
        Objects.toString(ceVar);
        Object obj = iVar.f219935a;
        ge geVar = obj instanceof ge ? (ge) obj : null;
        if (geVar != null) {
            geVar.f164009e = ceVar;
            int i17 = ceVar.f163860a;
            oh5.g gVar = geVar.f164008d;
            oh5.g gVar2 = geVar.f164007c;
            if (i17 == 0) {
                TextView textView = (TextView) ((oh5.n) gVar2).getValue();
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view = (View) ((oh5.n) gVar).getValue();
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (i17 == 1) {
                TextView textView2 = (TextView) ((oh5.n) gVar2).getValue();
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = (TextView) ((oh5.n) gVar2).getValue();
                if (textView3 != null) {
                    textView3.setText("+" + ceVar.f163861b);
                }
                View view2 = (View) ((oh5.n) gVar).getValue();
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (i17 == 2) {
                View view3 = (View) ((oh5.n) gVar).getValue();
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC", "attachRedInfo", "(Lcom/google/android/material/tabs/TabLayout$Tab;Lcom/tencent/mm/plugin/textstatus/ui/TextStatusPagerUIC$RedInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView4 = (TextView) ((oh5.n) gVar2).getValue();
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            ea.k kVar = iVar.f219942h;
            if (!(kVar instanceof View)) {
                kVar = null;
            }
            if (kVar == null || (layoutParams = kVar.getLayoutParams()) == null) {
                return;
            }
            layoutParams.width = -2;
            ea.k kVar2 = iVar.f219942h;
            ea.k kVar3 = kVar2 instanceof View ? kVar2 : null;
            if (kVar3 == null) {
                return;
            }
            kVar3.setLayoutParams(layoutParams);
        }
    }

    public final be E3() {
        return (be) ((oh5.n) this.f164274d).getValue();
    }

    public final TabLayout F3() {
        Object value = ((oh5.n) this.f164278h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TabLayout) value;
    }

    public final void G3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusPagerUIC", "markShownTime: " + i16, null);
        if (i16 == 0) {
            r44.f0.f341985a.F(nt0.kc.e());
        } else {
            if (i16 != 1) {
                return;
            }
            e54.x xVar = e54.x.f218689d;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LASTTIME_CONV_TAB_SHOWN_INT, Integer.valueOf(nt0.kc.e()));
        }
    }

    @Override // h54.b
    public void H3(String event, int i16, String str) {
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusPagerUIC", "onObserver() called with: event = " + event + ", eventId = " + i16, null);
        I3(0);
        if (F3().getSelectedTabPosition() == 0) {
            G3(0);
        }
    }

    public final void I3(int i16) {
        ea.i iVarK;
        if (i16 == -1 || (iVarK = F3().k(i16)) == null) {
            return;
        }
        D3(iVarK, E3().a(i16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        e54.x xVar = e54.x.f218689d;
        xVar.t();
        xVar.p().remove(this);
        xVar.n().remove(this);
        xVar.q().remove(this);
        r44.f0 f0Var = r44.f0.f341985a;
        f0Var.K(this, null);
        f0Var.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(y44.m.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y44.m.B3((y44.m) c1VarA, 4, 0, 0, 0, 14, null);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        Objects.toString(u0Var);
        ht4.q0 q0Var = u0Var != null ? u0Var.f264844c : null;
        int i16 = 1;
        if (q0Var instanceof b64.i ? true : q0Var instanceof b64.k) {
            i16 = 0;
        } else {
            if (!(q0Var instanceof c54.a ? true : q0Var instanceof c54.b)) {
                i16 = -1;
            }
        }
        I3(i16);
        if (i16 == F3().getSelectedTabPosition()) {
            G3(i16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        e54.x.f218689d.t();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        TextView textView;
        com.tencent.mm.ui.y9 controller;
        if (this.f164277g) {
            AppCompatActivity activity = getActivity();
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity != null && (controller = mMActivity.getController()) != null) {
                AppCompatActivity activity2 = getActivity();
                controller.f199242j0 = R.layout.cyj;
                controller.O(activity2);
            }
            int count = E3().getCount();
            for (int i16 = 0; i16 < count; i16++) {
                be beVarE3 = E3();
                TabLayout tabLayoutF3 = F3();
                beVarE3.getClass();
                ea.i iVarL = tabLayoutF3.l();
                new ge(iVarL);
                be beVarE32 = E3();
                beVarE32.getClass();
                CharSequence pageTitle = beVarE32.getPageTitle(i16);
                qe qeVar = beVarE32.f163811d;
                qeVar.getClass();
                Object obj = iVarL.f219935a;
                if ((obj instanceof ge) && (textView = (TextView) ((oh5.n) ((ge) obj).f164006b).getValue()) != null) {
                    textView.setText(pageTitle);
                }
                qeVar.D3(iVarL, beVarE32.a(i16));
                F3().d(iVarL, false);
            }
            ViewPager viewPager = (ViewPager) getActivity().findViewById(R.id.kod);
            F3().a(new ie(viewPager, this));
            viewPager.addOnPageChangeListener(new je(F3()));
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ea.i iVarK = F3().k(((Number) ((oh5.n) ((y44.j) zVar.a((AppCompatActivity) context).a(y44.j.class)).f429759f).getValue()).intValue());
            if (iVarK != null) {
                iVarK.b();
            }
            AppCompatActivity activity3 = getActivity();
            MMActivity mMActivity2 = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
            if (mMActivity2 != null) {
                mMActivity2.setMMTitle("");
            }
            AppCompatActivity activity4 = getActivity();
            MMActivity mMActivity3 = activity4 instanceof MMActivity ? (MMActivity) activity4 : null;
            if (mMActivity3 != null) {
                mMActivity3.setBackBtn(new ke(this));
            }
            e54.x xVar = e54.x.f218689d;
            xVar.p().add(this);
            xVar.n().add(this);
            xVar.q().add(this);
            this.f164277g = false;
        }
        e54.x xVar2 = e54.x.f218689d;
        int iE = nt0.kc.e();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LASTTIME_NOTIFY_SHOWN_INT, Integer.valueOf(iE));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LASTTIME_LIKE_TAB_SHOWN_INT, Integer.valueOf(iE));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LASTTIME_CONV_TAB_SHOWN_INT, Integer.valueOf(iE));
    }
}
