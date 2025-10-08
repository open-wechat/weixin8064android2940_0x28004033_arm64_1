package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nk f430313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430314f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(nk nkVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f430313e = nkVar;
        this.f430314f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bk(this.f430313e, this.f430314f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430312d;
        nk nkVar = this.f430313e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = nkVar.A;
            this.f430312d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = nkVar.f431342p;
        StringBuilder sb6 = new StringBuilder();
        String str2 = this.f430314f;
        sb6.append(str2);
        sb6.append(" dismiss after like, delay = ");
        sb6.append(nkVar.A);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        nkVar.a4(str2 + "-dismissAfterLikeJob", false);
        return oh5.f0.f319900a;
    }
}
