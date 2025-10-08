package ha4;

import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.d46;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f260350e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, Continuation continuation) {
        super(2, continuation);
        this.f260350e = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f260350e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260349d;
        u uVar = this.f260350e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f260349d = 1;
            obj = u.b(uVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        d46 d46Var = (d46) obj;
        if (d46Var != null) {
            if (d46Var.f397098d) {
                uVar.i("has_unknow_character");
            } else {
                w6.h(uVar.e());
                w6.f(uVar.e());
                this.f260349d = 2;
                if (u.a(uVar, d46Var, this) == aVar) {
                    return aVar;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
