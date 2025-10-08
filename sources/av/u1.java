package av;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.brandservice.ui.flutter.BizPortraitFlutterViewActivity;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pv.f3;
import pv.i3;
import pv.j3;
import yt.e3;

/* loaded from: classes11.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f9485d;

    /* renamed from: e */
    public int f9486e;

    /* renamed from: f */
    public final /* synthetic */ if5.j f9487f;

    /* renamed from: g */
    public final /* synthetic */ Context f9488g;

    /* renamed from: h */
    public final /* synthetic */ e3 f9489h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(if5.j jVar, Context context, e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f9487f = jVar;
        this.f9488g = context;
        this.f9489h = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f9487f, this.f9488g, this.f9489h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9486e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.q qVarMa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            byte[] byteArray = this.f9487f.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            linkedHashMap.put("previewInfo", byteArray);
            bd0.p1 p1Var2 = new bd0.p1(qVarMa, "biz", null);
            this.f9485d = p1Var2;
            this.f9486e = 1;
            if (p1Var2.n("image_previewer", linkedHashMap, this) == aVar) {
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
            p1Var = (bd0.p1) this.f9485d;
            ResultKt.throwOnFailure(obj);
        }
        j3 j3Var = new j3();
        j3Var.f330901e = new t1(this.f9489h);
        p1Var.a(ph5.c0.i(j3Var, new f3(), new i3(), new pv.u0()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(1, -1, null, false, false, false, null, 0, false, false, false, null, 4076, null);
        Context context = this.f9488g;
        this.f9485d = null;
        this.f9486e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : BizPortraitFlutterViewActivity.class, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
