package g10;

import aw0.t2;
import com.tencent.mm.storage.i8;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f234941d;

    /* renamed from: e */
    public final /* synthetic */ List f234942e;

    /* renamed from: f */
    public final /* synthetic */ i8 f234943f;

    /* renamed from: g */
    public final /* synthetic */ t2 f234944g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(List list, i8 i8Var, t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f234942e = list;
        this.f234943f = i8Var;
        this.f234944g = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f234942e, this.f234943f, this.f234944g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234941d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293216c;
            f0 f0Var = new f0(this.f234942e, this.f234943f, this.f234944g, null);
            this.f234941d = 1;
            if (kotlinx.coroutines.l.g(o0Var, f0Var, this) == aVar) {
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
