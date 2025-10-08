package jz3;

import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ TextView f285087d;

    /* renamed from: e */
    public final /* synthetic */ SpannableString f285088e;

    /* renamed from: f */
    public final /* synthetic */ String f285089f;

    /* renamed from: g */
    public final /* synthetic */ nz3.p f285090g;

    /* renamed from: h */
    public final /* synthetic */ r0 f285091h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(TextView textView, SpannableString spannableString, String str, nz3.p pVar, r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f285087d = textView;
        this.f285088e = spannableString;
        this.f285089f = str;
        this.f285090g = pVar;
        this.f285091h = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        q0 q0Var = new q0(this.f285087d, this.f285088e, this.f285089f, this.f285090g, this.f285091h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        return q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = ((Object) this.f285088e) + this.f285089f;
        TextView textView = this.f285087d;
        textView.setText(str);
        r0 r0Var = this.f285091h;
        textView.setOnClickListener(new p0(r0Var));
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.d0(this.f285090g.G0(), true, r0Var.y());
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem$loadCustomItemInfo$2");
        return f0Var;
    }
}
