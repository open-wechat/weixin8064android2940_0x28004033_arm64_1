package fl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterHybridNavigatorDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f231505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterHybridNavigatorDemoUI f231506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(RepairerFlutterHybridNavigatorDemoUI repairerFlutterHybridNavigatorDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231506e = repairerFlutterHybridNavigatorDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f231506e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231505d;
        RepairerFlutterHybridNavigatorDemoUI repairerFlutterHybridNavigatorDemoUI = this.f231506e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            repairerFlutterHybridNavigatorDemoUI.f = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), repairerFlutterHybridNavigatorDemoUI.g, null);
            bd0.p1 p1Var = repairerFlutterHybridNavigatorDemoUI.f;
            if (p1Var != null) {
                this.f231505d = 1;
                if (p1Var.n("/", null, this) == aVar) {
                    return aVar;
                }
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
        bd0.p1 p1Var2 = repairerFlutterHybridNavigatorDemoUI.f;
        if (p1Var2 != null) {
            p1Var2.p(new n());
        }
        bd0.p1 p1Var3 = repairerFlutterHybridNavigatorDemoUI.f;
        if (p1Var3 != null) {
            AppCompatActivity context = repairerFlutterHybridNavigatorDemoUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
            this.f231505d = 2;
            if (p1Var3.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
