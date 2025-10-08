package ay3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f10338d;

    /* renamed from: e */
    public int f10339e;

    /* renamed from: f */
    public final /* synthetic */ g f10340f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f10340f = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1$2$1");
        this.f10338d = obj;
        this.f10339e |= Integer.MIN_VALUE;
        Object objEmit = this.f10340f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1$2$1");
        return objEmit;
    }
}
