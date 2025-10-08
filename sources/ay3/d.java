package ay3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.q;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import pw3.x0;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f10335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, long j16, Continuation continuation) {
        super(3, continuation);
        this.f10335d = mVar;
        this.f10336e = j16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        d dVar = new d(this.f10335d, this.f10336e, (Continuation) obj3);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m mVar = this.f10335d;
        String strA3 = m.A3(mVar);
        StringBuilder sb6 = new StringBuilder("onCompletion:");
        long j16 = this.f10336e;
        sb6.append(x0.t0(j16));
        m2.j(strA3, sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$getRequestSet$p", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        HashSet hashSet = mVar.f10357f;
        SnsMethodCalculate.markEndTimeMs("access$getRequestSet$p", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
        hashSet.remove(new Long(j16));
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$5");
        return f0Var;
    }
}
