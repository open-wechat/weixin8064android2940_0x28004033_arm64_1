package com.tencent.mm.plugin.sns.ad.improve.base.item;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdCommonEvent;
import com.tencent.mm.plugin.sns.ad.widget.living.v;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import vr3.n;
import vr3.p;
import vr3.q;
import vr3.r;
import vr3.s;
import wr3.i;
import wr3.k;
import yr3.e;

/* loaded from: classes4.dex */
public abstract class d extends a {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f152994u = 0;

    /* renamed from: r, reason: collision with root package name */
    public LifeCycleAdItem$AdCommonEventListener f152995r;

    /* renamed from: s, reason: collision with root package name */
    public int f152996s;

    /* renamed from: t, reason: collision with root package name */
    public long f152997t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context outContext) {
        super(outContext);
        o.g(outContext, "outContext");
        this.f152996s = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$AdCommonEventListener] */
    public void c() {
        String str;
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        xr3.c cVar = this.f152988q;
        cVar.a("build");
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        cVar.a("buildLayout");
        s baseLayoutProvider = getBaseLayoutProvider();
        Context context = getContext();
        o.f(context, "getContext(...)");
        View viewC = baseLayoutProvider.c(context);
        cVar.c("buildLayout");
        if (viewC != null) {
            cVar.a("addRootView");
            q qVarB = getBaseLayoutProvider().b();
            n nVar = qVarB instanceof n ? (n) qVarB : null;
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("setItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                nVar.f385663a = this;
                SnsMethodCalculate.markEndTimeMs("setItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            cVar.c("addRootView");
            cVar.a("onConfigChange");
            SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
            boolean z16 = cz3.a.f207036d;
            SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
            SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
            getBaseLayoutProvider().a(z16 ? 1 : 0);
            cVar.c("onConfigChange");
            er3.a.i();
            er3.a.l();
            addView(viewC, new ViewGroup.LayoutParams(-1, -2));
            cVar.a("buildElements");
            b bVar = (b) this;
            SnsMethodCalculate.markStartTimeMs("buildElements", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
            q qVarB2 = bVar.getBaseLayoutProvider().b();
            o.e(qVarB2, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            n nVar2 = (n) qVarB2;
            r rVar = bVar.f152989v;
            p pVar = bVar.f152990w;
            bVar.setMAvatarElement(new wr3.d(nVar2, rVar, pVar));
            bVar.setMNickNameElement(new wr3.o(nVar2, rVar, pVar));
            bVar.setMAdTagElement(new wr3.a(nVar2, rVar, pVar));
            str = "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem";
            bVar.setMContentTextElement(new k(bVar.getMContext(), nVar2, rVar, pVar));
            bVar.setMLinkElement(new wr3.n(bVar.getMContext(), nVar2, rVar, pVar));
            bVar.setMAddressElement(new wr3.b(bVar.getMContext(), nVar2, rVar, pVar));
            bVar.setMCommentElement(new i(bVar.getMContext(), nVar2, rVar, pVar));
            bVar.setMTimeElement(new wr3.q(nVar2, rVar));
            bVar.setMChainElement(new wr3.p(bVar.getMContext(), nVar2, rVar, pVar));
            SnsMethodCalculate.markEndTimeMs("buildElements", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
            cVar.c("buildElements");
            cVar.a("buildMediaContent");
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getMediaContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                frameLayout = nVar.f385672j;
                SnsMethodCalculate.markEndTimeMs("getMediaContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            } else {
                frameLayout = null;
            }
            yr3.d dVar = (yr3.d) this;
            SnsMethodCalculate.markStartTimeMs("buildMediaContent", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            xr3.c cVar2 = dVar.D;
            cVar2.a("buildMediaContent");
            s sVar = dVar.I;
            Context context2 = dVar.getContext();
            o.f(context2, "getContext(...)");
            as3.a aVar = (as3.a) sVar;
            View viewC2 = aVar.c(context2);
            if (viewC2 != null) {
                if (frameLayout != null) {
                    frameLayout.addView(viewC2);
                }
                viewC2.setOnClickListener(dVar.Q);
                q qVarB3 = aVar.b();
                dVar.H = qVarB3 instanceof e ? (e) qVarB3 : null;
            }
            cVar2.b("buildMediaContent");
            SnsMethodCalculate.markEndTimeMs("buildMediaContent", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            cVar.c("buildMediaContent");
            cVar.a("buildBreakFrameContent");
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getBreakFrameContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markEndTimeMs("getBreakFrameContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markEndTimeMs("getItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            SnsMethodCalculate.markStartTimeMs("buildBreakFrameContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            SnsMethodCalculate.markEndTimeMs("buildBreakFrameContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            cVar.c("buildBreakFrameContent");
            cVar.a("buildBottomSubContent");
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                linearLayout = nVar.f385673k;
                SnsMethodCalculate.markEndTimeMs("getSubContentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            } else {
                linearLayout = null;
            }
            c cVar3 = (c) this;
            SnsMethodCalculate.markStartTimeMs("buildBottomSubContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
            SnsMethodCalculate.markStartTimeMs("buildBottomSubContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            SnsMethodCalculate.markEndTimeMs("buildBottomSubContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            if (linearLayout == null) {
                SnsMethodCalculate.markEndTimeMs("buildBottomSubContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
            } else {
                System.currentTimeMillis();
                cVar3.f152992y = linearLayout;
                linearLayout.setVisibility(0);
                ViewStub viewStub = new ViewStub(cVar3.getContext());
                viewStub.setId(R.id.g6y);
                er3.a.l();
                if (viewStub.getLayoutParams() == null) {
                    er3.a.l();
                    i16 = -2;
                    viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i16 = -2;
                    ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                    layoutParams.width = -2;
                    viewStub.setLayoutParams(layoutParams);
                }
                er3.a.l();
                if (viewStub.getLayoutParams() == null) {
                    er3.a.l();
                    viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(i16, i16));
                } else {
                    ViewGroup.LayoutParams layoutParams2 = viewStub.getLayoutParams();
                    layoutParams2.height = i16;
                    viewStub.setLayoutParams(layoutParams2);
                }
                cVar3.f152993z = viewStub;
                linearLayout.addView(viewStub);
                ViewStub viewStub2 = new ViewStub(cVar3.getContext());
                viewStub2.setId(R.id.q1f);
                er3.a.l();
                if (viewStub2.getLayoutParams() == null) {
                    er3.a.l();
                    i17 = -2;
                    viewStub2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
                } else {
                    i17 = -2;
                    ViewGroup.LayoutParams layoutParams3 = viewStub2.getLayoutParams();
                    layoutParams3.width = -2;
                    viewStub2.setLayoutParams(layoutParams3);
                }
                int iA = er3.b.a(32);
                if (viewStub2.getLayoutParams() == null) {
                    er3.a.l();
                    viewStub2.setLayoutParams(new ViewGroup.MarginLayoutParams(i17, iA));
                } else {
                    ViewGroup.LayoutParams layoutParams4 = viewStub2.getLayoutParams();
                    layoutParams4.height = iA;
                    viewStub2.setLayoutParams(layoutParams4);
                }
                int iF = is4.a.f(viewStub2.getContext(), R.dimen.f36384j);
                ViewGroup.LayoutParams layoutParams5 = viewStub2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = iF;
                }
                viewStub2.setLayoutResource(R.layout.ddi);
                cVar3.B = viewStub2;
                linearLayout.addView(viewStub2);
                System.currentTimeMillis();
                cVar3.hashCode();
                SnsMethodCalculate.markEndTimeMs("buildBottomSubContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.CommonBizAdItem");
            }
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getTimeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markEndTimeMs("getTimeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("getCommentLikeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsMethodCalculate.markEndTimeMs("getCommentLikeContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            }
            SnsMethodCalculate.markStartTimeMs("buildBaseLineContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            SnsMethodCalculate.markEndTimeMs("buildBaseLineContent", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
            cVar.c("buildBottomSubContent");
        } else {
            str = "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem";
        }
        SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        cVar.c("build");
        SnsMethodCalculate.markStartTimeMs("printAll", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        SnsMethodCalculate.markEndTimeMs("printAll", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.improve.base.item.AbstractAdItem");
        String str2 = str;
        SnsMethodCalculate.markStartTimeMs("initLifeCycleListener", str2);
        Context mContext = getMContext();
        y yVar = mContext instanceof y ? (y) mContext : null;
        if (yVar != null) {
            m2.j("LifeCycleAdItem", "initLifeCycleListener", null);
            androidx.lifecycle.o lifecycle = yVar.getLifecycle();
            if (lifecycle != null) {
                lifecycle.a(new f() { // from class: com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onDestroy(y owner) {
                        v vVar;
                        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        int i18 = d.f152994u;
                        SnsMethodCalculate.markStartTimeMs("access$deadCommonEventListener", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        d dVar2 = this.f152977d;
                        dVar2.getClass();
                        SnsMethodCalculate.markStartTimeMs("deadCommonEventListener", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        m2.j("LifeCycleAdItem", "deadCommonEventListener", null);
                        System.currentTimeMillis();
                        LifeCycleAdItem$AdCommonEventListener lifeCycleAdItem$AdCommonEventListener = dVar2.f152995r;
                        if (lifeCycleAdItem$AdCommonEventListener != null) {
                            lifeCycleAdItem$AdCommonEventListener.dead();
                        }
                        dVar2.a();
                        xr3.c cVar4 = xr3.c.f427282a;
                        SnsMethodCalculate.markStartTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
                        System.currentTimeMillis();
                        SnsMethodCalculate.markEndTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
                        SnsMethodCalculate.markEndTimeMs("deadCommonEventListener", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        SnsMethodCalculate.markEndTimeMs("access$deadCommonEventListener", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        yr3.d dVar3 = (yr3.d) dVar2;
                        SnsMethodCalculate.markStartTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                        SnsMethodCalculate.markStartTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        m2.j("LifeCycleAdItem", "onActivityDestroy, state=" + dVar3.f152996s, null);
                        if (dVar3.f152996s == 0) {
                            dVar3.g(dVar3.f152997t);
                        }
                        SnsMethodCalculate.markEndTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        m2.j(dVar3.C, "onActivityDestroy", null);
                        if (dVar3.K != null && v.f153980e.a(dVar3.E) && (vVar = dVar3.K) != null) {
                            vVar.f();
                        }
                        SnsMethodCalculate.markEndTimeMs("onActivityDestroy", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onPause(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        this.f152977d.getClass();
                        SnsMethodCalculate.markStartTimeMs("onActivityPause", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        SnsMethodCalculate.markEndTimeMs("onActivityPause", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onResume(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        this.f152977d.getClass();
                        SnsMethodCalculate.markStartTimeMs("onActivityResume", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        SnsMethodCalculate.markEndTimeMs("onActivityResume", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
                        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$initLifeCycleListener$1$1");
                    }
                });
            }
        }
        SnsMethodCalculate.markEndTimeMs("initLifeCycleListener", str2);
        SnsMethodCalculate.markStartTimeMs("aliveCommonEventListener", str2);
        Context mContext2 = getMContext();
        final y yVar2 = mContext2 instanceof y ? (y) mContext2 : null;
        if (yVar2 != null) {
            m2.j("LifeCycleAdItem", "aliveCommonEventListener", null);
            SnsMethodCalculate.markStartTimeMs("isListenAdCommonEvent", str2);
            SnsMethodCalculate.markEndTimeMs("isListenAdCommonEvent", str2);
            if (!f()) {
                System.currentTimeMillis();
                if (this.f152995r == null) {
                    this.f152995r = new IListener<SnsAdCommonEvent>(this, yVar2) { // from class: com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$AdCommonEventListener

                        /* renamed from: d, reason: collision with root package name */
                        public final WeakReference f152976d;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(yVar2);
                            o.g(this, "baseItem");
                            o.g(yVar2, "lifecycleOwner");
                            this.f152976d = new WeakReference(this);
                            this.__eventId = -1093521692;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
                        @Override // com.tencent.mm.sdk.event.IListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public boolean callback(com.tencent.mm.sdk.event.IEvent r18) {
                            /*
                                Method dump skipped, instructions count: 294
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem$AdCommonEventListener.callback(com.tencent.mm.sdk.event.IEvent):boolean");
                        }
                    };
                }
                LifeCycleAdItem$AdCommonEventListener lifeCycleAdItem$AdCommonEventListener = this.f152995r;
                if (lifeCycleAdItem$AdCommonEventListener != null) {
                    lifeCycleAdItem$AdCommonEventListener.alive();
                }
                xr3.c cVar4 = xr3.c.f427282a;
                SnsMethodCalculate.markStartTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
                System.currentTimeMillis();
                SnsMethodCalculate.markEndTimeMs("costTime", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace$Companion");
            }
        }
        SnsMethodCalculate.markEndTimeMs("aliveCommonEventListener", str2);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, str2);
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("isActivityDestroyed", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean z16 = false;
        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isActivityDestroyed", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        return z16;
    }

    public abstract void g(long j16);

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        super.onAttachedToWindow();
        m2.j("LifeCycleAdItem", "onAttachedToWindow", null);
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        super.onConfigurationChanged(configuration);
        SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        boolean z16 = cz3.a.f207036d;
        SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC$Companion");
        m2.j("LifeCycleAdItem", "onConfigurationChanged, enableLarge=" + z16, null);
        getBaseLayoutProvider().a(z16 ? 1 : 0);
        b(true);
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        super.onDetachedFromWindow();
        m2.j("LifeCycleAdItem", "onDetachedFromWindow", null);
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
    }
}
