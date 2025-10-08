package dx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f216972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f216973e;

    /* renamed from: f, reason: collision with root package name */
    public int f216974f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f216973e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$snsWithTaOpRequest$1");
        this.f216972d = obj;
        this.f216974f |= Integer.MIN_VALUE;
        Object objT = this.f216973e.t(null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeOp$snsWithTaOpRequest$1");
        return objT;
    }
}
