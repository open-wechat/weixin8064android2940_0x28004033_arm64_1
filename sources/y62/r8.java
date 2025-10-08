package y62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.j91;

/* loaded from: classes3.dex */
public final class r8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f431616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(b9 b9Var, Continuation continuation) {
        super(2, continuation);
        this.f431616e = b9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r8(this.f431616e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431615d;
        b9 b9Var = this.f431616e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j91 j91Var = b9Var.f430284n;
            int integer = j91Var != null ? j91Var.getInteger(5) : 3;
            this.f431615d = 1;
            if (kotlinx.coroutines.j1.b(integer * 1000, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LIVE_AI_ASSISTANT_INFO_SHOWN_BOOLEAN_SYNC;
        if (!r2VarD.o(y2Var, false)) {
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            Boolean bool = Boolean.TRUE;
            r2VarD2.x(y2Var, bool);
            j91 j91Var2 = new j91();
            j91Var2.set(0, String.valueOf(System.currentTimeMillis()));
            j91Var2.set(1, Long.valueOf(System.currentTimeMillis()));
            j91Var2.set(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nh7));
            j91Var2.set(6, bool);
            j91Var2.set(5, 12);
            b9Var.f430284n = j91Var2;
            b9Var.T3();
            b9.S3(b9Var, true, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
