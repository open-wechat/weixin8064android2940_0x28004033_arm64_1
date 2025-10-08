package pq3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f330130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f330131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f330132f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f330133g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f330134h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(com.tencent.mm.ui.widget.dialog.r3 r3Var, Context context, c5 c5Var, View view, SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f330130d = r3Var;
        this.f330131e = context;
        this.f330132f = c5Var;
        this.f330133g = view;
        this.f330134h = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        y4 y4Var = new y4(this.f330130d, this.f330131e, this.f330132f, this.f330133g, this.f330134h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        return y4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        y4 y4Var = (y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y4Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f330130d.dismiss();
        Context context = this.f330131e;
        u7.e(context, context.getString(R.string.jey), R.raw.sns_icons_filled_top_off);
        SnsMethodCalculate.markStartTimeMs("access$doScaleGoneAni", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        this.f330132f.getClass();
        SnsMethodCalculate.markStartTimeMs("doScaleGoneAni", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        View view = this.f330133g;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new b5(view));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("doScaleGoneAni", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        SnsMethodCalculate.markEndTimeMs("access$doScaleGoneAni", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        gx3.x0 x0Var = gx3.x0.f256933a;
        SnsMethodCalculate.markStartTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarActionReporter", "setEntranceType >> 3", null);
        gx3.x0.f256934b = 3;
        SnsMethodCalculate.markEndTimeMs("setEntranceType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        x0Var.a(2, 4, this.f330134h);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$1");
        return f0Var;
    }
}
