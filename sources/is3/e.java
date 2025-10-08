package is3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f272350d;

    /* renamed from: e */
    public /* synthetic */ Object f272351e;

    /* renamed from: f */
    public final /* synthetic */ f f272352f;

    /* renamed from: g */
    public int f272353g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(continuation);
        this.f272352f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$1");
        this.f272351e = obj;
        this.f272353g |= Integer.MIN_VALUE;
        Object objB = this.f272352f.b(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$1");
        return objB;
    }
}
