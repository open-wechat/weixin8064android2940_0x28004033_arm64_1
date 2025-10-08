package x04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f419316d;

    /* renamed from: e */
    public Object f419317e;

    /* renamed from: f */
    public /* synthetic */ Object f419318f;

    /* renamed from: g */
    public final /* synthetic */ c f419319g;

    /* renamed from: h */
    public int f419320h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f419319g = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain$startWork$1");
        this.f419318f = obj;
        this.f419320h |= Integer.MIN_VALUE;
        Object objH = c.h(this.f419319g, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain$startWork$1");
        return objH;
    }
}
