package ke2;

import com.tencent.mm.plugin.finder.live.widget.bv;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import od2.d7;
import wq4.ar1;
import wq4.oq1;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288880d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f288881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f288882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f288882f = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f288882f, continuation);
        lVar.f288881e = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((com.tencent.mm.protobuf.g) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ar1 ar1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288880d;
        x xVar = this.f288882f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) this.f288881e;
            ar1 ar1Var2 = xVar.f288943v;
            if (ar1Var2 == null) {
                return new oh5.l(null, new Integer(0));
            }
            k72.r0 r0Var = xVar.f288930f;
            String real_key = ar1Var2.f395030g;
            kotlin.jvm.internal.o.f(real_key, "real_key");
            this.f288881e = ar1Var2;
            this.f288880d = 1;
            obj = r0Var.d4(real_key, gVar, this);
            if (obj == aVar) {
                return aVar;
            }
            ar1Var = ar1Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ar1Var = (ar1) this.f288881e;
            ResultKt.throwOnFailure(obj);
        }
        oq1 oq1Var = (oq1) obj;
        d7 d7Var = xVar.f288937p;
        List list = oq1Var != null ? oq1Var.f406730d : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        String real_key2 = ar1Var.f395030g;
        kotlin.jvm.internal.o.f(real_key2, "real_key");
        d7Var.A(list, real_key2);
        bv bvVar = xVar.f288940s;
        if (bvVar != null) {
            bvVar.d();
        }
        return new oh5.l(oq1Var != null ? oq1Var.f406731e : null, new Integer(oq1Var != null ? oq1Var.f406732f : 0));
    }
}
