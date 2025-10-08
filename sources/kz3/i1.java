package kz3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.m7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f294723d;

    /* renamed from: e */
    public final /* synthetic */ l1 f294724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Context context, l1 l1Var) {
        super(0);
        this.f294723d = context;
        this.f294724e = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openIMUnlikeHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openIMUnlikeHelper$2");
        Context context = this.f294723d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View decorView = ((Activity) context).getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        SnsMethodCalculate.markStartTimeMs("access$getOpenimTagUnlikeClickListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        l1 l1Var = this.f294724e;
        l1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getOpenimTagUnlikeClickListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        View.OnClickListener onClickListener = (View.OnClickListener) ((oh5.n) l1Var.f294733f).getValue();
        SnsMethodCalculate.markEndTimeMs("getOpenimTagUnlikeClickListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        SnsMethodCalculate.markEndTimeMs("access$getOpenimTagUnlikeClickListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        m7 m7Var = new m7(context, onClickListener, (FrameLayout) decorView, (View) null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openIMUnlikeHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openIMUnlikeHelper$2");
        return m7Var;
    }
}
