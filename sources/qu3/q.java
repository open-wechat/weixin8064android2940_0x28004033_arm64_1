package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f340363d;

    /* renamed from: e */
    public Object f340364e;

    /* renamed from: f */
    public /* synthetic */ Object f340365f;

    /* renamed from: g */
    public final /* synthetic */ r f340366g;

    /* renamed from: h */
    public int f340367h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(continuation);
        this.f340366g = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$setImageBitmap$1");
        this.f340365f = obj;
        this.f340367h |= Integer.MIN_VALUE;
        Object objE = this.f340366g.e(null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$setImageBitmap$1");
        return objE;
    }
}
