package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f340258d;

    /* renamed from: e */
    public int f340259e;

    /* renamed from: f */
    public final /* synthetic */ d0 f340260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f340260f = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3$invokeSuspend$$inlined$map$1$2$1");
        this.f340258d = obj;
        this.f340259e |= Integer.MIN_VALUE;
        Object objEmit = this.f340260f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper$getSightDownloadFlow$3$invokeSuspend$$inlined$map$1$2$1");
        return objEmit;
    }
}
