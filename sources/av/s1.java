package av;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9478d;

    /* renamed from: e, reason: collision with root package name */
    public int f9479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f9480f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(Context context, Continuation continuation) {
        super(2, continuation);
        this.f9480f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f9480f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9479e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var2 = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "biz", null);
            this.f9478d = p1Var2;
            this.f9479e = 1;
            if (p1Var2.n("conversation_list", null, this) == aVar) {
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
            p1Var = (bd0.p1) this.f9478d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.b0.c(new pv.f()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        Context context = this.f9480f;
        this.f9478d = null;
        this.f9479e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
