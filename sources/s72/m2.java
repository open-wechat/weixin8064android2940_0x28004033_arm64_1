package s72;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.u36;

/* loaded from: classes2.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353126d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353127e;

    /* renamed from: f */
    public final /* synthetic */ p2 f353128f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353129g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(kotlin.jvm.internal.h0 h0Var, p2 p2Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f353127e = h0Var;
        this.f353128f = p2Var;
        this.f353129g = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f353127e, this.f353128f, this.f353129g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353126d;
        p2 p2Var = this.f353128f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long integer = ((u36) this.f353127e.f292782d) != null ? r8.getInteger(0) : 0L;
            com.tencent.mm.sdk.platformtools.m2.j(p2Var.f353211e, "[onFocusFeedCenter] type(1), delay=" + integer, null);
            this.f353126d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        p2.M3(p2Var, ((Number) this.f353129g.f292782d).intValue());
        return oh5.f0.f319900a;
    }
}
