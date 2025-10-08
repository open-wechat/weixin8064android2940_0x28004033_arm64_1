package s85;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f353995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f353996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f353997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f353998h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(di5.l lVar, Context context, FlutterPageStyle flutterPageStyle, s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f353995e = lVar;
        this.f353996f = context;
        this.f353997g = flutterPageStyle;
        this.f353998h = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f353995e, this.f353996f, this.f353997g, this.f353998h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353994d;
        di5.l lVar = this.f353995e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent2 = s1.f353990o;
            if (intent2 != null) {
                lVar.invoke(intent2);
                return oh5.f0.f319900a;
            }
            if (s1.f353985g == null) {
                bd0.q qVarMa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
                if (s1.f353986h == null) {
                    s1.f353986h = new q0();
                }
                q0 q0Var = s1.f353986h;
                kotlin.jvm.internal.o.d(q0Var);
                bd0.p1 p1Var = new bd0.p1(qVarMa, "voipmp", ph5.b0.c(q0Var));
                p1Var.a(((ed0.i) ((ed0.k) bv4.n0.c(ed0.k.class))).aa());
                p1Var.a(((hr2.e) ((ir2.g) bv4.n0.c(ir2.g.class))).da());
                p1Var.b(this.f353998h);
                s1.f353985g = p1Var;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                this.f353994d = 1;
                if (p1Var.n("/", linkedHashMap, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                intent = (Intent) obj;
                lVar.invoke(intent);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        bd0.p1 p1Var2 = s1.f353985g;
        if (p1Var2 == null) {
            intent = null;
            lVar.invoke(intent);
            return oh5.f0.f319900a;
        }
        Context context = this.f353996f;
        FlutterPageStyle flutterPageStyle = this.f353997g;
        this.f353994d = 2;
        obj = bd0.p1.m(p1Var2, context, flutterPageStyle, VideoActivity.class, null, null, this, 24, null);
        if (obj == aVar) {
            return aVar;
        }
        intent = (Intent) obj;
        lVar.invoke(intent);
        return oh5.f0.f319900a;
    }
}
