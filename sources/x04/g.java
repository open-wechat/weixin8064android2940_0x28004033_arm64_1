package x04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f419327d;

    /* renamed from: e */
    public Object f419328e;

    /* renamed from: f */
    public /* synthetic */ Object f419329f;

    /* renamed from: g */
    public final /* synthetic */ h f419330g;

    /* renamed from: h */
    public int f419331h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f419330g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoRemuxChain$doWorkImpl$1");
        this.f419329f = obj;
        this.f419331h |= Integer.MIN_VALUE;
        Object objA = this.f419330g.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.SnsPublishLivePhotoRemuxChain$doWorkImpl$1");
        return objA;
    }
}
