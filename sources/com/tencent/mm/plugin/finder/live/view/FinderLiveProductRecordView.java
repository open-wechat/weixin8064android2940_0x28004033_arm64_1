package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import wq4.cu1;
import wq4.du1;
import wq4.is5;
import wq4.j15;
import wq4.ms0;
import wq4.wt1;
import wq4.zk2;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\b5\u00106B#\b\u0016\u0012\u0006\u00102\u001a\u000201\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\b5\u00109R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR0\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR#\u0010\"\u001a\n \u001f*\u0004\u0018\u00010\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R#\u0010'\u001a\n \u001f*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010&R#\u0010*\u001a\n \u001f*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010&R#\u0010-\u001a\n \u001f*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010&R#\u00100\u001a\n \u001f*\u0004\u0018\u00010#0#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010&\u00a8\u0006:"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordView;", "Landroid/widget/FrameLayout;", "Landroid/view/ViewGroup;", "e", "Loh5/g;", "getRoot", "()Landroid/view/ViewGroup;", "root", "", "g", "getDURATION_MAX", "()J", "DURATION_MAX", "Lkotlin/Function1;", "Lzd2/y6;", "Loh5/f0;", "i", "Ldi5/l;", "getNotifyRecordBtnCallBack", "()Ldi5/l;", "setNotifyRecordBtnCallBack", "(Ldi5/l;)V", "notifyRecordBtnCallBack", "Lkotlinx/coroutines/q2;", "m", "Lkotlinx/coroutines/q2;", "getCountdownJob", "()Lkotlinx/coroutines/q2;", "setCountdownJob", "(Lkotlinx/coroutines/q2;)V", "countdownJob", "kotlin.jvm.PlatformType", "n", "getRecordLaunchView", "recordLaunchView", "Landroid/view/View;", "o", "getAutoRecordingView", "()Landroid/view/View;", "autoRecordingView", "p", "getManualRecordingView", "manualRecordingView", "q", "getRecordFinishView", "recordFinishView", "r", "getRecordGeneratingView", "recordGeneratingView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveProductRecordView extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f109700s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f109701d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g root;

    /* renamed from: f, reason: collision with root package name */
    public Context f109703f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g DURATION_MAX;

    /* renamed from: h, reason: collision with root package name */
    public zd2.y6 f109705h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.l notifyRecordBtnCallBack;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public kotlinx.coroutines.q2 countdownJob;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final oh5.g recordLaunchView;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final oh5.g autoRecordingView;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final oh5.g manualRecordingView;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final oh5.g recordFinishView;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final oh5.g recordGeneratingView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveProductRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109701d = "FinderLiveProductRecordView";
        this.root = oh5.h.a(new ba(this));
        this.DURATION_MAX = oh5.h.a(j9.f110052d);
        this.recordLaunchView = oh5.h.a(new aa(this));
        this.autoRecordingView = oh5.h.a(new k9(this));
        this.manualRecordingView = oh5.h.a(new n9(this));
        this.recordFinishView = oh5.h.a(new t9(this));
        this.recordGeneratingView = oh5.h.a(new u9(this));
        this.f109703f = context;
    }

    public static final void c(FinderLiveProductRecordView finderLiveProductRecordView, int i16, zd2.y6 y6Var, di5.p pVar) {
        com.tencent.mm.protobuf.g gVarA;
        String str;
        finderLiveProductRecordView.getClass();
        long j16 = y6Var.f444356d;
        is5 is5Var = new is5();
        is5Var.set(0, Long.valueOf(j16));
        is5Var.set(1, Integer.valueOf(y6Var.f444355c));
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveProductRecordView.f109701d, "[modRecordCgi], cmdid:" + i16 + ", productId:" + j16, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ms0 ms0Var = new ms0();
        switch (i16) {
            case 105:
                cu1 cu1Var = new cu1();
                cu1Var.set(1, is5Var);
                gVarA = j42.b.a(cu1Var);
                break;
            case 106:
                du1 du1Var = new du1();
                du1Var.set(1, is5Var);
                gVarA = j42.b.a(du1Var);
                break;
            case 107:
                wt1 wt1Var = new wt1();
                wt1Var.set(3, is5Var);
                gVarA = j42.b.a(wt1Var);
                break;
            default:
                gVarA = null;
                break;
        }
        ms0Var.set(1, gVarA);
        ms0Var.set(0, Integer.valueOf(i16));
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null) {
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new p9(h0Var, finderLiveProductRecordView, null), 2, null);
            qb2.dd ddVarK = ncVar.k(x0Var.f443727d);
            if (ddVarK != null) {
                Context context = finderLiveProductRecordView.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context;
                long j17 = x0Var.f444317q.getLong(0);
                long j18 = x0Var.f444313m;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var == null || (str = v0Var.f444185n) == null) {
                    str = "";
                }
                ((qb2.e4) ddVarK).W(mMActivity, j17, j18, str, ms0Var, new o9(q2VarD, h0Var, pVar, j16, finderLiveProductRecordView, i16));
            }
        }
    }

    public static final void d(FinderLiveProductRecordView finderLiveProductRecordView, zd2.y6 y6Var, int i16) {
        finderLiveProductRecordView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveProductRecordView.f109701d, "[notifyRecordChange] id: " + y6Var.f444356d + ", status:" + i16, null);
        j15 j15Var = y6Var.f444357e;
        if (j15Var != null) {
            j15Var.set(5, Integer.valueOf(i16));
        }
        di5.l lVar = finderLiveProductRecordView.notifyRecordBtnCallBack;
        if (lVar != null) {
            lVar.invoke(y6Var);
        }
    }

    public static final void e(FinderLiveProductRecordView finderLiveProductRecordView, int i16) {
        Toast toastMakeText = tw4.u7.makeText(finderLiveProductRecordView.getContext(), finderLiveProductRecordView.getContext().getString(i16), 0);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    private final View getAutoRecordingView() {
        return (View) this.autoRecordingView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getDURATION_MAX() {
        return ((Number) this.DURATION_MAX.getValue()).longValue();
    }

    private final View getManualRecordingView() {
        return (View) this.manualRecordingView.getValue();
    }

    private final View getRecordFinishView() {
        return (View) this.recordFinishView.getValue();
    }

    private final View getRecordGeneratingView() {
        return (View) this.recordGeneratingView.getValue();
    }

    private final ViewGroup getRecordLaunchView() {
        return (ViewGroup) this.recordLaunchView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewGroup getRoot() {
        Object value = this.root.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final void f() {
        Boolean boolValueOf;
        zk2 zk2Var;
        zd2.c6 c6Var = (zd2.c6) qb2.nc.f334681a.i(zd2.c6.class);
        if (c6Var == null || (zk2Var = c6Var.D) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(zk2Var.getInteger(1) == 1 && zk2Var.getInteger(0) == 1);
        }
        ViewGroup recordLaunchView = getRecordLaunchView();
        Boolean bool = Boolean.TRUE;
        recordLaunchView.setVisibility(kotlin.jvm.internal.o.b(boolValueOf, bool) ? 0 : 8);
        setVisibility(kotlin.jvm.internal.o.b(boolValueOf, bool) ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x020b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(zd2.y6 r22) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveProductRecordView.g(zd2.y6):void");
    }

    public final kotlinx.coroutines.q2 getCountdownJob() {
        return this.countdownJob;
    }

    public final di5.l getNotifyRecordBtnCallBack() {
        return this.notifyRecordBtnCallBack;
    }

    public final void setCountdownJob(kotlinx.coroutines.q2 q2Var) {
        this.countdownJob = q2Var;
    }

    public final void setNotifyRecordBtnCallBack(di5.l lVar) {
        this.notifyRecordBtnCallBack = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveProductRecordView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109701d = "FinderLiveProductRecordView";
        this.root = oh5.h.a(new ba(this));
        this.DURATION_MAX = oh5.h.a(j9.f110052d);
        this.recordLaunchView = oh5.h.a(new aa(this));
        this.autoRecordingView = oh5.h.a(new k9(this));
        this.manualRecordingView = oh5.h.a(new n9(this));
        this.recordFinishView = oh5.h.a(new t9(this));
        this.recordGeneratingView = oh5.h.a(new u9(this));
        this.f109703f = context;
    }
}
