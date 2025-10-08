package ux;

import android.content.Context;
import com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f376552d;

    /* renamed from: e */
    public int f376553e;

    /* renamed from: f */
    public final /* synthetic */ IPCString f376554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(IPCString iPCString, Continuation continuation) {
        super(2, continuation);
        this.f376554f = iPCString;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f376554f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376553e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.q qVarMa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
            LinkedHashMap linkedHashMap = (LinkedHashMap) nx.p.f314980a.d(new JSONObject(this.f376554f.f64406d));
            Object obj2 = linkedHashMap.get("activity_info_base64");
            if (obj2 == null) {
                obj2 = "";
            }
            String string = obj2.toString();
            Object obj3 = linkedHashMap.get("ecsOpenEventId");
            Map mapK = ph5.c1.k(new oh5.l("activity_info", oy0.d.a(string, 0)), new oh5.l("ecsOpenEventId", obj3 != null ? obj3 : ""));
            bd0.p1 p1Var2 = new bd0.p1(qVarMa, "ecs", null);
            p1Var2.f14380f = true;
            this.f376552d = p1Var2;
            this.f376553e = 1;
            if (p1Var2.n("ecs_gift_mpactivity", mapK, this) == aVar) {
                return aVar;
            }
            p1Var = p1Var2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                l lVar = l.f376608a;
                return oh5.f0.f319900a;
            }
            p1Var = (bd0.p1) this.f376552d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.b0.c(new p()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64128o = false;
        flutterPageStyle.f64120d = 1;
        flutterPageStyle.f64121e = -1;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f376552d = null;
        this.f376553e = 2;
        if (p1Var.r(context, flutterPageStyle, EcsGiftFlutterUI.class, null, this) == aVar) {
            return aVar;
        }
        l lVar2 = l.f376608a;
        return oh5.f0.f319900a;
    }
}
