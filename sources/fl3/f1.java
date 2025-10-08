package fl3;

import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterEmojiBridgeUI;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f231354d;

    /* renamed from: e, reason: collision with root package name */
    public int f231355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterEmojiBridgeUI f231356f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI, Continuation continuation) {
        super(2, continuation);
        this.f231356f = repairerFlutterEmojiBridgeUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f231356f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231355e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var2 = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "flutter_emoji", null);
            Map map = this.f231356f.e;
            this.f231354d = p1Var2;
            this.f231355e = 1;
            if (p1Var2.n("/", map, this) == aVar) {
                return aVar;
            }
            p1Var = p1Var2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            p1Var = (bd0.p1) this.f231354d;
            ResultKt.throwOnFailure(obj);
        }
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI = this.f231356f;
        this.f231354d = null;
        this.f231355e = 2;
        if (bd0.p1.u(p1Var, repairerFlutterEmojiBridgeUI, flutterPageStyle, null, null, null, this, 28, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
