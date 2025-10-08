package ke2;

import com.tencent.mm.plugin.finder.live.widget.bv;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import od2.d7;
import wq4.tp1;
import wq4.y36;

/* loaded from: classes9.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288831d;

    /* renamed from: e */
    public /* synthetic */ Object f288832e;

    /* renamed from: f */
    public final /* synthetic */ k72.r0 f288833f;

    /* renamed from: g */
    public final /* synthetic */ d0 f288834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k72.r0 r0Var, d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f288833f = r0Var;
        this.f288834g = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a0 a0Var = new a0(this.f288833f, this.f288834g, continuation);
        a0Var.f288832e = obj;
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((com.tencent.mm.protobuf.g) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288831d;
        d0 d0Var = this.f288834g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) this.f288832e;
            Integer num = new Integer(d0Var.f288854q.f409145d);
            y36 y36Var = d0Var.f288852o;
            Integer num2 = y36Var != null ? new Integer(y36Var.f414877d) : null;
            this.f288831d = 1;
            obj = this.f288833f.U3(num, num2, gVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tp1 tp1Var = (tp1) obj;
        d7 d7Var = d0Var.f288846f;
        if (d7Var == null) {
            kotlin.jvm.internal.o.o("rvAdapter");
            throw null;
        }
        List list = tp1Var != null ? tp1Var.f410911d : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        d7Var.A(list, "");
        bv bvVar = d0Var.f288849i;
        if (bvVar != null) {
            bvVar.d();
        }
        return new oh5.l(tp1Var != null ? tp1Var.f410912e : null, new Integer(tp1Var != null ? tp1Var.f410913f : 0));
    }
}
