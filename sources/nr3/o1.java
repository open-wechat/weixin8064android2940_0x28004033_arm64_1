package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313780d;

    /* renamed from: e */
    public int f313781e;

    /* renamed from: f */
    public final /* synthetic */ p1 f313782f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f313782f = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$1$2$1");
        this.f313780d = obj;
        this.f313781e |= Integer.MIN_VALUE;
        Object objEmit = this.f313782f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$1$2$1");
        return objEmit;
    }
}
