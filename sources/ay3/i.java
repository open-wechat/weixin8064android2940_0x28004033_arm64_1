package ay3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f10345d;

    /* renamed from: e */
    public int f10346e;

    /* renamed from: f */
    public final /* synthetic */ j f10347f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f10347f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$map$1$2$1");
        this.f10345d = obj;
        this.f10346e |= Integer.MIN_VALUE;
        Object objEmit = this.f10347f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$map$1$2$1");
        return objEmit;
    }
}
