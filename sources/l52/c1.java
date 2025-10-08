package l52;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f295865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FinderObject finderObject, Continuation continuation) {
        super(2, continuation);
        this.f295865e = finderObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f295865e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f295864d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            we2.u0 u0Var = we2.u0.f391426a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderObject finderObject = this.f295865e;
            long id6 = finderObject.getId();
            String sessionBuffer = finderObject.getSessionBuffer();
            a1 a1Var = new a1(finderObject, null);
            b1 b1Var = new b1(null);
            this.f295864d = 1;
            if (u0Var.o(context, id6, sessionBuffer, true, null, a1Var, b1Var, this) == aVar) {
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
