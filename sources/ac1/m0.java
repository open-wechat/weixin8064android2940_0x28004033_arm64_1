package ac1;

import com.tencent.mm.plugin.appbrand.page.h7;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f2343d;

    /* renamed from: e */
    public int f2344e;

    /* renamed from: f */
    public final /* synthetic */ h7 f2345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(h7 h7Var, Continuation continuation) {
        super(2, continuation);
        this.f2345f = h7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f2345f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2344e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h7 h7Var = this.f2345f;
            this.f2343d = h7Var;
            this.f2344e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(h7Var.Z0()));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
