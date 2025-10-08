package wk4;

import android.content.Context;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f393210d;

    /* renamed from: e, reason: collision with root package name */
    public int f393211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f393212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f393213g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(List list, Context context, Continuation continuation) {
        super(2, continuation);
        this.f393212f = list;
        this.f393213g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f393212f, this.f393213g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393211e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var2 = new p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "ext_device", null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("deviceInfos", this.f393212f);
            this.f393210d = p1Var2;
            this.f393211e = 1;
            if (p1Var2.n("loggedDevice", linkedHashMap, this) == aVar) {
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
            p1Var = (p1) this.f393210d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.b0.c(new g()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = 1;
        Context context = this.f393213g;
        this.f393210d = null;
        this.f393211e = 2;
        if (p1.u(p1Var, context, flutterPageStyle, null, null, null, this, 28, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
