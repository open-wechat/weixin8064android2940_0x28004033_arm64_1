package wr0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f416731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f416732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f416733f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f416734g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, String str, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f416732e = nVar;
        this.f416733f = str;
        this.f416734g = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f416732e, this.f416733f, this.f416734g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f416731d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                n nVar = this.f416732e;
                String str = this.f416733f;
                d dVar = this.f416734g;
                this.f416731d = 1;
                objM311constructorimpl = nVar.e(str, dVar, this);
                if (objM311constructorimpl == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM311constructorimpl = ((Result) obj).getValue();
            }
        } catch (Exception e16) {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(e16));
        }
        return Result.m310boximpl(objM311constructorimpl);
    }
}
