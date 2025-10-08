package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsFeedRelocateEvent;
import com.tencent.mm.autogen.events.SnsInputEvent;
import com.tencent.mm.autogen.events.SnsInputScrollEvent;
import com.tencent.mm.autogen.events.SnsReplyEvent;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h7;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.nv;
import dl.pw;
import dl.xv;
import dl.yv;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class SnsWsFoldInputUIC extends com.tencent.mm.plugin.sns.ui.wsfold.a implements rz3.d0 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f158933d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f158934e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f158935f;

    /* renamed from: g, reason: collision with root package name */
    public final List f158936g;

    /* renamed from: h, reason: collision with root package name */
    public String f158937h;

    /* renamed from: i, reason: collision with root package name */
    public int f158938i;

    /* renamed from: m, reason: collision with root package name */
    public final SnsWsFoldInputUIC$inputListener$1 f158939m;

    /* renamed from: n, reason: collision with root package name */
    public final SnsWsFoldInputUIC$replyListener$1 f158940n;

    /* renamed from: o, reason: collision with root package name */
    public final SnsWsFoldInputUIC$inputScrollListener$1 f158941o;

    /* renamed from: p, reason: collision with root package name */
    public final SnsWsFoldInputUIC$feedRelocateListener$1 f158942p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f158943q;

    /* renamed from: r, reason: collision with root package name */
    public final String f158944r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f158945s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1] */
    public SnsWsFoldInputUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f158933d = oh5.h.a(new c2(activity, this));
        this.f158934e = oh5.h.a(new b2(this));
        this.f158935f = oh5.h.a(k2.f159045d);
        this.f158936g = new LinkedList();
        this.f158937h = "";
        this.f158938i = -1;
        this.f158939m = new IListener<SnsInputEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1
            {
                this.__eventId = 1757953112;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1");
                SnsInputEvent event = (SnsInputEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                SnsMethodCalculate.markStartTimeMs("access$isActive$p", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                SnsWsFoldInputUIC snsWsFoldInputUIC = this;
                boolean z16 = snsWsFoldInputUIC.f158945s;
                SnsMethodCalculate.markEndTimeMs("access$isActive$p", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                boolean z17 = false;
                if (z16) {
                    xv xvVar = event.f52157g;
                    nz3.p info = xvVar.f214602a;
                    kotlin.jvm.internal.o.f(info, "info");
                    int i16 = xvVar.f214603b;
                    SnsMethodCalculate.markStartTimeMs("access$showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    SnsMethodCalculate.markStartTimeMs("showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    String strF1 = info.f1();
                    snsWsFoldInputUIC.f158937h = strF1;
                    m2.j("MicroMsg.WS.InputUIC", "onCommentClick commentkey:" + info.f1() + " position:" + i16, null);
                    snsWsFoldInputUIC.F3(info);
                    snsWsFoldInputUIC.J3().setTag(info.g1());
                    snsWsFoldInputUIC.J3().setCommentInfo(new mv5());
                    snsWsFoldInputUIC.J3().setVisibility(0);
                    snsWsFoldInputUIC.J3().D(snsWsFoldInputUIC.I3(strF1, 0));
                    snsWsFoldInputUIC.J3().setSnsInfo(info.g1());
                    String string = snsWsFoldInputUIC.getContext().getString(R.string.jgp);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    snsWsFoldInputUIC.J3().setCommentHint(string);
                    snsWsFoldInputUIC.J3().J(com.tencent.mm.plugin.sns.ui.l1.B, strF1);
                    snsWsFoldInputUIC.J3().post(new i2(snsWsFoldInputUIC));
                    snsWsFoldInputUIC.J3().K(false);
                    SnsMethodCalculate.markStartTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    h3 h3VarO0 = snsWsFoldInputUIC.L3().o0(i16);
                    if (h3VarO0 == null) {
                        SnsMethodCalculate.markEndTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    } else {
                        snsWsFoldInputUIC.J3().setOutsideScrollView(h3VarO0.itemView);
                        View itemView = h3VarO0.itemView;
                        kotlin.jvm.internal.o.f(itemView, "itemView");
                        snsWsFoldInputUIC.O3(itemView, snsWsFoldInputUIC.J3());
                        SnsMethodCalculate.markEndTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    }
                    snsWsFoldInputUIC.J3().setOnCommentSendImp(new j2(snsWsFoldInputUIC));
                    SnsMethodCalculate.markEndTimeMs("showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    SnsMethodCalculate.markEndTimeMs("access$showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1");
                    z17 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputListener$1");
                return z17;
            }
        };
        this.f158940n = new IListener<SnsReplyEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1
            {
                this.__eventId = -177900232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1");
                SnsReplyEvent event = (SnsReplyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                pw pwVar = event.f52175g;
                View view = pwVar.f213880c;
                if (view == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1");
                } else {
                    ViewParent parent = view.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup.indexOfChild(view);
                    int childCount = viewGroup.getChildCount() - 1;
                    SnsWsFoldInputUIC snsWsFoldInputUIC = this;
                    if (iIndexOfChild == childCount) {
                        while (!(viewGroup instanceof jz3.w1)) {
                            ViewParent parent2 = viewGroup.getParent();
                            kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                            viewGroup = (ViewGroup) parent2;
                        }
                        nz3.p info = pwVar.f213878a;
                        kotlin.jvm.internal.o.f(info, "info");
                        mv5 comment = pwVar.f213879b;
                        kotlin.jvm.internal.o.f(comment, "comment");
                        SnsWsFoldInputUIC.E3(snsWsFoldInputUIC, viewGroup, info, comment);
                    } else {
                        nz3.p info2 = pwVar.f213878a;
                        kotlin.jvm.internal.o.f(info2, "info");
                        mv5 comment2 = pwVar.f213879b;
                        kotlin.jvm.internal.o.f(comment2, "comment");
                        SnsWsFoldInputUIC.E3(snsWsFoldInputUIC, view, info2, comment2);
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$replyListener$1");
                return true;
            }
        };
        this.f158941o = new IListener<SnsInputScrollEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1
            {
                this.__eventId = -548022517;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1");
                SnsInputScrollEvent event = (SnsInputScrollEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                yv yvVar = event.f52158g;
                SnsCommentFooter snsCommentFooter = yvVar.f214684b;
                View view = yvVar.f214683a;
                if (snsCommentFooter != null && view != null) {
                    SnsMethodCalculate.markStartTimeMs("access$waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                    this.O3(view, snsCommentFooter);
                    SnsMethodCalculate.markEndTimeMs("access$waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$inputScrollListener$1");
                return true;
            }
        };
        this.f158942p = new IListener<SnsFeedRelocateEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1
            {
                this.__eventId = -56406801;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1");
                SnsFeedRelocateEvent event = (SnsFeedRelocateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                nv nvVar = event.f52147g;
                View view = nvVar.f213713a;
                int i16 = nvVar.f213714b;
                int i17 = nvVar.f213715c;
                int i18 = nvVar.f213716d;
                Runnable runnable = nvVar.f213717e;
                SnsMethodCalculate.markStartTimeMs("access$checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                SnsWsFoldInputUIC snsWsFoldInputUIC = this;
                snsWsFoldInputUIC.getClass();
                SnsMethodCalculate.markStartTimeMs("checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                int iA = nk.a(snsWsFoldInputUIC.getContext()) + nk.h(snsWsFoldInputUIC.getContext());
                int i19 = nk.b(snsWsFoldInputUIC.getContext()).y;
                int iG = nk.g(snsWsFoldInputUIC.getContext());
                int i26 = i19 - iG;
                m2.j("MicroMsg.WS.InputUIC", "checkFeedRelocate: content changeAreaTop:" + i16 + ", changeAreaBottom:" + i17 + ", extraOffsetY:" + i18 + ", bottomRawY:" + i19 + ", bottomHeight:" + iG + ", actionBarBottom:" + iA, null);
                if (i16 > iA) {
                    m2.j("MicroMsg.WS.InputUIC", "checkFeedRelocate: top visible, do nothing", null);
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    if (iA + 1 <= i17 && i17 < i26) {
                        int i27 = i17 - i16;
                        if (runnable != null) {
                            runnable.run();
                            snsWsFoldInputUIC.L3().scrollBy(0, -i27);
                            if (view != null) {
                                view.post(new z1(snsWsFoldInputUIC, view, i17));
                            }
                        }
                        m2.j("MicroMsg.WS.InputUIC", "checkFeedRelocate: only top invisible, move " + (-i27), null);
                    } else {
                        int i28 = -((iA - i16) + i18);
                        snsWsFoldInputUIC.L3().scrollBy(0, i28);
                        if (runnable != null) {
                            snsWsFoldInputUIC.L3().postDelayed(runnable, 0L);
                        }
                        m2.j("MicroMsg.WS.InputUIC", "checkFeedRelocate: top bottom invisible, move " + i28, null);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                SnsMethodCalculate.markEndTimeMs("access$checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$feedRelocateListener$1");
                return true;
            }
        };
        this.f158943q = oh5.h.a(new e2(this));
        this.f158944r = "";
    }

    public static final /* synthetic */ SnsCommentFooter C3(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsCommentFooter snsCommentFooterJ3 = snsWsFoldInputUIC.J3();
        SnsMethodCalculate.markEndTimeMs("access$getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return snsCommentFooterJ3;
    }

    public static final void D3(SnsWsFoldInputUIC snsWsFoldInputUIC, ny3.a aVar) {
        mv5 mv5VarR;
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("access$onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        snsWsFoldInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        Object tag = snsWsFoldInputUIC.J3().getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.storage.SnsInfo");
        SnsInfo snsInfo = (SnsInfo) tag;
        if (aVar.f()) {
            String strD = aVar.d();
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.n(pw3.x0.t0(snsInfo.field_snsId));
            lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
            String strT0 = pw3.x0.t0(snsInfo.field_snsId);
            kotlin.jvm.internal.o.f(strT0, "longToString(...)");
            ((gr1.f) xVar).ga(12076, "CommentOrLikeFeedCount", strT0);
            lq1.x xVar2 = (lq1.x) bv4.n0.c(lq1.x.class);
            String strT02 = pw3.x0.t0(snsInfo.field_snsId);
            kotlin.jvm.internal.o.f(strT02, "longToString(...)");
            ((gr1.f) xVar2).ga(12076, "comment_feed_count", strT02);
            int commentFlag = snsWsFoldInputUIC.J3().getCommentFlag();
            m2.j("MicroMsg.WS.InputUIC", "onCommentSend click %s", Integer.valueOf(commentFlag));
            if (q2.g(commentFlag, 8)) {
                kotlin.jvm.internal.o.d(strD);
                String strSubstring = strD.substring(snsWsFoldInputUIC.J3().getCommentAtPrefix().length());
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                aVar.i(strSubstring);
                m2.j("MicroMsg.WS.InputUIC", "send atFriend ad timeline comment", null);
                mv5VarR = d6.r(snsInfo, 16, aVar, snsWsFoldInputUIC.J3().getCommentInfo(), true, commentFlag, 0);
            } else {
                m2.j("MicroMsg.WS.InputUIC", "send timeline comment", null);
                mv5VarR = d6.r(snsInfo, snsInfo.isAd() ? 8 : 2, aVar, snsWsFoldInputUIC.J3().getCommentInfo(), true, commentFlag, 0);
            }
            snsWsFoldInputUIC.N3();
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).X3(snsInfo.field_snsId, mv5VarR);
            if (!x8.K0(snsWsFoldInputUIC.f158937h)) {
                Iterator it = com.tencent.mm.plugin.sns.ui.l1.B.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.tencent.mm.plugin.sns.ui.t1 t1Var = (com.tencent.mm.plugin.sns.ui.t1) it.next();
                    if (kotlin.jvm.internal.o.b(snsWsFoldInputUIC.f158937h, t1Var.f160631a)) {
                        ((LinkedList) com.tencent.mm.plugin.sns.ui.l1.B).remove(t1Var);
                        break;
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        } else {
            m2.e("MicroMsg.WS.InputUIC", "onCommentSend content data is Valid", null);
            SnsMethodCalculate.markEndTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
            gr1.e.f255482a.e(12076, "CommentOrLikeFeedCount", snsWsFoldInputUIC.f158944r);
        }
        SnsMethodCalculate.markEndTimeMs("access$onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    public static final void E3(SnsWsFoldInputUIC snsWsFoldInputUIC, View view, nz3.p pVar, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("access$replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        snsWsFoldInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        m2.j("MicroMsg.WS.InputUIC", "replayComment", null);
        SnsMethodCalculate.markStartTimeMs("getStg", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        Object value = ((oh5.n) snsWsFoldInputUIC.f158935f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getStg", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        String str = snsWsFoldInputUIC.getContext().getString(R.string.f48997je0) + pw3.x0.z(mv5Var, (h7) value);
        String str2 = pVar.f1() + str;
        snsWsFoldInputUIC.f158937h = str2;
        snsWsFoldInputUIC.J3().setTag(pVar.g1());
        snsWsFoldInputUIC.J3().setVisibility(0);
        snsWsFoldInputUIC.J3().D(snsWsFoldInputUIC.I3(str2, 0));
        snsWsFoldInputUIC.J3().setCommentHint(str + snsWsFoldInputUIC.getContext().getString(R.string.j8z));
        snsWsFoldInputUIC.J3().setSnsInfo(pVar.g1());
        snsWsFoldInputUIC.F3(pVar);
        snsWsFoldInputUIC.J3().setCommentInfo(mv5Var);
        snsWsFoldInputUIC.J3().J(com.tencent.mm.plugin.sns.ui.l1.B, str2);
        snsWsFoldInputUIC.J3().post(new f2(snsWsFoldInputUIC));
        snsWsFoldInputUIC.J3().K(false);
        snsWsFoldInputUIC.J3().setOutsideScrollView(view);
        snsWsFoldInputUIC.O3(view, snsWsFoldInputUIC.J3());
        snsWsFoldInputUIC.J3().setOnCommentSendImp(new g2(snsWsFoldInputUIC));
        SnsMethodCalculate.markEndTimeMs("replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("access$replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    public final void F3(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        if ((pVar.m1().ContentObj.f408751i & 128) != 0) {
            J3().setFeedEmojiCommentEnable(false);
        } else {
            J3().setFeedEmojiCommentEnable(true);
        }
        SnsMethodCalculate.markEndTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    public final void G3(View view, int i16, boolean z16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
            return;
        }
        if (i17 == 0) {
            m2.j("MicroMsg.WS.InputUIC", "checkFixScrollUtilMatchViewBottom: left count=0, skip", null);
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
            return;
        }
        int iM3 = M3(view);
        int i18 = this.f158938i;
        if (i18 == -1) {
            this.f158938i = iM3;
        } else if (i18 == iM3) {
            m2.j("MicroMsg.WS.InputUIC", "checkFixScrollUtilMatchViewBottom: skip", null);
            this.f158938i = -1;
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
            return;
        }
        int i19 = i16 - iM3;
        m2.j("MicroMsg.WS.InputUIC", "checkFixScrollUtilMatchViewBottom: targetY:" + i16 + ", viewBottomRawY:" + iM3 + ", needScrollY:" + i19, null);
        L3().scrollBy(0, -i19);
        if (i19 != 0 || z16) {
            L3().postDelayed(new a2(this, view, i16, i17), 50L);
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        } else {
            this.f158938i = -1;
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        }
    }

    public final int I3(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        Iterator it = this.f158936g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.plugin.sns.ui.t1 t1Var = (com.tencent.mm.plugin.sns.ui.t1) it.next();
            if (x8.D0(t1Var.f160631a, str)) {
                i16 = t1Var.f160633c;
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return i16;
    }

    public final SnsCommentFooter J3() {
        SnsMethodCalculate.markStartTimeMs("getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        Object value = ((oh5.n) this.f158934e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsCommentFooter snsCommentFooter = (SnsCommentFooter) value;
        SnsMethodCalculate.markEndTimeMs("getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return snsCommentFooter;
    }

    public final uy3.b K3() {
        SnsMethodCalculate.markStartTimeMs("getCommentKeyBoardStateDelegate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        uy3.b bVar = (uy3.b) ((oh5.n) this.f158933d).getValue();
        SnsMethodCalculate.markEndTimeMs("getCommentKeyBoardStateDelegate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return bVar;
    }

    public final WxRecyclerView L3() {
        SnsMethodCalculate.markStartTimeMs("getRecycleView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        Object value = ((oh5.n) this.f158943q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) value;
        SnsMethodCalculate.markEndTimeMs("getRecycleView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return wxRecyclerView;
    }

    public final int M3(View view) {
        SnsMethodCalculate.markStartTimeMs("getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        m2.j("MicroMsg.WS.InputUIC", "getViewBottomRawY: rawTopY=" + iArr[1] + ", viewHeight:" + view.getHeight(), null);
        int height = iArr[1] + view.getHeight();
        SnsMethodCalculate.markEndTimeMs("getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return height;
    }

    public final void N3() {
        SnsMethodCalculate.markStartTimeMs("hideFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        ah0.v.V(new d2(this));
        SnsMethodCalculate.markEndTimeMs("hideFooter", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    public final void O3(View view, SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markStartTimeMs("scrollRecyclerViewToInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = 10;
        new q3().postDelayed(new h2(this, f0Var2, f0Var, snsCommentFooter, view), 90L);
        SnsMethodCalculate.markEndTimeMs("scrollRecyclerViewToInputView", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    @Override // rz3.d0
    public boolean Z0(MotionEvent ev5) {
        SnsMethodCalculate.markStartTimeMs("handleDownEvent", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        kotlin.jvm.internal.o.g(ev5, "ev");
        SnsMethodCalculate.markStartTimeMs("handleInteractionPopWindow", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markStartTimeMs("isShowing", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        PopupWindow popupWindow = qz3.w.f341255d;
        boolean z16 = popupWindow != null && popupWindow.isShowing();
        SnsMethodCalculate.markEndTimeMs("isShowing", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        if (z16) {
            a aVar = j.Companion;
            SnsMethodCalculate.markStartTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            PopupWindow popupWindow2 = qz3.w.f341255d;
            SnsMethodCalculate.markEndTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            if (!aVar.a(popupWindow2 != null ? popupWindow2.getContentView() : null, ev5)) {
                SnsMethodCalculate.markStartTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
                ah0.v.V(new qz3.n(true));
                SnsMethodCalculate.markEndTimeMs("dismissCommentWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleInteractionPopWindow", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markStartTimeMs("commentFooterIsVisible", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        boolean z17 = J3().getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("commentFooterIsVisible", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        if (z17 && !j.Companion.a(J3(), ev5)) {
            N3();
        }
        SnsMethodCalculate.markEndTimeMs("handleDownEvent", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        super.onActivityResult(i16, i17, intent);
        if (i16 != 26) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        } else {
            J3().G(i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        N3();
        boolean zOnBackPressed = super.onBackPressed();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        return zOnBackPressed;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        alive();
        alive();
        alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        dead();
        dead();
        dead();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        super.onPause();
        this.f158945s = false;
        K3().a();
        dead();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        this.f158945s = true;
        K3().c();
        J3().x();
        alive();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        super.onWindowFocusChanged(z16);
        if (z16) {
            K3().c();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
    }
}
