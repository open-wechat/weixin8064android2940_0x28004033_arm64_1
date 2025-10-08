package a60;

import a10.s0;
import android.content.Context;
import b10.y;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.b0;
import ra3.n;
import ra3.o;
import vh5.l;

/* loaded from: classes7.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public Object f1361d;

    /* renamed from: e */
    public int f1362e;

    /* renamed from: f */
    public final /* synthetic */ Context f1363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, Continuation continuation) {
        super(2, continuation);
        this.f1363f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f1363f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1362e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var2 = new p1(((s0) ((y) n0.c(y.class))).ma(), "music_chat", b0.c(new o()));
            this.f1361d = p1Var2;
            this.f1362e = 1;
            if (p1Var2.n("/", null, this) == aVar) {
                return aVar;
            }
            p1Var = p1Var2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            p1Var = (p1) this.f1361d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(b0.c(new n()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64128o = false;
        flutterPageStyle.f64120d = 1;
        flutterPageStyle.f64121e = -1;
        Context context = this.f1363f;
        this.f1361d = null;
        this.f1362e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
