package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.SnsReDownloadEvent;
import com.tencent.mm.autogen.events.SnsRemoveFinderEvent;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ax;
import dl.cx;
import java.util.Iterator;
import jz3.i3;
import jz3.q3;
import jz3.s3;
import jz3.t3;
import jz3.u3;

/* loaded from: classes4.dex */
public final class ImproveObserverUIC extends j {

    /* renamed from: d */
    public final oh5.g f158919d;

    /* renamed from: e */
    public final IListener f158920e;

    /* renamed from: f */
    public final IListener f158921f;

    /* renamed from: g */
    public final IListener f158922g;

    /* renamed from: h */
    public final kt4.a f158923h;

    /* renamed from: i */
    public final IListener f158924i;

    /* renamed from: m */
    public final IListener f158925m;

    /* renamed from: n */
    public final ImproveObserverUIC$removeFinderGuideLayoutListener$1 f158926n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1] */
    public ImproveObserverUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f158919d = oh5.h.a(new k1(activity));
        final androidx.lifecycle.y lifecycleOwner = getLifecycleOwner();
        this.f158920e = new IListener<SnsTranslateStartEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateStartListener$1
            {
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                pz3.a data;
                nz3.p pVarK;
                nz3.p pVarK2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateStartListener$1");
                SnsTranslateStartEvent event = (SnsTranslateStartEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateStartListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158931d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof t3) {
                        jz3.i2 i2Var = (jz3.i2) ((t3) s0Var);
                        i2Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("tansStartCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        cx cxVar = event.f52188g;
                        int i16 = cxVar.f212521a;
                        if (i16 == 1) {
                            String str = cxVar.f212522b;
                            kotlin.jvm.internal.o.d(str);
                            SnsMethodCalculate.markStartTimeMs("postDescTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            pz3.a data2 = i2Var.getData();
                            if (data2 == null || (pVarK2 = data2.k()) == null || !kotlin.jvm.internal.o.b(pVarK2.i1(), str)) {
                                SnsMethodCalculate.markEndTimeMs("postDescTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            } else {
                                m2.j("MicroMsg.Improve.Notify", "postDescTranslateStart, id:" + str + '-' + pVarK2.f1(), null);
                                s6.a(str, 2);
                                i2Var.getContentText().k();
                                SnsMethodCalculate.markEndTimeMs("postDescTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            }
                        } else if (i16 == 2) {
                            String str2 = cxVar.f212522b;
                            SnsMethodCalculate.markStartTimeMs("commentTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            if (str2 == null || (data = i2Var.getData()) == null || (pVarK = data.k()) == null || !wk5.n0.y(str2, pVarK.f1(), false)) {
                                SnsMethodCalculate.markEndTimeMs("commentTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            } else {
                                s6.a(str2, 2);
                                int iL = i2Var.L(str2);
                                m2.j("MicroMsg.Improve.Notify", "commentTranslateStart, id:" + str2 + " position:" + iL, null);
                                ImproveInteractionLayout commentView = i2Var.getCommentView();
                                if (commentView != null) {
                                    commentView.l(iL);
                                }
                                SnsMethodCalculate.markEndTimeMs("commentTranslateStart", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("tansStartCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateStartListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateStartListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner2 = getLifecycleOwner();
        this.f158921f = new IListener<SnsTranslateFinishEvent>(lifecycleOwner2) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateFinishListener$1
            {
                this.__eventId = 2139223297;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v5, types: [kz3.g] */
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                pz3.a data;
                nz3.p pVarK;
                nz3.p pVarK2;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateFinishListener$1");
                SnsTranslateFinishEvent event = (SnsTranslateFinishEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateFinishListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158930d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof s3) {
                        jz3.i2 i2Var = (jz3.i2) ((s3) s0Var);
                        i2Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("tansFinishCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        ax axVar = event.f52186g;
                        String str = axVar.f212349b;
                        int i16 = axVar.f212348a;
                        kz3.z zVar = null;
                        if (i16 == 1) {
                            kotlin.jvm.internal.o.d(str);
                            SnsMethodCalculate.markStartTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            pz3.a data2 = i2Var.getData();
                            if (data2 == null || (pVarK2 = data2.k()) == null || !kotlin.jvm.internal.o.b(pVarK2.i1(), str)) {
                                SnsMethodCalculate.markEndTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            } else {
                                m2.j("MicroMsg.Improve.Notify", "postDescTranslateFinish, id:" + str + '-' + pVarK2.f1(), null);
                                s6.a(str, 2);
                                r6 r6VarF = s6.f(str);
                                i2Var.getContentText().e(r6VarF, 1, r6VarF != null ? r6VarF.f154887b : null, r6VarF != null ? r6VarF.f154888c : null, r6VarF != null ? r6VarF.f154892g : false);
                                Iterator it5 = kz3.f1.J(i2Var).iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    ?? r102 = (kz3.g) it5.next();
                                    if (r102 instanceof kz3.z) {
                                        zVar = r102;
                                        break;
                                    }
                                }
                                kz3.z zVar2 = zVar;
                                if (zVar2 != null) {
                                    zVar2.k(i2Var.getContentText().getTranslateLayout(), false, true, false);
                                }
                                SnsMethodCalculate.markEndTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            }
                        } else if (i16 == 2) {
                            SnsMethodCalculate.markStartTimeMs("commentTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            if (str == null || (data = i2Var.getData()) == null || (pVarK = data.k()) == null || !wk5.n0.y(str, pVarK.f1(), false)) {
                                SnsMethodCalculate.markEndTimeMs("commentTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            } else {
                                s6.a(str, 2);
                                int iL = i2Var.L(str);
                                m2.j("MicroMsg.Improve.Notify", "commentTranslateFinish, id:" + str + " position:" + iL, null);
                                r6 r6VarF2 = s6.f(str);
                                ImproveInteractionLayout commentView = i2Var.getCommentView();
                                if (commentView != null) {
                                    commentView.e(iL, r6VarF2, 2, r6VarF2 != null ? r6VarF2.f154887b : null, r6VarF2 != null ? r6VarF2.f154888c : null, r6VarF2 != null ? r6VarF2.f154892g : false);
                                }
                                SnsMethodCalculate.markEndTimeMs("commentTranslateFinish", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("tansFinishCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateFinishListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$translateFinishListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner3 = getLifecycleOwner();
        this.f158922g = new IListener<SnsUnTranslateEvent>(lifecycleOwner3) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$unTranslateListener$1
            {
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$unTranslateListener$1");
                SnsUnTranslateEvent event = (SnsUnTranslateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$unTranslateListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158932d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof u3) {
                        ((jz3.i2) ((u3) s0Var)).N(event);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$unTranslateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$unTranslateListener$1");
                return false;
            }
        };
        this.f158923h = new l1(this);
        final androidx.lifecycle.y lifecycleOwner4 = getLifecycleOwner();
        this.f158924i = new IListener<ChangeTranslateLanguageEvent>(lifecycleOwner4) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$changeTranslateListener$1
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$changeTranslateListener$1");
                ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$changeTranslateListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158927d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof jz3.d) {
                        ((jz3.i2) ((jz3.d) s0Var)).M(event);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$changeTranslateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$changeTranslateListener$1");
                return false;
            }
        };
        final androidx.lifecycle.y lifecycleOwner5 = getLifecycleOwner();
        this.f158925m = new IListener<SnsReDownloadEvent>(lifecycleOwner5) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$reDownloadListener$1
            {
                this.__eventId = 871954711;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                nz3.p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$reDownloadListener$1");
                SnsReDownloadEvent event = (SnsReDownloadEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$reDownloadListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158928d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof i3) {
                        jz3.i2 i2Var = (jz3.i2) ((i3) s0Var);
                        i2Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("reDownloadCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        String str = event.f52171g.f213544a;
                        pz3.a data = i2Var.getData();
                        String strF1 = (data == null || (pVarK = data.k()) == null) ? null : pVarK.f1();
                        if (TextUtils.isEmpty(str) || !str.equals(strF1)) {
                            SnsMethodCalculate.markEndTimeMs("reDownloadCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        } else {
                            i2Var.x("MicroMsg.Improve.Notify", "reDownload snsid:".concat(str));
                            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new jz3.h2(i2Var, null), 3, null);
                            SnsMethodCalculate.markEndTimeMs("reDownloadCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$reDownloadListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$reDownloadListener$1");
                return false;
            }
        };
        final Activity context = getContext();
        this.f158926n = new IListener<SnsRemoveFinderEvent>(context) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super((androidx.lifecycle.y) context);
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                this.__eventId = -1845215608;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                nz3.p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1");
                SnsRemoveFinderEvent event = (SnsRemoveFinderEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = ImproveObserverUIC.B3(this.f158929d).B3().iterator();
                while (it.hasNext()) {
                    jz3.s0 s0Var = (jz3.s0) it.next();
                    if (s0Var instanceof q3) {
                        jz3.i2 i2Var = (jz3.i2) ((q3) s0Var);
                        i2Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("removeFinderFooterCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        pz3.a data = i2Var.getData();
                        if (kotlin.jvm.internal.o.b((data == null || (pVarK = data.k()) == null) ? null : pVarK.c1(), event.f52172g.f213618a)) {
                            i2Var.getItemFooter().j();
                            SnsMethodCalculate.markEndTimeMs("removeFinderFooterCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("removeFinderFooterCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC$removeFinderGuideLayoutListener$1");
                return true;
            }
        };
    }

    public static final l B3(ImproveObserverUIC improveObserverUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        improveObserverUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        l lVar = (l) ((oh5.n) improveObserverUIC.f158919d).getValue();
        SnsMethodCalculate.markEndTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        SnsMethodCalculate.markEndTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        return lVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        m2.j("MicroMsg.Improve.ObserverUIC", "ImproveObserverUIC onCreate", null);
        this.f158920e.alive();
        this.f158921f.alive();
        this.f158922g.alive();
        this.f158925m.alive();
        this.f158924i.alive();
        alive();
        gl.b2.f248392w2.observe(getLifecycleOwner(), this.f158923h);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
        m2.j("MicroMsg.Improve.ObserverUIC", "ImproveObserverUIC onDestroy", null);
        this.f158920e.dead();
        this.f158921f.dead();
        this.f158922g.dead();
        this.f158925m.dead();
        this.f158924i.dead();
        dead();
        gl.b2.f248392w2.removeObserver(this.f158923h);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC");
    }
}
