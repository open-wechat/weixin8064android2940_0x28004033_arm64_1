package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313538d;

    /* renamed from: e */
    public int f313539e;

    /* renamed from: f */
    public final /* synthetic */ b2 f313540f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f313540f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$4$2$1");
        this.f313538d = obj;
        this.f313539e |= Integer.MIN_VALUE;
        Object objEmit = this.f313540f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$4$2$1");
        return objEmit;
    }
}
