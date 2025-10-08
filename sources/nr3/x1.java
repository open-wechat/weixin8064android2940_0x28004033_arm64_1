package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313913d;

    /* renamed from: e */
    public int f313914e;

    /* renamed from: f */
    public final /* synthetic */ y1 f313915f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, Continuation continuation) {
        super(continuation);
        this.f313915f = y1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$3$2$1");
        this.f313913d = obj;
        this.f313914e |= Integer.MIN_VALUE;
        Object objEmit = this.f313915f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$3$2$1");
        return objEmit;
    }
}
