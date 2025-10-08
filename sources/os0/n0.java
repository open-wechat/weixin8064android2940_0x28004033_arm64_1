package os0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class n0 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f321972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f321973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f321974f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, l7 l7Var, Continuation continuation) {
        super(1, continuation);
        this.f321973e = str;
        this.f321974f = l7Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new n0(this.f321973e, this.f321974f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((n0) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321972d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "buildTemplate: start play " + this.f321973e, null);
            l7 l7Var = this.f321974f;
            this.f321972d = 1;
            if (l7.p(l7Var, null, null, this, 3, null) == aVar) {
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
