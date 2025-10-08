package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsOldItemContactEvent;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.dy;
import com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.m7;
import com.tencent.mm.plugin.sns.ui.mh;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.q4;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.w4;
import com.tencent.mm.plugin.sns.ui.widget.c3;
import com.tencent.mm.plugin.sns.ui.widget.p2;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vending.base.Vending;
import java.util.ArrayList;
import java.util.HashMap;
import r53.i3;
import uu3.z3;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class w1 extends j implements w4, q4, com.tencent.mm.modelbase.u0, RecyclerView.a {

    /* renamed from: d, reason: collision with root package name */
    public final mt3.a1 f159140d;

    /* renamed from: e, reason: collision with root package name */
    public pp f159141e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ui.l1 f159142f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f159143g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f159144h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f159145i;

    /* renamed from: m, reason: collision with root package name */
    public int f159146m;

    /* renamed from: n, reason: collision with root package name */
    public int f159147n;

    /* renamed from: o, reason: collision with root package name */
    public de5.c f159148o;

    /* renamed from: p, reason: collision with root package name */
    public final t1 f159149p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f159140d = new mt3.a1(activity, 0);
        this.f159143g = new HashMap();
        this.f159144h = new HashMap();
        this.f159145i = new ArrayList();
        this.f159149p = new t1(this);
    }

    public final void B3() {
        SnsMethodCalculate.markStartTimeMs("releaseADAbout", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        this.f159140d.g();
        cr3.k.f205599h.d();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        mt3.i.f306687d.b();
        mt3.t.f306821d.b();
        mt3.x.f306855d.b();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.model.AdModelManager$Companion");
        z3.f376104e.a().b();
        SnsMethodCalculate.markEndTimeMs("releaseADAbout", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    public final void C3() {
        SnsMethodCalculate.markStartTimeMs("releaseBase", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var = this.f159142f;
        if (l1Var != null) {
            l1Var.c();
        }
        this.f159142f = null;
        this.f159143g.clear();
        this.f159144h.clear();
        this.f159145i.clear();
        mt3.u1.a(100, this.f159146m);
        mt3.u1.a(202, this.f159147n);
        m2.j("MicroMsg.OldVersionUIC", "maxItemIndex:" + this.f159147n + " current ItemIndex:" + this.f159146m, null);
        c3.a();
        c3.f161246e.h(null);
        p2.a();
        p2.f161374d.e(null);
        rg0.j1.n().f345592b.s(218, this);
        SnsMethodCalculate.markEndTimeMs("releaseBase", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    public final void D3() {
        SnsMethodCalculate.markStartTimeMs("releaseBaseAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        pp ppVar = this.f159141e;
        if (ppVar != null) {
            ppVar.b();
        }
        pp ppVar2 = this.f159141e;
        if (ppVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            com.tencent.mm.plugin.sns.ui.q1 q1Var = ppVar2.f160264v;
            if (q1Var != null) {
                SnsMethodCalculate.markStartTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
                q1Var.f160310a = null;
                SnsMethodCalculate.markEndTimeMs("releaseCallBack", "com.tencent.mm.plugin.sns.ui.ClickableCallBack");
            }
            SnsMethodCalculate.markEndTimeMs("releaseClickable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        if (this.f159141e != null) {
            SnsMethodCalculate.markStartTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            SnsMethodCalculate.markEndTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        pp ppVar3 = this.f159141e;
        if (ppVar3 != null) {
            SnsMethodCalculate.markStartTimeMs("removeLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ppVar3.f160262t.clear();
            SnsMethodCalculate.markEndTimeMs("removeLikedCallback", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        pp ppVar4 = this.f159141e;
        if (ppVar4 != null) {
            ppVar4.a();
        }
        this.f159141e = null;
        SnsMethodCalculate.markEndTimeMs("releaseBaseAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean F5(View view) {
        dy dyVar;
        com.tencent.mm.plugin.sns.ui.j jVar;
        SnsMethodCalculate.markStartTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var = this.f159142f;
        if (l1Var != null && (jVar = l1Var.f159705t) != null) {
            jVar.e();
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var2 = this.f159142f;
        if (l1Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            m7 m7Var = l1Var2.f159707v;
            SnsMethodCalculate.markEndTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            if (m7Var != null) {
                m7Var.c();
            }
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var3 = this.f159142f;
        boolean zA = (l1Var3 == null || (dyVar = l1Var3.f159704s) == null) ? false : dyVar.a(view);
        SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return zA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        SnsMethodCalculate.markStartTimeMs("onChildViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        kotlin.jvm.internal.o.g(view, "view");
        SnsMethodCalculate.markEndTimeMs("onChildViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public void a2(String str) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean d1() {
        m7 m7Var;
        SnsMethodCalculate.markStartTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var = this.f159142f;
        if ((l1Var != null ? l1Var.f159704s : null) == null) {
            SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("removeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var2 = this.f159142f;
        if ((l1Var2 != null ? l1Var2.f159705t : null) != null) {
            kotlin.jvm.internal.o.d(l1Var2);
            l1Var2.f159705t.e();
        }
        SnsMethodCalculate.markEndTimeMs("removeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("removeOpenIMUnLikeView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var3 = this.f159142f;
        if (l1Var3 != null) {
            SnsMethodCalculate.markStartTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            m7Var = l1Var3.f159707v;
            SnsMethodCalculate.markEndTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        } else {
            m7Var = null;
        }
        if (m7Var != null) {
            com.tencent.mm.plugin.sns.ui.l1 l1Var4 = this.f159142f;
            kotlin.jvm.internal.o.d(l1Var4);
            SnsMethodCalculate.markStartTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            m7 m7Var2 = l1Var4.f159707v;
            SnsMethodCalculate.markEndTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            m7Var2.c();
        }
        SnsMethodCalculate.markEndTimeMs("removeOpenIMUnLikeView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("removeCommentEmojiView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        com.tencent.mm.plugin.sns.ui.l1 l1Var5 = this.f159142f;
        if ((l1Var5 != null ? l1Var5.f159708w : null) != null) {
            kotlin.jvm.internal.o.d(l1Var5);
            l1Var5.f159708w.a();
        }
        SnsMethodCalculate.markEndTimeMs("removeCommentEmojiView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        IListener iListener = com.tencent.mm.plugin.sns.abtest.a.f152811b;
        SnsMethodCalculate.markStartTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        SnsMethodCalculate.markEndTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        com.tencent.mm.plugin.sns.ui.l1 l1Var6 = this.f159142f;
        kotlin.jvm.internal.o.d(l1Var6);
        boolean zD = l1Var6.f159704s.d();
        SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return zD;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return Integer.MAX_VALUE;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public SnsInfo getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        SnsInfo snsInfoG1 = ((pz3.a) ((ImproveDataUIC) d05.z.f207384a.a(activity).a(ImproveDataUIC.class)).F3().f143239o.get(i16)).k().g1();
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return snsInfoG1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        SnsMethodCalculate.markStartTimeMs("onChildViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        kotlin.jvm.internal.o.g(view, "view");
        SnsMethodCalculate.markEndTimeMs("onChildViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public vs l1(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        SnsInfo snsInfoG1 = ((pz3.a) ((ImproveDataUIC) d05.z.f207384a.a(activity).a(ImproveDataUIC.class)).F3().f143239o.get(i16)).k().g1();
        SnsObject snsObjectE = s5.e(snsInfoG1);
        kotlin.jvm.internal.o.f(snsObjectE, "getMergeSnsObject(...)");
        vs vsVarC0 = pw3.x0.C0(snsInfoG1, snsObjectE, getActivity(), this.f159141e, false, ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa(), fz3.d.f234378a.k(), this.f159143g, this.f159144h, this.f159145i);
        SnsMethodCalculate.markEndTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return vsVarC0;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public void notifyDataSetChanged() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsCommentFooter snsCommentFooter;
        SnsCommentFooter snsCommentFooter2;
        SnsCommentFooter snsCommentFooter3;
        SnsCommentFooter snsCommentFooter4;
        SnsCommentFooter snsCommentFooter5;
        SnsCommentFooter snsCommentFooter6;
        SnsCommentFooter snsCommentFooter7;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        super.onActivityResult(i16, i17, intent);
        if (i16 == 2333 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (!x8.K0(stringExtra)) {
                kotlin.jvm.internal.o.d(stringExtra);
                String[] strArr = (String[]) new wk5.t(",").e(stringExtra, 0).toArray(new String[0]);
                if (!(strArr.length == 0)) {
                    com.tencent.mm.plugin.sns.ui.l1 l1Var = this.f159142f;
                    if (l1Var != null && (snsCommentFooter7 = l1Var.f159697l) != null) {
                        snsCommentFooter7.L();
                    }
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str = strArr[0];
                    ((o53.a) u0Var).getClass();
                    String strC = nt0.x1.c(str);
                    if (!x8.K0(strC)) {
                        com.tencent.mm.plugin.sns.ui.l1 l1Var2 = this.f159142f;
                        if (l1Var2 != null && (snsCommentFooter6 = l1Var2.f159697l) != null) {
                            snsCommentFooter6.o();
                        }
                        com.tencent.mm.plugin.sns.ui.l1 l1Var3 = this.f159142f;
                        if (l1Var3 != null && (snsCommentFooter5 = l1Var3.f159697l) != null) {
                            snsCommentFooter5.setText("@" + strC + ' ');
                        }
                        com.tencent.mm.plugin.sns.ui.l1 l1Var4 = this.f159142f;
                        if (l1Var4 != null && (snsCommentFooter4 = l1Var4.f159697l) != null) {
                            snsCommentFooter4.setCommentAtPrefix("@" + strC + ' ');
                        }
                        com.tencent.mm.plugin.sns.ui.l1 l1Var5 = this.f159142f;
                        if (l1Var5 != null && (snsCommentFooter3 = l1Var5.f159697l) != null) {
                            snsCommentFooter3.setCommentInfo(new mv5());
                        }
                        com.tencent.mm.plugin.sns.ui.l1 l1Var6 = this.f159142f;
                        mv5 commentInfo = (l1Var6 == null || (snsCommentFooter2 = l1Var6.f159697l) == null) ? null : snsCommentFooter2.getCommentInfo();
                        if (commentInfo != null) {
                            commentInfo.f405204d = strArr[0];
                        }
                        com.tencent.mm.plugin.sns.ui.l1 l1Var7 = this.f159142f;
                        if (l1Var7 != null && (snsCommentFooter = l1Var7.f159697l) != null) {
                            snsCommentFooter.setCommentFlag(8);
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onBeforeFinish", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        super.onBeforeFinish(intent);
        rd5.u0 u0Var = rd5.t0.f344539d;
        u1 u1Var = new u1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f159148o = t0Var.z(u1Var, 1500L, false);
        SnsMethodCalculate.markEndTimeMs("onBeforeFinish", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        c3.a();
        c3.f161246e.f();
        p2.a();
        p2.f161374d.d();
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.sns.ui.j jVar;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        z3 z3VarA = z3.f376104e.a();
        Activity activity = getContext();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("DynamicView.Preloader", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        z3VarA.f376108c = activity;
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        c3.a();
        c3 c3Var = c3.f161246e;
        c3Var.f();
        p2.a();
        p2 p2Var = p2.f161374d;
        p2Var.d();
        c3.a();
        c3Var.h(getActivity());
        p2.a();
        p2Var.e(getActivity());
        SnsMethodCalculate.markStartTimeMs("handleAdExposeReport", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        getRecycleView().f(this.f159149p);
        getRecycleView().O(this);
        SnsMethodCalculate.markEndTimeMs("handleAdExposeReport", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        Intent intent = getActivity().getIntent();
        boolean booleanExtra = intent.getBooleanExtra("is_sns_notify_open", true);
        String stringExtra = intent.getStringExtra("new_feed_id");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var = new com.tencent.mm.plugin.sns.ui.l1(getActivity(), booleanExtra ? 1 : 0, stringExtra, intent.getIntExtra("sns_unread_count", 0), String.valueOf(System.currentTimeMillis()));
        this.f159142f = l1Var;
        mt3.a1 a1Var = this.f159140d;
        l1Var.l(a1Var);
        com.tencent.mm.plugin.sns.ui.l1 l1Var2 = this.f159142f;
        if (l1Var2 != null) {
            View decorView = getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
            l1Var2.f159698m = (FrameLayout) decorView;
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var3 = this.f159142f;
        if (l1Var3 != null) {
            l1Var3.f159700o = new mh(getContext());
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        com.tencent.mm.plugin.sns.ui.l1 l1Var4 = this.f159142f;
        this.f159141e = new pp(mMActivity, null, l1Var4 != null ? l1Var4.f159709x : null, l1Var4, 10, this);
        m2.j("MicroMsg.OldVersionUIC", "onCreate", null);
        com.tencent.mm.plugin.sns.ui.l1 l1Var5 = this.f159142f;
        if (l1Var5 != null) {
            AppCompatActivity activity3 = getActivity();
            pp ppVar = this.f159141e;
            com.tencent.mm.plugin.sns.ui.l1 l1Var6 = this.f159142f;
            l1Var5.f159704s = new dy(activity3, ppVar, l1Var6 != null ? l1Var6.f159698m : null, null);
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var7 = this.f159142f;
        if (l1Var7 != null) {
            l1Var7.f159696k = this.f159141e;
        }
        if (l1Var7 != null) {
            l1Var7.f159697l = (SnsCommentFooter) getActivity().findViewById(R.id.c76);
        }
        pp ppVar2 = this.f159141e;
        if (ppVar2 != null) {
            SnsMethodCalculate.markStartTimeMs("setCommentEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ppVar2.f160268z = this;
            SnsMethodCalculate.markEndTimeMs("setCommentEvent", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var8 = this.f159142f;
        if (l1Var8 != null) {
            Activity context = getContext();
            pp ppVar3 = this.f159141e;
            com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar3 != null ? ppVar3.f160248f : null;
            com.tencent.mm.plugin.sns.ui.l1 l1Var9 = this.f159142f;
            l1Var8.f159706u = new ex3.b(context, iVar, l1Var9 != null ? l1Var9.f159698m : null, null);
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var10 = this.f159142f;
        if (l1Var10 != null) {
            Activity context2 = getContext();
            pp ppVar4 = this.f159141e;
            com.tencent.mm.plugin.sns.ui.listener.i iVar2 = ppVar4 != null ? ppVar4.f160248f : null;
            com.tencent.mm.plugin.sns.ui.l1 l1Var11 = this.f159142f;
            l1Var10.f159705t = new com.tencent.mm.plugin.sns.ui.j(context2, iVar2, l1Var11 != null ? l1Var11.f159698m : null, null, l1Var11 != null ? l1Var11.f159706u : null);
        }
        com.tencent.mm.plugin.sns.ui.l1 l1Var12 = this.f159142f;
        if (l1Var12 != null && (jVar = l1Var12.f159705t) != null) {
            SnsMethodCalculate.markStartTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            jVar.f159539d = a1Var;
            SnsMethodCalculate.markEndTimeMs("setSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        }
        rg0.j1.n().f345592b.a(218, this);
        Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
        kotlin.jvm.internal.o.f(defaultDisplay, "getDefaultDisplay(...)");
        int height = defaultDisplay.getHeight();
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        androidx.appcompat.app.b supportActionBar = ((MMActivity) activity4).getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        a1Var.z(height, supportActionBar.j(), getContext());
        ImproveRecyclerView recycleView = getRecycleView();
        g4.p0.a(recycleView, new v1(recycleView, this));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        m2.j("MicroMsg.OldVersionUIC", "onDestroy", null);
        de5.c cVar = this.f159148o;
        if (cVar != null) {
            cVar.cancel(false);
        }
        D3();
        C3();
        B3();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        super.onPause();
        this.f159140d.r();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        super.onResume();
        m2.j("MicroMsg.OldVersionUIC", "onResume", null);
        this.f159140d.t();
        new SnsOldItemContactEvent().e();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        androidx.lifecycle.c1 c1VarA;
        r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        boolean z16 = false;
        if (n1Var != null && n1Var.getType() == 218) {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            q2 q2Var = (q2) n1Var;
            if (q2Var.O() == 1 || q2Var.O() == 6 || q2Var.O() == 4) {
                com.tencent.mm.plugin.sns.ui.l1 l1Var = this.f159142f;
                if (l1Var != null && (r3Var = l1Var.f159710y) != null) {
                    r3Var.dismiss();
                }
                synchronized (ug0.k.f372755i) {
                    rg0.j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                }
                pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
                long jP = q2Var.P();
                SnsMethodCalculate.markStartTimeMs("postADInfoUpdateEventBySnsID$default", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
                fVar.S3(jP, kt4.b.f294021d);
                SnsMethodCalculate.markEndTimeMs("postADInfoUpdateEventBySnsID$default", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    public void onScrollStateChangedInMain(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        super.onScrollStateChangedInMain(recyclerView, struct, i16);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((tr3.f) zVar.a((AppCompatActivity) context).a(tr3.f.class)).d2();
        ArrayList<g0> arrayListA = struct.a();
        SnsMethodCalculate.markStartTimeMs("notifyItemScrollStateEvent", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        arrayListA.size();
        if (i16 == 0) {
            for (g0 g0Var : arrayListA) {
                g0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
                SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
                KeyEvent.Callback callback = g0Var.f159017c;
                if (callback instanceof x4) {
                    ((x4) callback).d2();
                } else if (callback instanceof OldVersionItemView) {
                    OldVersionItemView oldVersionItemView = (OldVersionItemView) callback;
                    oldVersionItemView.getClass();
                    SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
                    View view = oldVersionItemView.f158862n;
                    Object tag = view != null ? view.getTag() : null;
                    BaseTimeLineItem.BaseViewHolder baseViewHolder = tag instanceof BaseTimeLineItem.BaseViewHolder ? (BaseTimeLineItem.BaseViewHolder) tag : null;
                    Object obj = baseViewHolder != null ? baseViewHolder.f159379m0 : null;
                    if (obj instanceof x4) {
                        ((x4) obj).d2();
                    }
                    SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyItemScrollStateEvent", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public Vending s1() {
        SnsMethodCalculate.markStartTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        return null;
    }
}
