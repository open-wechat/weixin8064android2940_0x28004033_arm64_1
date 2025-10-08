package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterWeUIDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f231313d;

    /* renamed from: e, reason: collision with root package name */
    public int f231314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterWeUIDemoUI f231315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231315f = repairerFlutterWeUIDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f231315f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231314e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.q qVarMa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
            if (this.f231315f.f != null) {
                return f0Var;
            }
            bd0.p1 p1Var = new bd0.p1(qVarMa, "flutter_magic_brush_demo", null);
            this.f231313d = p1Var;
            this.f231314e = 1;
            if (p1Var.n("/", null, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        s.e.a(bv4.n0.c(j23.z.class));
        throw null;
    }
}
