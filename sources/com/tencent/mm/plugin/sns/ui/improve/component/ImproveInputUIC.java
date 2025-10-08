package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsFeedRelocateEvent;
import com.tencent.mm.autogen.events.SnsInputEvent;
import com.tencent.mm.autogen.events.SnsInputScrollEvent;
import com.tencent.mm.autogen.events.SnsReplyEvent;
import com.tencent.mm.autogen.events.SnsScrollEvent;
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
import dl.nv;
import dl.pw;
import dl.rw;
import dl.xv;
import dl.yv;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class ImproveInputUIC extends j implements rz3.d0 {

    /* renamed from: d */
    public final oh5.g f158888d;

    /* renamed from: e */
    public final oh5.g f158889e;

    /* renamed from: f */
    public final oh5.g f158890f;

    /* renamed from: g */
    public final List f158891g;

    /* renamed from: h */
    public String f158892h;

    /* renamed from: i */
    public int f158893i;

    /* renamed from: m */
    public final ImproveInputUIC$inputListener$1 f158894m;

    /* renamed from: n */
    public final ImproveInputUIC$replyListener$1 f158895n;

    /* renamed from: o */
    public final ImproveInputUIC$inputScrollListener$1 f158896o;

    /* renamed from: p */
    public final ImproveInputUIC$unreadScrollListener$1 f158897p;

    /* renamed from: q */
    public final ImproveInputUIC$feedRelocateListener$1 f158898q;

    /* renamed from: r */
    public final String f158899r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1] */
    public ImproveInputUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f158888d = oh5.h.a(new v(activity, this));
        this.f158889e = oh5.h.a(new u(this));
        this.f158890f = oh5.h.a(e0.f159003d);
        oh5.h.a(new x(this));
        this.f158891g = new LinkedList();
        this.f158892h = "";
        this.f158893i = -1;
        this.f158894m = new IListener<SnsInputEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1
            {
                this.__eventId = 1757953112;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1");
                SnsInputEvent event = (SnsInputEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ImproveInputUIC improveInputUIC = this;
                boolean z16 = false;
                if (improveInputUIC.isActive()) {
                    xv xvVar = event.f52157g;
                    nz3.p info = xvVar.f214602a;
                    kotlin.jvm.internal.o.f(info, "info");
                    int i16 = xvVar.f214603b;
                    SnsMethodCalculate.markStartTimeMs("access$showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    SnsMethodCalculate.markStartTimeMs("showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    String strF1 = info.f1();
                    improveInputUIC.f158892h = strF1;
                    m2.j("MicroMsg.Improve.InputUIC", "onCommentClick commentkey:" + info.f1() + " position:" + i16, null);
                    improveInputUIC.E3(info);
                    improveInputUIC.I3().setTag(info.g1());
                    improveInputUIC.I3().setCommentInfo(new mv5());
                    improveInputUIC.I3().setVisibility(0);
                    improveInputUIC.I3().D(improveInputUIC.G3(strF1, 0));
                    improveInputUIC.I3().setSnsInfo(info.g1());
                    String string = improveInputUIC.getContext().getString(R.string.jgp);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    improveInputUIC.I3().setCommentHint(string);
                    improveInputUIC.I3().J(com.tencent.mm.plugin.sns.ui.l1.B, strF1);
                    improveInputUIC.I3().post(new c0(improveInputUIC));
                    improveInputUIC.I3().K(false);
                    SnsMethodCalculate.markStartTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    h3 h3VarO0 = improveInputUIC.getRecycleView().o0(i16);
                    if (h3VarO0 == null) {
                        SnsMethodCalculate.markEndTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    } else {
                        improveInputUIC.I3().setOutsideScrollView(h3VarO0.itemView);
                        View itemView = h3VarO0.itemView;
                        kotlin.jvm.internal.o.f(itemView, "itemView");
                        improveInputUIC.N3(itemView, improveInputUIC.I3());
                        SnsMethodCalculate.markEndTimeMs("scrollRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    }
                    improveInputUIC.I3().setOnCommentSendImp(new d0(improveInputUIC));
                    SnsMethodCalculate.markEndTimeMs("showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    SnsMethodCalculate.markEndTimeMs("access$showInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1");
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputListener$1");
                return z16;
            }
        };
        this.f158895n = new IListener<SnsReplyEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1
            {
                this.__eventId = -177900232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1");
                SnsReplyEvent event = (SnsReplyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                pw pwVar = event.f52175g;
                View view = pwVar.f213880c;
                if (view == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1");
                } else {
                    ViewParent parent = view.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup.indexOfChild(view);
                    int childCount = viewGroup.getChildCount() - 1;
                    ImproveInputUIC improveInputUIC = this;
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
                        ImproveInputUIC.D3(improveInputUIC, viewGroup, info, comment);
                    } else {
                        nz3.p info2 = pwVar.f213878a;
                        kotlin.jvm.internal.o.f(info2, "info");
                        mv5 comment2 = pwVar.f213879b;
                        kotlin.jvm.internal.o.f(comment2, "comment");
                        ImproveInputUIC.D3(improveInputUIC, view, info2, comment2);
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replyListener$1");
                return true;
            }
        };
        this.f158896o = new IListener<SnsInputScrollEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1
            {
                this.__eventId = -548022517;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1");
                SnsInputScrollEvent event = (SnsInputScrollEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                yv yvVar = event.f52158g;
                SnsCommentFooter snsCommentFooter = yvVar.f214684b;
                View view = yvVar.f214683a;
                if (snsCommentFooter != null && view != null) {
                    SnsMethodCalculate.markStartTimeMs("access$waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                    this.N3(view, snsCommentFooter);
                    SnsMethodCalculate.markEndTimeMs("access$waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$inputScrollListener$1");
                return true;
            }
        };
        this.f158897p = new IListener<SnsScrollEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1
            {
                this.__eventId = 1408793957;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1");
                SnsScrollEvent event = (SnsScrollEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("unreadScrollListener pos:");
                rw rwVar = event.f52177g;
                sb6.append(rwVar.f214023a);
                m2.j("MicroMsg.Improve.InputUIC", sb6.toString(), null);
                fz3.d dVar = fz3.d.f234378a;
                ImproveInputUIC improveInputUIC = this;
                f0 f0Var = new f0(dVar.j(improveInputUIC.getContext()), improveInputUIC.getContext());
                f0Var.f7684a = rwVar.f214023a;
                improveInputUIC.getLayoutManager().startSmoothScroll(f0Var);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1");
                return true;
            }
        };
        this.f158898q = new IListener<SnsFeedRelocateEvent>(activity) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1
            {
                this.__eventId = -56406801;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1");
                SnsFeedRelocateEvent event = (SnsFeedRelocateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                nv nvVar = event.f52147g;
                View view = nvVar.f213713a;
                int i16 = nvVar.f213714b;
                int i17 = nvVar.f213715c;
                int i18 = nvVar.f213716d;
                Runnable runnable = nvVar.f213717e;
                SnsMethodCalculate.markStartTimeMs("access$checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                ImproveInputUIC improveInputUIC = this;
                improveInputUIC.getClass();
                SnsMethodCalculate.markStartTimeMs("checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                int iA = nk.a(improveInputUIC.getContext()) + nk.h(improveInputUIC.getContext());
                int i19 = nk.b(improveInputUIC.getContext()).y;
                int iG = nk.g(improveInputUIC.getContext());
                int i26 = i19 - iG;
                m2.j("MicroMsg.Improve.InputUIC", "checkFeedRelocate: content changeAreaTop:" + i16 + ", changeAreaBottom:" + i17 + ", extraOffsetY:" + i18 + ", bottomRawY:" + i19 + ", bottomHeight:" + iG + ", actionBarBottom:" + iA, null);
                if (i16 > iA) {
                    m2.j("MicroMsg.Improve.InputUIC", "checkFeedRelocate: top visible, do nothing", null);
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    if (iA + 1 <= i17 && i17 < i26) {
                        int i27 = i17 - i16;
                        if (runnable != null) {
                            runnable.run();
                            improveInputUIC.getRecycleView().scrollBy(0, -i27);
                            if (view != null) {
                                view.post(new s(improveInputUIC, view, i17));
                            }
                        }
                        m2.j("MicroMsg.Improve.InputUIC", "checkFeedRelocate: only top invisible, move " + (-i27), null);
                    } else {
                        int i28 = -((iA - i16) + i18);
                        improveInputUIC.getRecycleView().scrollBy(0, i28);
                        if (runnable != null) {
                            improveInputUIC.getRecycleView().postDelayed(runnable, 0L);
                        }
                        m2.j("MicroMsg.Improve.InputUIC", "checkFeedRelocate: top bottom invisible, move " + i28, null);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                SnsMethodCalculate.markEndTimeMs("access$checkFeedRelocate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$feedRelocateListener$1");
                return true;
            }
        };
        this.f158899r = "";
    }

    public static final /* synthetic */ SnsCommentFooter B3(ImproveInputUIC improveInputUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsCommentFooter snsCommentFooterI3 = improveInputUIC.I3();
        SnsMethodCalculate.markEndTimeMs("access$getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return snsCommentFooterI3;
    }

    public static final void C3(ImproveInputUIC improveInputUIC, ny3.a aVar) throws NoSuchAlgorithmException {
        mv5 mv5VarR;
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("access$onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        improveInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        Object tag = improveInputUIC.I3().getTag();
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
            int commentFlag = improveInputUIC.I3().getCommentFlag();
            m2.j("MicroMsg.Improve.InputUIC", "onCommentSend click %s", Integer.valueOf(commentFlag));
            if (q2.g(commentFlag, 8)) {
                kotlin.jvm.internal.o.d(strD);
                String strSubstring = strD.substring(improveInputUIC.I3().getCommentAtPrefix().length());
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                aVar.i(strSubstring);
                m2.j("MicroMsg.Improve.InputUIC", "send atFriend ad timeline comment", null);
                mv5VarR = d6.r(snsInfo, 16, aVar, improveInputUIC.I3().getCommentInfo(), true, commentFlag, 0);
            } else {
                m2.j("MicroMsg.Improve.InputUIC", "send timeline comment", null);
                mv5VarR = d6.r(snsInfo, snsInfo.isAd() ? 8 : 2, aVar, improveInputUIC.I3().getCommentInfo(), true, commentFlag, 0);
            }
            improveInputUIC.L3();
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).X3(snsInfo.field_snsId, mv5VarR);
            if (!x8.K0(improveInputUIC.f158892h)) {
                Iterator it = com.tencent.mm.plugin.sns.ui.l1.B.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.tencent.mm.plugin.sns.ui.t1 t1Var = (com.tencent.mm.plugin.sns.ui.t1) it.next();
                    if (kotlin.jvm.internal.o.b(improveInputUIC.f158892h, t1Var.f160631a)) {
                        ((LinkedList) com.tencent.mm.plugin.sns.ui.l1.B).remove(t1Var);
                        break;
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        } else {
            m2.e("MicroMsg.Improve.InputUIC", "onCommentSend contentData is Invalid", null);
            SnsMethodCalculate.markEndTimeMs("onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            gr1.e.f255482a.e(12076, "CommentOrLikeFeedCount", improveInputUIC.f158899r);
        }
        SnsMethodCalculate.markEndTimeMs("access$onCommentSendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    public static final void D3(ImproveInputUIC improveInputUIC, View view, nz3.p pVar, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("access$replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        improveInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        m2.j("MicroMsg.Improve.InputUIC", "replayComment", null);
        SnsMethodCalculate.markStartTimeMs("getStg", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        Object value = ((oh5.n) improveInputUIC.f158890f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getStg", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        String str = improveInputUIC.getContext().getString(R.string.je0) + pw3.x0.z(mv5Var, (h7) value);
        String str2 = pVar.f1() + str;
        improveInputUIC.f158892h = str2;
        improveInputUIC.I3().setTag(pVar.g1());
        improveInputUIC.I3().setVisibility(0);
        improveInputUIC.I3().D(improveInputUIC.G3(str2, 0));
        improveInputUIC.I3().setCommentHint(str + improveInputUIC.getContext().getString(R.string.j8z));
        improveInputUIC.I3().setSnsInfo(pVar.g1());
        improveInputUIC.E3(pVar);
        improveInputUIC.I3().setCommentInfo(mv5Var);
        improveInputUIC.I3().J(com.tencent.mm.plugin.sns.ui.l1.B, str2);
        improveInputUIC.I3().post(new y(improveInputUIC));
        improveInputUIC.I3().K(false);
        improveInputUIC.I3().setOutsideScrollView(view);
        improveInputUIC.N3(view, improveInputUIC.I3());
        improveInputUIC.I3().setOnCommentSendImp(new z(improveInputUIC));
        SnsMethodCalculate.markEndTimeMs("replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        SnsMethodCalculate.markEndTimeMs("access$replayComment", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    public static void M3(ImproveInputUIC improveInputUIC, View view, SnsCommentFooter snsCommentFooter, int i16, int i17, int i18, Object obj) {
        SnsMethodCalculate.markStartTimeMs("scrollToViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        improveInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if (i17 >= 10) {
            SnsMethodCalculate.markEndTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        } else {
            int[] iArr = new int[2];
            snsCommentFooter.getLocationInWindow(iArr);
            int i19 = i16 - iArr[1];
            if (i19 == 0) {
                SnsMethodCalculate.markEndTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            } else {
                improveInputUIC.getRecycleView().scrollBy(0, i19);
                SnsMethodCalculate.markEndTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            }
        }
        SnsMethodCalculate.markEndTimeMs("scrollToViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    public final void E3(nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if ((pVar.m1().ContentObj.f408751i & 128) != 0) {
            I3().setFeedEmojiCommentEnable(false);
        } else {
            I3().setFeedEmojiCommentEnable(true);
        }
        SnsMethodCalculate.markEndTimeMs("checkFeedCommentEmojiEnable", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    public final void F3(View view, int i16, boolean z16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            return;
        }
        if (i17 == 0) {
            m2.j("MicroMsg.Improve.InputUIC", "checkFixScrollUtilMatchViewBottom: left count=0, skip", null);
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            return;
        }
        int iK3 = K3(view);
        int i18 = this.f158893i;
        if (i18 == -1) {
            this.f158893i = iK3;
        } else if (i18 == iK3) {
            m2.j("MicroMsg.Improve.InputUIC", "checkFixScrollUtilMatchViewBottom: skip", null);
            this.f158893i = -1;
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            return;
        }
        int i19 = i16 - iK3;
        m2.j("MicroMsg.Improve.InputUIC", "checkFixScrollUtilMatchViewBottom: targetY:" + i16 + ", viewBottomRawY:" + iK3 + ", needScrollY:" + i19, null);
        getRecycleView().scrollBy(0, -i19);
        if (i19 != 0 || z16) {
            getRecycleView().postDelayed(new t(this, view, i16, i17), 50L);
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        } else {
            this.f158893i = -1;
            SnsMethodCalculate.markEndTimeMs("checkFixScrollUtilMatchViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        }
    }

    public final int G3(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        Iterator it = this.f158891g.iterator();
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
        SnsMethodCalculate.markEndTimeMs("genCommentFlag", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return i16;
    }

    public final SnsCommentFooter I3() {
        SnsMethodCalculate.markStartTimeMs("getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        Object value = ((oh5.n) this.f158889e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsCommentFooter snsCommentFooter = (SnsCommentFooter) value;
        SnsMethodCalculate.markEndTimeMs("getCommentFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return snsCommentFooter;
    }

    public final uy3.b J3() {
        SnsMethodCalculate.markStartTimeMs("getCommentKeyBoardStateDelegate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        uy3.b bVar = (uy3.b) ((oh5.n) this.f158888d).getValue();
        SnsMethodCalculate.markEndTimeMs("getCommentKeyBoardStateDelegate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return bVar;
    }

    public final int K3(View view) {
        SnsMethodCalculate.markStartTimeMs("getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        m2.j("MicroMsg.Improve.InputUIC", "getViewBottomRawY: rawTopY=" + iArr[1] + ", viewHeight:" + view.getHeight(), null);
        int height = iArr[1] + view.getHeight();
        SnsMethodCalculate.markEndTimeMs("getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return height;
    }

    public final void L3() {
        SnsMethodCalculate.markStartTimeMs("hideFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        ah0.v.V(new w(this));
        SnsMethodCalculate.markEndTimeMs("hideFooter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    public final void N3(View view, SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if (Build.VERSION.SDK_INT >= 30) {
            SnsMethodCalculate.markStartTimeMs("scrollRecyclerViewToInputView_R", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            snsCommentFooter.setWindowInsetsAnimationCallback(new b0(this, view, snsCommentFooter, K3(view)));
            SnsMethodCalculate.markEndTimeMs("scrollRecyclerViewToInputView_R", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        } else {
            SnsMethodCalculate.markStartTimeMs("scrollRecyclerViewToInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            f0Var2.f292775d = 10;
            new q3().postDelayed(new a0(this, f0Var2, f0Var, snsCommentFooter, view), 90L);
            SnsMethodCalculate.markEndTimeMs("scrollRecyclerViewToInputView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        }
        SnsMethodCalculate.markEndTimeMs("waitCommentFooterShowAndScrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    @Override // rz3.d0
    public boolean Z0(MotionEvent ev5) {
        SnsMethodCalculate.markStartTimeMs("handleDownEvent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        kotlin.jvm.internal.o.g(ev5, "ev");
        SnsMethodCalculate.markStartTimeMs("commentFooterIsVisible", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        boolean z16 = I3().getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("commentFooterIsVisible", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        if (!z16 || j.Companion.a(I3(), ev5)) {
            SnsMethodCalculate.markEndTimeMs("handleDownEvent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
            return false;
        }
        L3();
        SnsMethodCalculate.markEndTimeMs("handleDownEvent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        super.onActivityResult(i16, i17, intent);
        if (i16 != 26) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        } else {
            I3().G(i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        L3();
        boolean zOnBackPressed = super.onBackPressed();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        return zOnBackPressed;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        alive();
        alive();
        alive();
        alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        dead();
        dead();
        dead();
        dead();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        super.onPause();
        J3().a();
        dead();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        super.onResume();
        J3().c();
        I3().x();
        alive();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        super.onWindowFocusChanged(z16);
        if (z16) {
            J3().c();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
    }
}
