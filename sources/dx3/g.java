package dx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f216968d;

    /* renamed from: e */
    public final /* synthetic */ h f216969e;

    /* renamed from: f */
    public int f216970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f216969e = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeGetPageOpImpl$getPage$1");
        this.f216968d = obj;
        this.f216970f |= Integer.MIN_VALUE;
        Object objA = this.f216969e.a(0L, 0, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaComposeGetPageOpImpl$getPage$1");
        return objA;
    }
}
