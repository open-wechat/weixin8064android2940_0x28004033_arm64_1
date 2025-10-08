package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375321e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, Continuation continuation) {
        super(2, continuation);
        this.f375321e = maasFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f375321e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f375320d;
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375321e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f375320d = 1;
            if (MaasFakeVideoPlayUIC.B3(maasFakeVideoPlayUIC, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MaasFakeVideoPlayUIC.C3(maasFakeVideoPlayUIC, !(!maasFakeVideoPlayUIC.f65720o ? maasFakeVideoPlayUIC.I3() : false));
        return oh5.f0.f319900a;
    }
}
