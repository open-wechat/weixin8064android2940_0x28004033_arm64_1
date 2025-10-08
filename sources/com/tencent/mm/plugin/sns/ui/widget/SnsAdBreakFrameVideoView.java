package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdGestureShowSamplePoints;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

@Metadata(d1 = {"\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB\u001b\b\u0016\u0012\u0006\u0010s\u001a\u00020r\u0012\b\u0010u\u001a\u0004\u0018\u00010t\u00a2\u0006\u0004\bv\u0010wJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R,\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R,\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(\"\u0004\b/\u0010*R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u001b018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u0010A\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001098\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010I\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010Q\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Y\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010h\u001a\u00020b2\u0006\u0010c\u001a\u00020b8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bj\u0010kR\u001c\u0010n\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010i8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bm\u0010kR\u0014\u0010q\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bo\u0010p\u00a8\u0006x"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/SnsAdBreakFrameVideoView;", "Landroid/widget/FrameLayout;", "Lwz3/x0;", "Lwz3/w0;", "", "alpha", "Loh5/f0;", "setFrameLayoutAlpha", "", "getCurrentPosInMills", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "setThumbViewLayoutParams", "Lcom/tencent/mm/plugin/sns/ad/widget/alphavideo/AdAlphaPlayerView;", "d", "Lcom/tencent/mm/plugin/sns/ad/widget/alphavideo/AdAlphaPlayerView;", "getMPlayerView", "()Lcom/tencent/mm/plugin/sns/ad/widget/alphavideo/AdAlphaPlayerView;", "setMPlayerView", "(Lcom/tencent/mm/plugin/sns/ad/widget/alphavideo/AdAlphaPlayerView;)V", "mPlayerView", "Landroid/widget/ImageView;", "e", "Loh5/g;", "getMBreakThumbView", "()Landroid/widget/ImageView;", "mBreakThumbView", "Landroid/view/View;", "f", "Landroid/view/View;", "getDebugOverlayView", "()Landroid/view/View;", "setDebugOverlayView", "(Landroid/view/View;)V", "debugOverlayView", "Lf4/a;", "Ljava/lang/Void;", "h", "Lf4/a;", "getDetachedListener", "()Lf4/a;", "setDetachedListener", "(Lf4/a;)V", "detachedListener", "Landroid/content/res/Configuration;", "i", "getOnConfigurationChangeListener", "setOnConfigurationChangeListener", "onConfigurationChangeListener", "", "m", "Ljava/util/List;", "getToRemoveViewList", "()Ljava/util/List;", "setToRemoveViewList", "(Ljava/util/List;)V", "toRemoveViewList", "Lkotlin/Function0;", "", "n", "Ldi5/a;", "getCanClickAction", "()Ldi5/a;", "setCanClickAction", "(Ldi5/a;)V", "canClickAction", "Landroid/graphics/Rect;", "o", "Landroid/graphics/Rect;", "getCanClickArea", "()Landroid/graphics/Rect;", "setCanClickArea", "(Landroid/graphics/Rect;)V", "canClickArea", "Lkotlinx/coroutines/x0;", "p", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "setScope", "(Lkotlinx/coroutines/x0;)V", "scope", "Lcom/tencent/mm/plugin/sns/ui/widget/p;", "r", "Lcom/tencent/mm/plugin/sns/ui/widget/p;", "getOnProgressListener", "()Lcom/tencent/mm/plugin/sns/ui/widget/p;", "setOnProgressListener", "(Lcom/tencent/mm/plugin/sns/ui/widget/p;)V", "onProgressListener", "Luq3/j0;", "s", "Luq3/j0;", "getGestureDebugInfo", "()Luq3/j0;", "setGestureDebugInfo", "(Luq3/j0;)V", "gestureDebugInfo", "", "value", "getRenderMode", "()I", "setRenderMode", "(I)V", "renderMode", "Lkotlinx/coroutines/flow/m2;", "getCompletionFlow", "()Lkotlinx/coroutines/flow/m2;", "completionFlow", "getRenderFlow", "renderFlow", "getDurationMs", "()J", "durationMs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsAdBreakFrameVideoView extends FrameLayout implements wz3.x0, wz3.w0 {

    /* renamed from: u */
    public static final /* synthetic */ int f160931u = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public AdAlphaPlayerView mPlayerView;

    /* renamed from: e, reason: from kotlin metadata */
    public final oh5.g mBreakThumbView;

    /* renamed from: f, reason: from kotlin metadata */
    public View debugOverlayView;

    /* renamed from: g */
    public boolean f160935g;

    /* renamed from: h, reason: from kotlin metadata */
    public f4.a detachedListener;

    /* renamed from: i, reason: from kotlin metadata */
    public f4.a onConfigurationChangeListener;

    /* renamed from: m, reason: from kotlin metadata */
    public List toRemoveViewList;

    /* renamed from: n, reason: from kotlin metadata */
    public di5.a canClickAction;

    /* renamed from: o, reason: from kotlin metadata */
    public Rect canClickArea;

    /* renamed from: p, reason: from kotlin metadata */
    public kotlinx.coroutines.x0 scope;

    /* renamed from: q */
    public int f160942q;

    /* renamed from: r, reason: from kotlin metadata */
    public p onProgressListener;

    /* renamed from: s, reason: from kotlin metadata */
    public uq3.j0 gestureDebugInfo;

    /* renamed from: t */
    public final kotlinx.coroutines.flow.h2 f160945t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsAdBreakFrameVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.mBreakThumbView = oh5.h.a(new u(this));
        this.f160935g = true;
        this.toRemoveViewList = new ArrayList();
        this.gestureDebugInfo = new uq3.j0();
        this.f160945t = kotlinx.coroutines.flow.q2.b(1, 0, null, 6, null);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        if (v55.c1.f378898a.g(new RepairerConfigAdGestureShowSamplePoints()) == 1) {
            SnsMethodCalculate.markStartTimeMs("initDebugOverlay", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            t tVar = new t(this, getContext());
            tVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.debugOverlayView = tVar;
            addView(tVar, getChildCount());
            SnsMethodCalculate.markEndTimeMs("initDebugOverlay", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public static final void e(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        snsAdBreakFrameVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        snsAdBreakFrameVideoView.f160935g = false;
        if (snsAdBreakFrameVideoView.getMBreakThumbView().getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "the break thumb view is not visible!", null);
            SnsMethodCalculate.markEndTimeMs("hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        } else {
            AdAlphaPlayerView adAlphaPlayerView = snsAdBreakFrameVideoView.mPlayerView;
            y64.c cVar = adAlphaPlayerView != null ? adAlphaPlayerView.f153695e : null;
            if (cVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdCoverVideoView", "the player is null, are you sure?", null);
                SnsMethodCalculate.markEndTimeMs("hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            } else {
                kotlinx.coroutines.x0 x0Var = snsAdBreakFrameVideoView.scope;
                if (x0Var != null) {
                    int i16 = kotlinx.coroutines.q0.J0;
                    kotlinx.coroutines.l.d(x0Var, new q(kotlinx.coroutines.p0.f293213d), null, new s(cVar, snsAdBreakFrameVideoView, null), 2, null);
                }
                SnsMethodCalculate.markEndTimeMs("hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$hideThumbViewWhenFirstFrameRender", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public Object a(String str, FrameLayout.LayoutParams layoutParams, String str2, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        boolean z16 = false;
        if (adAlphaPlayerView != null) {
            SnsMethodCalculate.markStartTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            boolean z17 = adAlphaPlayerView.f153701n;
            SnsMethodCalculate.markEndTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            if (z17) {
                z16 = true;
            }
        }
        if (z16) {
            oh5.f0 f0Var = oh5.f0.f319900a;
            SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            return f0Var;
        }
        Object objC = y3.c(10000L, new x(this, str, layoutParams, str2, null), continuation);
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return objC;
    }

    @Override // wz3.x0
    public void b(FrameLayout.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("updateLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("updateLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            return;
        }
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        if (adAlphaPlayerView != null) {
            adAlphaPlayerView.setLayoutParams(layoutParams);
        }
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("updateLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x001e  */
    @Override // wz3.x0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(long r14, boolean r16, di5.a r17, kotlin.coroutines.Continuation r18) {
        /*
            r13 = this;
            r6 = r13
            r0 = r18
            java.lang.String r7 = "seek"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            boolean r1 = r0 instanceof com.tencent.mm.plugin.sns.ui.widget.y
            if (r1 == 0) goto L1e
            r1 = r0
            com.tencent.mm.plugin.sns.ui.widget.y r1 = (com.tencent.mm.plugin.sns.ui.widget.y) r1
            int r2 = r1.f161445h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1e
            int r2 = r2 - r3
            r1.f161445h = r2
            goto L23
        L1e:
            com.tencent.mm.plugin.sns.ui.widget.y r1 = new com.tencent.mm.plugin.sns.ui.widget.y
            r1.<init>(r13, r0)
        L23:
            r9 = r1
            java.lang.Object r0 = r9.f161443f
            uh5.a r10 = uh5.a.f373049d
            int r1 = r9.f161445h
            r11 = 1
            if (r1 == 0) goto L47
            if (r1 != r11) goto L3c
            java.lang.Object r1 = r9.f161442e
            di5.a r1 = (di5.a) r1
            java.lang.Object r2 = r9.f161441d
            com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView r2 = (com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView) r2
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r1
            goto L6a
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            throw r0
        L47:
            kotlin.ResultKt.throwOnFailure(r0)
            com.tencent.mm.plugin.sns.ui.widget.b0 r12 = new com.tencent.mm.plugin.sns.ui.widget.b0
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r16
            r0.<init>(r1, r2, r4, r5)
            r9.f161441d = r6
            r0 = r17
            r9.f161442e = r0
            r9.f161445h = r11
            r1 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r1 = kotlinx.coroutines.y3.c(r1, r12, r9)
            if (r1 != r10) goto L69
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r10
        L69:
            r2 = r6
        L6a:
            if (r0 == 0) goto L84
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L84
            r0 = 0
            java.lang.String r1 = "SnsAdCoverVideoView"
            java.lang.String r3 = "try resume play"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r0)
            r2.resume()
        L84:
            oh5.f0 r0 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView.d(long, boolean, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        di5.a aVar = this.canClickAction;
        Rect rect = this.canClickArea;
        if (motionEvent == null || aVar == null || rect == null) {
            Objects.toString(motionEvent);
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            return zDispatchTouchEvent;
        }
        if (motionEvent.getX() <= rect.left || motionEvent.getX() >= rect.right || motionEvent.getY() <= rect.top || motionEvent.getY() >= rect.bottom || !((Boolean) aVar.invoke()).booleanValue()) {
            SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            return false;
        }
        motionEvent.toString();
        boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return zDispatchTouchEvent2;
    }

    public final void f() {
        y64.c cVar;
        SnsMethodCalculate.markStartTimeMs("restart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        try {
            AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
            if (adAlphaPlayerView != null && (cVar = adAlphaPlayerView.f153695e) != null) {
                ((y64.f0) cVar).seekTo(0);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCoverVideoView", "restart error", th6);
        }
        SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void g(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showBreakVideoThumb", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        ah0.v.V(new d0(z16, this));
        SnsMethodCalculate.markEndTimeMs("showBreakVideoThumb", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final di5.a getCanClickAction() {
        SnsMethodCalculate.markStartTimeMs("getCanClickAction", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        di5.a aVar = this.canClickAction;
        SnsMethodCalculate.markEndTimeMs("getCanClickAction", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return aVar;
    }

    public final Rect getCanClickArea() {
        SnsMethodCalculate.markStartTimeMs("getCanClickArea", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        Rect rect = this.canClickArea;
        SnsMethodCalculate.markEndTimeMs("getCanClickArea", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return rect;
    }

    @Override // wz3.x0
    public kotlinx.coroutines.flow.m2 getCompletionFlow() {
        SnsMethodCalculate.markStartTimeMs("getCompletionFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlinx.coroutines.flow.h2 h2Var = this.f160945t;
        SnsMethodCalculate.markEndTimeMs("getCompletionFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return h2Var;
    }

    @Override // wz3.x0
    public long getCurrentPosInMills() {
        y64.c cVar;
        SnsMethodCalculate.markStartTimeMs("getCurrentPosInMills", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        long currentPositionMs = (adAlphaPlayerView == null || (cVar = adAlphaPlayerView.f153695e) == null) ? -1L : ((y64.f0) cVar).getCurrentPositionMs();
        SnsMethodCalculate.markEndTimeMs("getCurrentPosInMills", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return currentPositionMs;
    }

    public final View getDebugOverlayView() {
        SnsMethodCalculate.markStartTimeMs("getDebugOverlayView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        View view = this.debugOverlayView;
        SnsMethodCalculate.markEndTimeMs("getDebugOverlayView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return view;
    }

    public final f4.a getDetachedListener() {
        SnsMethodCalculate.markStartTimeMs("getDetachedListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        f4.a aVar = this.detachedListener;
        SnsMethodCalculate.markEndTimeMs("getDetachedListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return aVar;
    }

    @Override // wz3.x0
    public long getDurationMs() {
        y64.c cVar;
        SnsMethodCalculate.markStartTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        long durationMs = (adAlphaPlayerView == null || (cVar = adAlphaPlayerView.f153695e) == null) ? 0L : ((y64.f0) cVar).getDurationMs();
        SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return durationMs;
    }

    public final uq3.j0 getGestureDebugInfo() {
        SnsMethodCalculate.markStartTimeMs("getGestureDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        uq3.j0 j0Var = this.gestureDebugInfo;
        SnsMethodCalculate.markEndTimeMs("getGestureDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return j0Var;
    }

    public final ImageView getMBreakThumbView() {
        SnsMethodCalculate.markStartTimeMs("getMBreakThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        Object value = ((oh5.n) this.mBreakThumbView).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        SnsMethodCalculate.markEndTimeMs("getMBreakThumbView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return imageView;
    }

    public final AdAlphaPlayerView getMPlayerView() {
        SnsMethodCalculate.markStartTimeMs("getMPlayerView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        SnsMethodCalculate.markEndTimeMs("getMPlayerView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return adAlphaPlayerView;
    }

    public final f4.a getOnConfigurationChangeListener() {
        SnsMethodCalculate.markStartTimeMs("getOnConfigurationChangeListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        f4.a aVar = this.onConfigurationChangeListener;
        SnsMethodCalculate.markEndTimeMs("getOnConfigurationChangeListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return aVar;
    }

    public final p getOnProgressListener() {
        SnsMethodCalculate.markStartTimeMs("getOnProgressListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        p pVar = this.onProgressListener;
        SnsMethodCalculate.markEndTimeMs("getOnProgressListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return pVar;
    }

    public kotlinx.coroutines.flow.m2 getRenderFlow() {
        SnsMethodCalculate.markStartTimeMs("getRenderFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        kotlinx.coroutines.flow.m2 onFrameRenderedFlow = adAlphaPlayerView != null ? adAlphaPlayerView.getOnFrameRenderedFlow() : null;
        SnsMethodCalculate.markEndTimeMs("getRenderFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return onFrameRenderedFlow;
    }

    public int getRenderMode() {
        SnsMethodCalculate.markStartTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        int i16 = this.f160942q;
        SnsMethodCalculate.markEndTimeMs("getRenderMode", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return i16;
    }

    public final kotlinx.coroutines.x0 getScope() {
        SnsMethodCalculate.markStartTimeMs("getScope", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlinx.coroutines.x0 x0Var = this.scope;
        SnsMethodCalculate.markEndTimeMs("getScope", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return x0Var;
    }

    public final List<View> getToRemoveViewList() {
        SnsMethodCalculate.markStartTimeMs("getToRemoveViewList", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        List<View> list = this.toRemoveViewList;
        SnsMethodCalculate.markEndTimeMs("getToRemoveViewList", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        return list;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        super.onAttachedToWindow();
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        super.onConfigurationChanged(configuration);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "onConfigurationChanged", null);
        f4.a aVar = this.onConfigurationChangeListener;
        if (aVar != null) {
            aVar.accept(configuration);
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        super.onDetachedFromWindow();
        f4.a aVar = this.detachedListener;
        if (aVar != null) {
            aVar.accept(null);
        }
        this.detachedListener = null;
        this.onConfigurationChangeListener = null;
        this.f160935g = true;
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        if (adAlphaPlayerView != null) {
            SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            kv3.w.e("AdAlphaPlayerView", "pauseAd");
            adAlphaPlayerView.f153702o = false;
            kv3.u uVar = adAlphaPlayerView.f153697g;
            if (uVar != null) {
                ((f0) uVar).b(3);
            }
            try {
                y64.c cVar = adAlphaPlayerView.f153695e;
                if (cVar != null) {
                    ((y64.f0) cVar).pause();
                }
                adAlphaPlayerView.h();
                kv3.v vVar = adAlphaPlayerView.f153694d;
                if (vVar != null) {
                    SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
                    vVar.f294282o = true;
                    SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
                }
            } catch (Throwable th6) {
                kv3.w.c("AdAlphaPlayerView", "pause failed", th6);
            }
            SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "pause", null);
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public void resume() {
        SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        if (adAlphaPlayerView != null) {
            adAlphaPlayerView.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "resume", null);
        SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setCanClickAction(di5.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setCanClickAction", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.canClickAction = aVar;
        SnsMethodCalculate.markEndTimeMs("setCanClickAction", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setCanClickArea(Rect rect) {
        SnsMethodCalculate.markStartTimeMs("setCanClickArea", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.canClickArea = rect;
        SnsMethodCalculate.markEndTimeMs("setCanClickArea", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setDebugOverlayView(View view) {
        SnsMethodCalculate.markStartTimeMs("setDebugOverlayView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.debugOverlayView = view;
        SnsMethodCalculate.markEndTimeMs("setDebugOverlayView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setDetachedListener(f4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setDetachedListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.detachedListener = aVar;
        SnsMethodCalculate.markEndTimeMs("setDetachedListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public void setFrameLayoutAlpha(float f16) {
        SnsMethodCalculate.markStartTimeMs("setFrameLayoutAlpha", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "setFrameLayoutAlpha " + f16, null);
        setAlpha(f16);
        SnsMethodCalculate.markEndTimeMs("setFrameLayoutAlpha", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setGestureDebugInfo(uq3.j0 j0Var) {
        SnsMethodCalculate.markStartTimeMs("setGestureDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlin.jvm.internal.o.g(j0Var, "<set-?>");
        this.gestureDebugInfo = j0Var;
        SnsMethodCalculate.markEndTimeMs("setGestureDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setMPlayerView(AdAlphaPlayerView adAlphaPlayerView) {
        SnsMethodCalculate.markStartTimeMs("setMPlayerView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.mPlayerView = adAlphaPlayerView;
        SnsMethodCalculate.markEndTimeMs("setMPlayerView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setOnConfigurationChangeListener(f4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("setOnConfigurationChangeListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.onConfigurationChangeListener = aVar;
        SnsMethodCalculate.markEndTimeMs("setOnConfigurationChangeListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setOnProgressListener(p pVar) {
        SnsMethodCalculate.markStartTimeMs("setOnProgressListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.onProgressListener = pVar;
        SnsMethodCalculate.markEndTimeMs("setOnProgressListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.w0
    public void setRenderMode(int i16) {
        SnsMethodCalculate.markStartTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.f160942q = i16;
        SnsMethodCalculate.markEndTimeMs("setRenderMode", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setScope(kotlinx.coroutines.x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("setScope", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        this.scope = x0Var;
        SnsMethodCalculate.markEndTimeMs("setScope", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setThumbViewLayoutParams(ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("setThumbViewLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlin.jvm.internal.o.g(layoutParams, "layoutParams");
        ah0.v.V(new c0(this, layoutParams));
        SnsMethodCalculate.markEndTimeMs("setThumbViewLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    public final void setToRemoveViewList(List<View> list) {
        SnsMethodCalculate.markStartTimeMs("setToRemoveViewList", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlin.jvm.internal.o.g(list, "<set-?>");
        this.toRemoveViewList = list;
        SnsMethodCalculate.markEndTimeMs("setToRemoveViewList", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public void start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        if (adAlphaPlayerView != null) {
            adAlphaPlayerView.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "start", null);
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }

    @Override // wz3.x0
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
        kotlinx.coroutines.x0 x0Var = this.scope;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.scope = null;
        AdAlphaPlayerView adAlphaPlayerView = this.mPlayerView;
        if (adAlphaPlayerView != null) {
            adAlphaPlayerView.setPrepared(false);
        }
        ((kotlinx.coroutines.flow.p2) this.f160945t).e(null);
        AdAlphaPlayerView adAlphaPlayerView2 = this.mPlayerView;
        if (adAlphaPlayerView2 != null) {
            adAlphaPlayerView2.g();
        }
        AdAlphaPlayerView adAlphaPlayerView3 = this.mPlayerView;
        if (adAlphaPlayerView3 != null) {
            adAlphaPlayerView3.setOnProgressListener(null);
        }
        this.debugOverlayView = null;
        removeView(this.mPlayerView);
        ph5.h0.A(this.toRemoveViewList, new h0(this));
        this.mPlayerView = null;
        this.canClickArea = null;
        this.canClickAction = null;
        this.f160935g = true;
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
    }
}
