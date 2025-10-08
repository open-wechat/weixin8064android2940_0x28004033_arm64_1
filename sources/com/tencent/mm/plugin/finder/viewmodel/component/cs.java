package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderHomeTabFeedBackBubbleView;
import com.tencent.mm.plugin.finder.view.FinderLoadBar;
import com.tencent.mm.plugin.finder.view.FinderProcessBar;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.ec2;
import wq4.xh4;

/* loaded from: classes2.dex */
public final class cs extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public ec2 f126019d;

    /* renamed from: e, reason: collision with root package name */
    public sf2.u0 f126020e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.r9 f126021f;

    /* renamed from: g, reason: collision with root package name */
    public tr f126022g;

    /* renamed from: h, reason: collision with root package name */
    public pi f126023h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f126024i;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f126025m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126024i = oh5.h.a(new wr(this));
    }

    public final Integer B3() {
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        if (finderHomeTabFragment != null) {
            return Integer.valueOf(finderHomeTabFragment.f121580p);
        }
        return null;
    }

    public final void C3() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment).a(l1.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            l1 l1Var = (l1) c1VarA;
            com.tencent.mm.plugin.finder.convert.pf pfVar = l1Var.f126962i;
            if (pfVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderNegativeFeedBackUIC", "hideFeedBackBubble but fullMergedHeaderConvert is null!", null);
                return;
            }
            c75.s0 s0Var = l1Var.f126963m;
            if (s0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderNegativeFeedBackUIC", "hideFeedBackBubble but holder is null!", null);
                return;
            }
            FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView = pfVar.f98565q;
            if (finderHomeTabFeedBackBubbleView != null) {
                finderHomeTabFeedBackBubbleView.a("bubble_hide");
            }
            pfVar.r(s0Var, true, true);
        }
    }

    public final void D3() {
        FinderLoadBar finderLoadBar;
        ea.i iVar;
        pi piVar = this.f126023h;
        View view = (piVar == null || (iVar = piVar.f127412a) == null) ? null : iVar.f219940f;
        if (view != null) {
            view.setTouchDelegate(null);
        }
        pi piVar2 = this.f126023h;
        if (piVar2 == null || (finderLoadBar = piVar2.f127421j) == null) {
            return;
        }
        finderLoadBar.setOnClickListener(null);
    }

    public final void E3(String str) {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        D3();
        C3();
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        Integer numB3 = B3();
        if (finderHomeTabFragment == null || numB3 == null) {
            f0Var = null;
        } else {
            int iIntValue = numB3.intValue();
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            pi piVarL3 = ((fl) d05.z.f207384a.a(activity).a(fl.class)).L3(iIntValue);
            f0Var = oh5.f0.f319900a;
            if (piVarL3 != null) {
                View view = piVarL3.f127412a.f219940f;
                if (view != null) {
                    view.removeCallbacks(this.f126025m);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(" setTabStatusToNormal fragment=");
                sb6.append(getFragment());
                sb6.append(",tabType=");
                sb6.append(B3());
                sb6.append(",displayStatus=");
                qi qiVar = piVarL3.f127422k;
                sb6.append(qiVar.f127515a);
                com.tencent.mm.sdk.platformtools.m2.j("FinderNegativeFeedBackUIC", sb6.toString(), null);
                oi oiVar = qiVar.f127515a;
                if (oiVar == oi.f127299e || oiVar == oi.f127300f) {
                    F3(piVarL3, oi.f127298d, new bs(piVarL3, finderHomeTabFragment));
                }
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderNegativeFeedBackUIC", str + " setTabStatusToNormal fragment=" + getFragment() + ",tabType=" + B3() + ",finder tab is null!", null);
            }
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderNegativeFeedBackUIC", str + " setTabStatusToNormal fragment=" + getFragment() + ",tabType=" + B3(), null);
        }
    }

    public final void F3(pi piVar, oi oiVar, di5.a aVar) throws Resources.NotFoundException {
        FinderLoadBar finderLoadBar;
        int iOrdinal = oiVar.ordinal();
        if (iOrdinal == 0) {
            FinderLoadBar finderLoadBar2 = piVar.f127421j;
            if (finderLoadBar2 != null) {
                FinderProcessBar finderProcessBar = finderLoadBar2.f123470i;
                if (finderProcessBar != null) {
                    finderProcessBar.e();
                }
                finderLoadBar2.removeAllViews();
                finderLoadBar2.requestLayout();
                finderLoadBar2.invalidate();
                StringBuilder sb6 = new StringBuilder("hide cur status=");
                sb6.append(finderLoadBar2.f123471m);
                sb6.append(" processBar(");
                FinderProcessBar finderProcessBar2 = finderLoadBar2.f123470i;
                sb6.append(finderProcessBar2 != null ? finderProcessBar2.hashCode() : 0);
                sb6.append("),parent:");
                FinderProcessBar finderProcessBar3 = finderLoadBar2.f123470i;
                ViewParent parent = finderProcessBar3 != null ? finderProcessBar3.getParent() : null;
                sb6.append(parent != null ? parent.hashCode() : 0);
                sb6.append("; icon(");
                WeImageView weImageView = finderLoadBar2.f123469h;
                sb6.append(weImageView != null ? weImageView.hashCode() : 0);
                sb6.append("),parent:");
                WeImageView weImageView2 = finderLoadBar2.f123469h;
                ViewParent parent2 = weImageView2 != null ? weImageView2.getParent() : null;
                sb6.append(parent2 != null ? parent2.hashCode() : 0);
                finderLoadBar2.b(sb6.toString());
                finderLoadBar2.f123471m = com.tencent.mm.plugin.finder.view.xc.f125307d;
            }
        } else if (iOrdinal == 1) {
            FinderLoadBar finderLoadBar3 = piVar.f127421j;
            if (finderLoadBar3 != null) {
                finderLoadBar3.setVisibility(0);
            }
            FinderLoadBar finderLoadBar4 = piVar.f127421j;
            if (finderLoadBar4 != null) {
                FinderLoadBar.a(finderLoadBar4, false, null, null, 7, null);
            }
        } else if (iOrdinal == 2 && (finderLoadBar = piVar.f127421j) != null) {
            FinderLoadBar.c(finderLoadBar, null, null, 3, null);
        }
        qi qiVar = piVar.f127422k;
        qiVar.getClass();
        qiVar.f127515a = oiVar;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        RecyclerView recyclerViewF3;
        ec2 ec2Var = new ec2();
        try {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_NEGATIVE_FEED_BACK_CONF_STRING_SYNC, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            ec2Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h((String) objM));
            StringBuilder sb6 = new StringBuilder("init FinderNegativeFeedbackConfig=");
            Object obj = (xh4) ec2Var.getCustom(0);
            if (obj == null) {
                obj = "";
            }
            sb6.append(ah0.b0.g(obj));
            com.tencent.mm.sdk.platformtools.m2.j("FinderNegativeFeedBackUIC", sb6.toString(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderNegativeFeedBackUIC", e16, "", new Object[0]);
        }
        this.f126019d = ec2Var;
        Fragment fragment = getFragment();
        ec2 ec2Var2 = this.f126019d;
        xh4 xh4Var = ec2Var2 != null ? (xh4) ec2Var2.getCustom(0) : null;
        if (fragment != null && xh4Var != null && (recyclerViewF3 = ((u70) d05.z.f207384a.b(fragment).a(u70.class)).F3()) != null) {
            sf2.u0 u0Var = this.f126020e;
            if (u0Var == null) {
                u0Var = new sf2.u0("FinderNegativeFeedBackUIC", new sf2.r0(0L, 0, xh4Var.getInteger(1), false, false, 27, null));
            }
            this.f126020e = u0Var;
            u0Var.a(recyclerViewF3, true, sf2.u0.f355615i);
            sf2.u0 u0Var2 = this.f126020e;
            if (u0Var2 != null) {
                u0Var2.f355624h = new yr(this);
            }
        }
        if (this.f126021f == null) {
            ur urVar = new ur(this);
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).f125541n.add(urVar);
            this.f126021f = urVar;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        RecyclerView recyclerViewF3;
        sf2.u0 u0Var;
        androidx.recyclerview.widget.t2 t2Var;
        super.onStop();
        Fragment fragment = getFragment();
        if (fragment != null && (recyclerViewF3 = ((u70) d05.z.f207384a.b(fragment).a(u70.class)).F3()) != null && (u0Var = this.f126020e) != null && (t2Var = u0Var.f355623g) != null) {
            recyclerViewF3.U0(t2Var);
        }
        sf2.u0 u0Var2 = this.f126020e;
        if (u0Var2 != null) {
            u0Var2.f355624h = null;
        }
        E3("onStop");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126024i = oh5.h.a(new wr(this));
    }
}
