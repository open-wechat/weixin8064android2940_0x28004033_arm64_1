package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313535d;

    /* renamed from: e */
    public int f313536e;

    /* renamed from: f */
    public final /* synthetic */ b1 f313537f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var, Continuation continuation) {
        super(continuation);
        this.f313537f = b1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdNotifyPlayFlow$$inlined$filter$1$2$1");
        this.f313535d = obj;
        this.f313536e |= Integer.MIN_VALUE;
        Object objEmit = this.f313537f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdNotifyPlayFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
