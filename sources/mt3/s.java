package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f306813d;

    /* renamed from: e */
    public Object f306814e;

    /* renamed from: f */
    public /* synthetic */ Object f306815f;

    /* renamed from: g */
    public final /* synthetic */ t f306816g;

    /* renamed from: h */
    public int f306817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation continuation) {
        super(continuation);
        this.f306816g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdDownloadModelManager$fetchWithInstalledStateAndApply$1");
        this.f306815f = obj;
        this.f306817h |= Integer.MIN_VALUE;
        Object objG = this.f306816g.g(null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdDownloadModelManager$fetchWithInstalledStateAndApply$1");
        return objG;
    }
}
