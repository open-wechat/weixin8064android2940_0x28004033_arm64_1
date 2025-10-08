package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f306659d;

    /* renamed from: e */
    public Object f306660e;

    /* renamed from: f */
    public Object f306661f;

    /* renamed from: g */
    public Object f306662g;

    /* renamed from: h */
    public /* synthetic */ Object f306663h;

    /* renamed from: i */
    public final /* synthetic */ i f306664i;

    /* renamed from: m */
    public int f306665m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, Continuation continuation) {
        super(continuation);
        this.f306664i = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$1");
        this.f306663h = obj;
        this.f306665m |= Integer.MIN_VALUE;
        Object objG = this.f306664i.g(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$1");
        return objG;
    }
}
