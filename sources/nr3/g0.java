package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313642d;

    /* renamed from: e */
    public int f313643e;

    /* renamed from: f */
    public final /* synthetic */ h0 f313644f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f313644f = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdBreakFramePAGPlayEndFlow$$inlined$map$1$2$1");
        this.f313642d = obj;
        this.f313643e |= Integer.MIN_VALUE;
        Object objEmit = this.f313644f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdBreakFramePAGPlayEndFlow$$inlined$map$1$2$1");
        return objEmit;
    }
}
