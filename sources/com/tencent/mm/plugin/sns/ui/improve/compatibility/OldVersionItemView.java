package com.tencent.mm.plugin.sns.ui.improve.compatibility;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.SnsOldItemContactEvent;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.plugin.sns.ui.improve.component.r;
import com.tencent.mm.plugin.sns.ui.improve.component.w1;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gr1.e;
import jz3.s0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import mt3.u1;
import n04.c;
import n04.d;
import nr3.z2;
import nz3.p;
import oh5.f0;
import oh5.g;
import oh5.h;
import qz3.l;
import yy3.a;
import yy3.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/compatibility/OldVersionItemView;", "Landroid/widget/FrameLayout;", "Ljz3/s0;", "Ln04/c;", "Lyy3/a;", "", "getPosition", "Lnz3/p;", "getSnsInfo", "Landroid/graphics/Rect;", "getDisplayRect", "Lcom/tencent/mm/plugin/sns/ui/improve/component/w1;", "p", "Loh5/g;", "getUicHolder", "()Lcom/tencent/mm/plugin/sns/ui/improve/component/w1;", "uicHolder", "Lcom/tencent/mm/plugin/sns/ui/improve/component/r;", "q", "getFixUIC", "()Lcom/tencent/mm/plugin/sns/ui/improve/component/r;", "fixUIC", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class OldVersionItemView extends FrameLayout implements s0, c, a {

    /* renamed from: r */
    public static final /* synthetic */ int f158854r = 0;

    /* renamed from: d */
    public final y f158855d;

    /* renamed from: e */
    public final IListener f158856e;

    /* renamed from: f */
    public final IListener f158857f;

    /* renamed from: g */
    public final IListener f158858g;

    /* renamed from: h */
    public final IListener f158859h;

    /* renamed from: i */
    public pz3.a f158860i;

    /* renamed from: m */
    public String f158861m;

    /* renamed from: n */
    public View f158862n;

    /* renamed from: o */
    public c75.s0 f158863o;

    /* renamed from: p, reason: from kotlin metadata */
    public final g uicHolder;

    /* renamed from: q, reason: from kotlin metadata */
    public final g fixUIC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldVersionItemView(Context context) {
        super(context);
        o.g(context, "context");
        Object context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        final y yVar = (y) context2;
        this.f158855d = yVar;
        this.f158856e = new IListener<SnsOldItemContactEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1
            {
                this.__eventId = 1557205740;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsOldItemContactEvent event = (SnsOldItemContactEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                o.g(event, "event");
                m2.j("MicroMsg.Improve.OldItem", "oldItemContactEvent", null);
                OldVersionItemView oldVersionItemView = this.f158866d;
                if (OldVersionItemView.i(oldVersionItemView) != null) {
                    OldVersionItemView.j(oldVersionItemView, oldVersionItemView.getPosition());
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                return true;
            }
        };
        this.f158857f = new IListener<SnsTranslateStartEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1
            {
                this.__eventId = 1200144606;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateStartEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateStartEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.cx r12 = r12.f52188g
                    int r2 = r12.f212521a
                    r3 = 0
                    r4 = 1
                    r5 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r6 = r11.f158868d
                    if (r2 != r4) goto L7e
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r7)
                    pz3.a r8 = r6.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r7)
                    r2 = 0
                    if (r8 == 0) goto L38
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L38
                    java.lang.String r8 = r8.f1()
                    goto L39
                L38:
                    r8 = r2
                L39:
                    java.lang.String r9 = r12.f212522b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L7e
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    java.lang.String r12 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r7)
                    android.view.View r5 = r6.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r7)
                    if (r5 == 0) goto L5e
                    java.lang.Object r2 = r5.getTag()
                L5e:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L94
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r12 = r2.f159379m0
                    if (r12 == 0) goto L94
                    java.lang.String r12 = "postDescTranslateStart"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r5)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r6 = r2.f159380n
                    if (r6 == 0) goto L7a
                    r6.j(r4)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r2 = r2.f159380n
                    r2.setVisibility(r3)
                L7a:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r5)
                    goto L94
                L7e:
                    int r2 = r12.f212521a
                    if (r2 != r5) goto L94
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r6)
                    if (r12 == 0) goto L94
                    int r12 = r6.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r6, r12)
                L94:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158858g = new IListener<SnsTranslateFinishEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1
            {
                this.__eventId = 2139223297;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateFinishEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateFinishEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.ax r12 = r12.f52186g
                    java.lang.String r2 = r12.f212349b
                    java.lang.String r2 = r12.f212350c
                    java.lang.String r3 = r12.f212351d
                    int r4 = r12.f212348a
                    r5 = 1
                    r6 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r7 = r11.f158867d
                    if (r4 != r5) goto L75
                    int r4 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r4 = "access$getItem$p"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
                    pz3.a r8 = r7.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
                    r4 = 0
                    if (r8 == 0) goto L3d
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L3d
                    java.lang.String r8 = r8.f1()
                    goto L3e
                L3d:
                    r8 = r4
                L3e:
                    java.lang.String r9 = r12.f212349b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L75
                    java.lang.String r8 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r8, r6)
                    java.lang.String r6 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
                    android.view.View r7 = r7.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
                    if (r7 == 0) goto L63
                    java.lang.Object r4 = r7.getTag()
                L63:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r4 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r4
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.r6 r12 = com.tencent.mm.plugin.sns.model.s6.f(r12)
                    if (r4 == 0) goto L8b
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r5 = r4.f159379m0
                    if (r5 == 0) goto L8b
                    r5.x(r12, r4, r2, r3)
                    goto L8b
                L75:
                    int r2 = r12.f212348a
                    if (r2 != r6) goto L8b
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r6)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r7)
                    if (r12 == 0) goto L8b
                    int r12 = r7.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r7, r12)
                L8b:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r12 = 0
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158859h = new IListener<SnsUnTranslateEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1
            {
                this.__eventId = -868441523;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r10) {
                /*
                    r9 = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsUnTranslateEvent r10 = (com.tencent.mm.autogen.events.SnsUnTranslateEvent) r10
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r10, r2)
                    dl.dx r10 = r10.f52189g
                    int r2 = r10.f212660a
                    r3 = 1
                    r4 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r5 = r9.f158869d
                    if (r2 != r3) goto L69
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    pz3.a r6 = r5.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    r2 = 0
                    if (r6 == 0) goto L37
                    nz3.p r6 = r6.k()
                    if (r6 == 0) goto L37
                    java.lang.String r6 = r6.f1()
                    goto L38
                L37:
                    r6 = r2
                L38:
                    java.lang.String r7 = r10.f212661b
                    long r7 = com.tencent.mm.plugin.sns.storage.r2.n(r7)
                    java.lang.String r7 = pw3.x0.t0(r7)
                    boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
                    if (r6 == 0) goto L69
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    java.lang.String r10 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r3)
                    android.view.View r4 = r5.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r3)
                    if (r4 == 0) goto L5d
                    java.lang.Object r2 = r4.getTag()
                L5d:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L7f
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r10 = r2.f159379m0
                    if (r10 == 0) goto L7f
                    r10.z(r2)
                    goto L7f
                L69:
                    int r2 = r10.f212660a
                    if (r2 != r4) goto L7f
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    c75.s0 r10 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r5)
                    if (r10 == 0) goto L7f
                    int r10 = r5.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r5, r10)
                L7f:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r10 = 0
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158861m = "";
        this.uicHolder = h.a(new yy3.c(this));
        this.fixUIC = h.a(new b(this));
    }

    private final r getFixUIC() {
        SnsMethodCalculate.markStartTimeMs("getFixUIC", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        r rVar = (r) this.fixUIC.getValue();
        SnsMethodCalculate.markEndTimeMs("getFixUIC", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return rVar;
    }

    private final w1 getUicHolder() {
        SnsMethodCalculate.markStartTimeMs("getUicHolder", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        w1 w1Var = (w1) this.uicHolder.getValue();
        SnsMethodCalculate.markEndTimeMs("getUicHolder", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return w1Var;
    }

    public static final /* synthetic */ c75.s0 i(OldVersionItemView oldVersionItemView) {
        SnsMethodCalculate.markStartTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        c75.s0 s0Var = oldVersionItemView.f158863o;
        SnsMethodCalculate.markEndTimeMs("access$getHolder$p", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return s0Var;
    }

    public static final /* synthetic */ void j(OldVersionItemView oldVersionItemView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        oldVersionItemView.k(i16);
        SnsMethodCalculate.markEndTimeMs("access$loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // jz3.s0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("hideDivider", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        SnsMethodCalculate.markEndTimeMs("hideDivider", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // jz3.s0
    public void b() {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
            return;
        }
        pz3.a aVar = this.f158860i;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        } else {
            baseViewHolder.D.setText(pVarK.l1());
            SnsMethodCalculate.markEndTimeMs("realTimeUpdate", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        }
    }

    @Override // jz3.s0
    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        m2.j("MicroMsg.Improve.OldItem", "[" + hashCode() + "] onBindViewHolder: ", null);
        this.f158857f.alive();
        this.f158858g.alive();
        this.f158859h.alive();
        this.f158856e.alive();
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return f0Var;
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        int i17 = (baseViewHolder != null ? baseViewHolder.f159358c : 0) - 1;
        if (getContext() instanceof Activity) {
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                StringBuilder sb6 = new StringBuilder("play position:");
                sb6.append(i17);
                sb6.append(' ');
                pz3.a aVar = this.f158860i;
                sb6.append(aVar != null ? aVar.k() : null);
                m2.e("MicroMsg.Improve.OldItem", sb6.toString(), null);
                SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
                return;
            }
        }
        StringBuilder sb7 = new StringBuilder("play position:");
        sb7.append(i17);
        sb7.append(' ');
        pz3.a aVar2 = this.f158860i;
        sb7.append(aVar2 != null ? aVar2.k() : null);
        m2.j("MicroMsg.Improve.OldItem", sb7.toString(), null);
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder2 = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if ((baseViewHolder2 != null ? baseViewHolder2.f159379m0 : null) instanceof d) {
            Object obj = baseViewHolder2.f159379m0;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.video.ISnsAutoPlayItem");
            ((d) obj).d(baseViewHolder2, i17);
            if (baseViewHolder2.f159371i0.isAd()) {
                z2.f313937a.h(baseViewHolder2.f159371i0);
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if ((baseViewHolder != null ? baseViewHolder.f159379m0 : null) instanceof d) {
            Object obj = baseViewHolder.f159379m0;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.video.ISnsAutoPlayItem");
            ((d) obj).e();
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // jz3.s0
    public void f() {
        SnsMethodCalculate.markStartTimeMs("viewRecycleInMain", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        SnsMethodCalculate.markEndTimeMs("viewRecycleInMain", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // jz3.s0
    public boolean g(c75.s0 holder, pz3.a item, int i16) {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs("measure", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        o.g(holder, "holder");
        o.g(item, "item");
        SnsMethodCalculate.markStartTimeMs("isItemChanged", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        String strF1 = item.k().f1();
        pz3.a aVar = this.f158860i;
        boolean z16 = !o.b(strF1, (aVar == null || (pVarK = aVar.k()) == null) ? null : pVarK.f1());
        SnsMethodCalculate.markEndTimeMs("isItemChanged", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        this.f158863o = holder;
        this.f158860i = item;
        this.f158861m = item.k().f1();
        m2.j("MicroMsg.Improve.OldItem", "[" + hashCode() + "]onBindViewHolder pos:" + i16, null);
        k(i16 - 1);
        if (item.k().isAd()) {
            u1.a(208, 1);
        }
        SnsMethodCalculate.markEndTimeMs("measure", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        e.f255482a.e(12076, "BrowseAdFeedCount", this.f158861m);
        return z16;
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if (!((baseViewHolder != null ? baseViewHolder.f159379m0 : null) instanceof d)) {
            Rect rect = new Rect();
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
            return rect;
        }
        Object obj = baseViewHolder.f159379m0;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.video.ISnsAutoPlayItem");
        Rect displayRect = ((d) obj).getDisplayRect();
        if (displayRect == null) {
            StringBuilder sb6 = new StringBuilder("getDisplayRect null rect! info:");
            pz3.a aVar = this.f158860i;
            sb6.append(aVar != null ? aVar.k() : null);
            m2.e("MicroMsg.Improve.OldItem", sb6.toString(), null);
            displayRect = new Rect();
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return displayRect;
    }

    @Override // yy3.a
    public int getPosition() {
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        c75.s0 s0Var = this.f158863o;
        int adapterPosition = (s0Var != null ? s0Var.getAdapterPosition() : 0) - 1;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return adapterPosition;
    }

    @Override // yy3.a
    public p getSnsInfo() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        pz3.a aVar = this.f158860i;
        p pVarK = aVar != null ? aVar.k() : null;
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return pVarK;
    }

    @Override // jz3.s0
    public Object h(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        m2.j("MicroMsg.Improve.OldItem", "[" + hashCode() + "]onViewRecycled", null);
        this.f158857f.dead();
        this.f158858g.dead();
        this.f158859h.dead();
        this.f158856e.dead();
        l.b(this.f158861m);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return f0Var;
    }

    public final void k(int i16) {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs("loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        pz3.a aVar = this.f158860i;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
            return;
        }
        if (i16 < 0) {
            m2.e("MicroMsg.Improve.OldItem", "invalid position:" + i16, null);
            SnsMethodCalculate.markEndTimeMs("loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
            return;
        }
        int iP = pp.p(pVarK.g1());
        m2.j("MicroMsg.Improve.OldItem", "[" + hashCode() + "]loadView pos:" + i16 + " type:" + iP, null);
        w1 uicHolder = getUicHolder();
        View view = this.f158862n;
        uicHolder.getClass();
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        pp ppVar = uicHolder.f159141e;
        View viewD = ppVar != null ? ppVar.d(pVarK.g1(), i16, iP, view) : null;
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        this.f158862n = viewD;
        if (viewD == null) {
            m2.s("MicroMsg.Improve.OldItem", "loadView is null", null);
            SnsMethodCalculate.markEndTimeMs("loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        } else {
            if ((viewD != null ? viewD.getParent() : null) == null) {
                removeAllViews();
                addView(this.f158862n);
            }
            SnsMethodCalculate.markEndTimeMs("loadView", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        }
    }

    @Override // jz3.s0
    public String name() {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        StringBuilder sb6 = new StringBuilder("Old");
        pz3.a aVar = this.f158860i;
        if (aVar != null && (pVarK = aVar.k()) != null) {
            View view = this.f158862n;
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
            if ((baseViewHolder != null ? baseViewHolder.f159379m0 : null) != null) {
                sb6.append("-");
                BaseTimeLineItem baseTimeLineItem = baseViewHolder.f159379m0;
                sb6.append(baseTimeLineItem != null ? baseTimeLineItem.w() : null);
            } else {
                if (pVarK.isAd()) {
                    sb6.append("-ad");
                }
                sb6.append("-type:" + pp.p(pVarK.g1()));
            }
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return string;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        super.onAttachedToWindow();
        int position = getPosition();
        k(position);
        m2.j("MicroMsg.Improve.OldItem", "[" + hashCode() + "]onAttachedToWindow position:" + position, null);
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append("]onDetachedFromWindow id:");
        pz3.a aVar = this.f158860i;
        sb6.append((aVar == null || (pVarK = aVar.k()) == null) ? null : pVarK.f1());
        m2.j("MicroMsg.Improve.OldItem", sb6.toString(), null);
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        pz3.a aVar = this.f158860i;
        p pVarK = aVar != null ? aVar.k() : null;
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            r fixUIC = getFixUIC();
            fixUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("getNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
            boolean z17 = fixUIC.f159085d;
            SnsMethodCalculate.markEndTimeMs("getNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
            if (z17) {
                r fixUIC2 = getFixUIC();
                if (pVarK != null && pVarK.isAd()) {
                    z16 = true;
                }
                fixUIC2.getClass();
                SnsMethodCalculate.markStartTimeMs("setNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
                fixUIC2.f159085d = !z16;
                SnsMethodCalculate.markEndTimeMs("setNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
                StringBuilder sb6 = new StringBuilder("fix rv scroll distance flag:");
                r fixUIC3 = getFixUIC();
                fixUIC3.getClass();
                SnsMethodCalculate.markStartTimeMs("getNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
                boolean z18 = fixUIC3.f159085d;
                SnsMethodCalculate.markEndTimeMs("getNeedFixRVScroll", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
                sb6.append(z18);
                m2.j("MicroMsg.Improve.OldItem", sb6.toString(), null);
            }
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        return zOnInterceptTouchEvent;
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if ((baseViewHolder != null ? baseViewHolder.f159379m0 : null) instanceof d) {
            Object obj = baseViewHolder.f159379m0;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.video.ISnsAutoPlayItem");
            ((d) obj).pause();
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
        View view = this.f158862n;
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) (view != null ? view.getTag() : null);
        if ((baseViewHolder != null ? baseViewHolder.f159379m0 : null) instanceof d) {
            Object obj = baseViewHolder.f159379m0;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.video.ISnsAutoPlayItem");
            ((d) obj).stop();
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldVersionItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Object context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        final y yVar = (y) context2;
        this.f158855d = yVar;
        this.f158856e = new IListener<SnsOldItemContactEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1
            {
                this.__eventId = 1557205740;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsOldItemContactEvent event = (SnsOldItemContactEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                o.g(event, "event");
                m2.j("MicroMsg.Improve.OldItem", "oldItemContactEvent", null);
                OldVersionItemView oldVersionItemView = this.f158866d;
                if (OldVersionItemView.i(oldVersionItemView) != null) {
                    OldVersionItemView.j(oldVersionItemView, oldVersionItemView.getPosition());
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                return true;
            }
        };
        this.f158857f = new IListener<SnsTranslateStartEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1
            {
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateStartEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateStartEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.cx r12 = r12.f52188g
                    int r2 = r12.f212521a
                    r3 = 0
                    r4 = 1
                    r5 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r6 = r11.f158868d
                    if (r2 != r4) goto L7e
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r7)
                    pz3.a r8 = r6.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r7)
                    r2 = 0
                    if (r8 == 0) goto L38
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L38
                    java.lang.String r8 = r8.f1()
                    goto L39
                L38:
                    r8 = r2
                L39:
                    java.lang.String r9 = r12.f212522b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L7e
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    java.lang.String r12 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r7)
                    android.view.View r5 = r6.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r7)
                    if (r5 == 0) goto L5e
                    java.lang.Object r2 = r5.getTag()
                L5e:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L94
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r12 = r2.f159379m0
                    if (r12 == 0) goto L94
                    java.lang.String r12 = "postDescTranslateStart"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r5)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r6 = r2.f159380n
                    if (r6 == 0) goto L7a
                    r6.j(r4)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r2 = r2.f159380n
                    r2.setVisibility(r3)
                L7a:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r5)
                    goto L94
                L7e:
                    int r2 = r12.f212521a
                    if (r2 != r5) goto L94
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r6)
                    if (r12 == 0) goto L94
                    int r12 = r6.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r6, r12)
                L94:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158858g = new IListener<SnsTranslateFinishEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1
            {
                this.__eventId = 2139223297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateFinishEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateFinishEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.ax r12 = r12.f52186g
                    java.lang.String r2 = r12.f212349b
                    java.lang.String r2 = r12.f212350c
                    java.lang.String r3 = r12.f212351d
                    int r4 = r12.f212348a
                    r5 = 1
                    r6 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r7 = r11.f158867d
                    if (r4 != r5) goto L75
                    int r4 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r4 = "access$getItem$p"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
                    pz3.a r8 = r7.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
                    r4 = 0
                    if (r8 == 0) goto L3d
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L3d
                    java.lang.String r8 = r8.f1()
                    goto L3e
                L3d:
                    r8 = r4
                L3e:
                    java.lang.String r9 = r12.f212349b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L75
                    java.lang.String r8 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r8, r6)
                    java.lang.String r6 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
                    android.view.View r7 = r7.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
                    if (r7 == 0) goto L63
                    java.lang.Object r4 = r7.getTag()
                L63:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r4 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r4
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.r6 r12 = com.tencent.mm.plugin.sns.model.s6.f(r12)
                    if (r4 == 0) goto L8b
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r5 = r4.f159379m0
                    if (r5 == 0) goto L8b
                    r5.x(r12, r4, r2, r3)
                    goto L8b
                L75:
                    int r2 = r12.f212348a
                    if (r2 != r6) goto L8b
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r6)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r7)
                    if (r12 == 0) goto L8b
                    int r12 = r7.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r7, r12)
                L8b:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r12 = 0
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158859h = new IListener<SnsUnTranslateEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1
            {
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsUnTranslateEvent r10 = (com.tencent.mm.autogen.events.SnsUnTranslateEvent) r10
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r10, r2)
                    dl.dx r10 = r10.f52189g
                    int r2 = r10.f212660a
                    r3 = 1
                    r4 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r5 = r9.f158869d
                    if (r2 != r3) goto L69
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    pz3.a r6 = r5.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    r2 = 0
                    if (r6 == 0) goto L37
                    nz3.p r6 = r6.k()
                    if (r6 == 0) goto L37
                    java.lang.String r6 = r6.f1()
                    goto L38
                L37:
                    r6 = r2
                L38:
                    java.lang.String r7 = r10.f212661b
                    long r7 = com.tencent.mm.plugin.sns.storage.r2.n(r7)
                    java.lang.String r7 = pw3.x0.t0(r7)
                    boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
                    if (r6 == 0) goto L69
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    java.lang.String r10 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r3)
                    android.view.View r4 = r5.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r3)
                    if (r4 == 0) goto L5d
                    java.lang.Object r2 = r4.getTag()
                L5d:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L7f
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r10 = r2.f159379m0
                    if (r10 == 0) goto L7f
                    r10.z(r2)
                    goto L7f
                L69:
                    int r2 = r10.f212660a
                    if (r2 != r4) goto L7f
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    c75.s0 r10 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r5)
                    if (r10 == 0) goto L7f
                    int r10 = r5.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r5, r10)
                L7f:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r10 = 0
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158861m = "";
        this.uicHolder = h.a(new yy3.c(this));
        this.fixUIC = h.a(new b(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldVersionItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Object context2 = getContext();
        o.e(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        final y yVar = (y) context2;
        this.f158855d = yVar;
        this.f158856e = new IListener<SnsOldItemContactEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1
            {
                this.__eventId = 1557205740;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsOldItemContactEvent event = (SnsOldItemContactEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                o.g(event, "event");
                m2.j("MicroMsg.Improve.OldItem", "oldItemContactEvent", null);
                OldVersionItemView oldVersionItemView = this.f158866d;
                if (OldVersionItemView.i(oldVersionItemView) != null) {
                    OldVersionItemView.j(oldVersionItemView, oldVersionItemView.getPosition());
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$oldItemContactListener$1");
                return true;
            }
        };
        this.f158857f = new IListener<SnsTranslateStartEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1
            {
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateStartEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateStartEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.cx r12 = r12.f52188g
                    int r2 = r12.f212521a
                    r3 = 0
                    r4 = 1
                    r5 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r6 = r11.f158868d
                    if (r2 != r4) goto L7e
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r7)
                    pz3.a r8 = r6.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r7)
                    r2 = 0
                    if (r8 == 0) goto L38
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L38
                    java.lang.String r8 = r8.f1()
                    goto L39
                L38:
                    r8 = r2
                L39:
                    java.lang.String r9 = r12.f212522b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L7e
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    java.lang.String r12 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r7)
                    android.view.View r5 = r6.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r7)
                    if (r5 == 0) goto L5e
                    java.lang.Object r2 = r5.getTag()
                L5e:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L94
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r12 = r2.f159379m0
                    if (r12 == 0) goto L94
                    java.lang.String r12 = "postDescTranslateStart"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r5)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r6 = r2.f159380n
                    if (r6 == 0) goto L7a
                    r6.j(r4)
                    com.tencent.mm.plugin.sns.ui.SnsTranslateResultView r2 = r2.f159380n
                    r2.setVisibility(r3)
                L7a:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r5)
                    goto L94
                L7e:
                    int r2 = r12.f212521a
                    if (r2 != r5) goto L94
                    java.lang.String r12 = r12.f212522b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r5)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r6)
                    if (r12 == 0) goto L94
                    int r12 = r6.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r6, r12)
                L94:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateStartListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158858g = new IListener<SnsTranslateFinishEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1
            {
                this.__eventId = 2139223297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsTranslateFinishEvent r12 = (com.tencent.mm.autogen.events.SnsTranslateFinishEvent) r12
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r12, r2)
                    dl.ax r12 = r12.f52186g
                    java.lang.String r2 = r12.f212349b
                    java.lang.String r2 = r12.f212350c
                    java.lang.String r3 = r12.f212351d
                    int r4 = r12.f212348a
                    r5 = 1
                    r6 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r7 = r11.f158867d
                    if (r4 != r5) goto L75
                    int r4 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r4 = "access$getItem$p"
                    java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
                    pz3.a r8 = r7.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
                    r4 = 0
                    if (r8 == 0) goto L3d
                    nz3.p r8 = r8.k()
                    if (r8 == 0) goto L3d
                    java.lang.String r8 = r8.f1()
                    goto L3e
                L3d:
                    r8 = r4
                L3e:
                    java.lang.String r9 = r12.f212349b
                    long r9 = com.tencent.mm.plugin.sns.storage.r2.n(r9)
                    java.lang.String r9 = pw3.x0.t0(r9)
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
                    if (r8 == 0) goto L75
                    java.lang.String r8 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r8, r6)
                    java.lang.String r6 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
                    android.view.View r7 = r7.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
                    if (r7 == 0) goto L63
                    java.lang.Object r4 = r7.getTag()
                L63:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r4 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r4
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.r6 r12 = com.tencent.mm.plugin.sns.model.s6.f(r12)
                    if (r4 == 0) goto L8b
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r5 = r4.f159379m0
                    if (r5 == 0) goto L8b
                    r5.x(r12, r4, r2, r3)
                    goto L8b
                L75:
                    int r2 = r12.f212348a
                    if (r2 != r6) goto L8b
                    java.lang.String r12 = r12.f212349b
                    com.tencent.mm.plugin.sns.model.s6.a(r12, r6)
                    c75.s0 r12 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r7)
                    if (r12 == 0) goto L8b
                    int r12 = r7.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r7, r12)
                L8b:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r12 = 0
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$translateFinishListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158859h = new IListener<SnsUnTranslateEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1
            {
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    this = this;
                    java.lang.String r0 = "callback"
                    java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    com.tencent.mm.autogen.events.SnsUnTranslateEvent r10 = (com.tencent.mm.autogen.events.SnsUnTranslateEvent) r10
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                    java.lang.String r2 = "event"
                    kotlin.jvm.internal.o.g(r10, r2)
                    dl.dx r10 = r10.f52189g
                    int r2 = r10.f212660a
                    r3 = 1
                    r4 = 2
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView r5 = r9.f158869d
                    if (r2 != r3) goto L69
                    int r2 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.f158854r
                    java.lang.String r2 = "access$getItem$p"
                    java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                    pz3.a r6 = r5.f158860i
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                    r2 = 0
                    if (r6 == 0) goto L37
                    nz3.p r6 = r6.k()
                    if (r6 == 0) goto L37
                    java.lang.String r6 = r6.f1()
                    goto L38
                L37:
                    r6 = r2
                L38:
                    java.lang.String r7 = r10.f212661b
                    long r7 = com.tencent.mm.plugin.sns.storage.r2.n(r7)
                    java.lang.String r7 = pw3.x0.t0(r7)
                    boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
                    if (r6 == 0) goto L69
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    java.lang.String r10 = "access$getItemView$p"
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r3)
                    android.view.View r4 = r5.f158862n
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r3)
                    if (r4 == 0) goto L5d
                    java.lang.Object r2 = r4.getTag()
                L5d:
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder r2 = (com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder) r2
                    if (r2 == 0) goto L7f
                    com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem r10 = r2.f159379m0
                    if (r10 == 0) goto L7f
                    r10.z(r2)
                    goto L7f
                L69:
                    int r2 = r10.f212660a
                    if (r2 != r4) goto L7f
                    java.lang.String r10 = r10.f212661b
                    com.tencent.mm.plugin.sns.model.s6.k(r10, r4)
                    c75.s0 r10 = com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.i(r5)
                    if (r10 == 0) goto L7f
                    int r10 = r5.getPosition()
                    com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView.j(r5, r10)
                L7f:
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                    r10 = 0
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$unTranslateListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f158861m = "";
        this.uicHolder = h.a(new yy3.c(this));
        this.fixUIC = h.a(new b(this));
    }
}
