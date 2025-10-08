package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313756d;

    /* renamed from: e */
    public int f313757e;

    /* renamed from: f */
    public final /* synthetic */ n1 f313758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, Continuation continuation) {
        super(continuation);
        this.f313758f = n1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getBreakFramePAGPlayEndFlow$$inlined$filter$1$2$1");
        this.f313756d = obj;
        this.f313757e |= Integer.MIN_VALUE;
        Object objEmit = this.f313758f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getBreakFramePAGPlayEndFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
