package fl3;

import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterWeUIDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f231330d;

    /* renamed from: e, reason: collision with root package name */
    public int f231331e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterWeUIDemoUI f231332f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231332f = repairerFlutterWeUIDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f231332f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        bd0.p1 p1Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231331e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI = this.f231332f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.q qVarMa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
            if (repairerFlutterWeUIDemoUI.f != null) {
                return f0Var;
            }
            bd0.p1 p1Var3 = new bd0.p1(qVarMa, "flutter_demo", null);
            this.f231330d = p1Var3;
            this.f231331e = 1;
            if (p1Var3.n("view_demo_activity", null, this) == aVar) {
                return aVar;
            }
            p1Var = p1Var3;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p1Var2 = (bd0.p1) this.f231330d;
                ResultKt.throwOnFailure(obj);
                repairerFlutterWeUIDemoUI.f = p1Var2;
                p1Var2.b(repairerFlutterWeUIDemoUI);
                return f0Var;
            }
            bd0.p1 p1Var4 = (bd0.p1) this.f231330d;
            ResultKt.throwOnFailure(obj);
            p1Var = p1Var4;
        }
        p1Var.a(ph5.b0.c(new l(repairerFlutterWeUIDemoUI, p1Var)));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = -1;
        RepairerFlutterWeUIDemoUI repairerFlutterWeUIDemoUI2 = this.f231332f;
        this.f231330d = p1Var;
        this.f231331e = 2;
        if (bd0.p1.u(p1Var, repairerFlutterWeUIDemoUI2, flutterPageStyle, null, null, null, this, 28, null) == aVar) {
            return aVar;
        }
        p1Var2 = p1Var;
        repairerFlutterWeUIDemoUI.f = p1Var2;
        p1Var2.b(repairerFlutterWeUIDemoUI);
        return f0Var;
    }
}
