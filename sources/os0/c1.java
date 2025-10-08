package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321821e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f321822f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f321823g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MaasSdkUIC maasSdkUIC, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f321821e = maasSdkUIC;
        this.f321822f = z16;
        this.f321823g = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f321821e, this.f321822f, this.f321823g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321820d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f321820d = 1;
            if (this.f321821e.g4(this.f321822f, this.f321823g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
