package h82;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f259889d;

    /* renamed from: e */
    public final /* synthetic */ boolean f259890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f259890e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f259890e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259889d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x xVar = x.f259883a;
            List list = a0.f259812c;
            this.f259889d = 1;
            if (xVar.i(list, this.f259890e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
