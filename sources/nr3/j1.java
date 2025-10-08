package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313697d;

    /* renamed from: e */
    public int f313698e;

    /* renamed from: f */
    public final /* synthetic */ k1 f313699f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k1 k1Var, Continuation continuation) {
        super(continuation);
        this.f313699f = k1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnlikeFlow$$inlined$filter$1$2$1");
        this.f313697d = obj;
        this.f313698e |= Integer.MIN_VALUE;
        Object objEmit = this.f313699f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnlikeFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
