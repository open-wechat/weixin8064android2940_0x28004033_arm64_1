package av;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pv.g3;

/* loaded from: classes7.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9496d;

    /* renamed from: e, reason: collision with root package name */
    public int f9497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9498f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f9499g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(int i16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f9498f = i16;
        this.f9499g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f9498f, this.f9499g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9497e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var2 = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "biz", null);
            Map mapK = ph5.c1.k(new oh5.l("enterScene", new Integer(this.f9498f)));
            this.f9496d = p1Var2;
            this.f9497e = 1;
            if (p1Var2.n("notify_msg_list", mapK, this) == aVar) {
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
            p1Var = (bd0.p1) this.f9496d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.c0.i(new g3(), new pv.z0()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        Context context = this.f9499g;
        this.f9496d = null;
        this.f9497e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
