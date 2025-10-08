package rv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f350189d;

    /* renamed from: e */
    public final /* synthetic */ Context f350190e;

    /* renamed from: f */
    public final /* synthetic */ f0 f350191f;

    /* renamed from: g */
    public final /* synthetic */ int f350192g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, f0 f0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f350190e = context;
        this.f350191f = f0Var;
        this.f350192g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        q qVar = new q(this.f350190e, this.f350191f, this.f350192g, continuation);
        qVar.f350189d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        q qVar = (q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) this.f350189d, null, null, new p(this.f350190e, this.f350191f, this.f350192g, null), 3, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$initHeadImageView$1");
        return f0Var;
    }
}
