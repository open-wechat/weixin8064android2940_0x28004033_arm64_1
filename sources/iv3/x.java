package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x extends vh5.d {

    /* renamed from: d */
    public Object f273080d;

    /* renamed from: e */
    public /* synthetic */ Object f273081e;

    /* renamed from: f */
    public final /* synthetic */ y f273082f;

    /* renamed from: g */
    public int f273083g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Continuation continuation) {
        super(continuation);
        this.f273082f = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$2$1$emit$1");
        this.f273081e = obj;
        this.f273083g |= Integer.MIN_VALUE;
        Object objA = this.f273082f.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$2$1$emit$1");
        return objA;
    }
}
