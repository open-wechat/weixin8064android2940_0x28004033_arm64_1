package pq3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class z4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f330140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f330141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(com.tencent.mm.ui.widget.dialog.r3 r3Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f330140d = r3Var;
        this.f330141e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        z4 z4Var = new z4(this.f330140d, this.f330141e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        return z4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        z4 z4Var = (z4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z4Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f330140d.dismiss();
        Context context = this.f330141e;
        String string = context.getString(R.string.f49005jf0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        u7.g(context, string);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1$2");
        return f0Var;
    }
}
