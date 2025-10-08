package pk0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f327922e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f327922e = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f327922e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327921d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f327921d = 1;
            if (j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c0 c0Var = this.f327922e;
        if (!c0Var.M) {
            m2.j(c0Var.f327863y, "initBiz timeout, destroy biz", null);
            c0Var.I();
        }
        return oh5.f0.f319900a;
    }
}
