package wk4;

import android.content.Context;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f393227d;

    /* renamed from: e, reason: collision with root package name */
    public int f393228e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q53.k f393229f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f393230g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f393231h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q53.k kVar, Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f393229f = kVar;
        this.f393230g = context;
        this.f393231h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f393229f, this.f393230g, this.f393231h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393228e;
        try {
        } catch (Exception e16) {
            vc5.g.a("MicroMsg.ExtDeviceService", "open unlock page failed for uuid: " + this.f393231h + ", error: " + e16.getMessage());
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var2 = new p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "ext_device", null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            byte[] byteArray = this.f393229f.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            linkedHashMap.put("deviceInfo", byteArray);
            this.f393227d = p1Var2;
            this.f393228e = 1;
            if (p1Var2.n("unlockDevice", linkedHashMap, this) == aVar) {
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
            p1Var = (p1) this.f393227d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.b0.c(new g()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = 1;
        Context context = this.f393230g;
        kotlin.jvm.internal.o.f(context, "$context");
        this.f393227d = null;
        this.f393228e = 2;
        if (p1.u(p1Var, context, flutterPageStyle, null, null, null, this, 28, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
