package od0;

import a10.s0;
import android.content.Context;
import b10.y;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.b0;
import vh5.l;

/* loaded from: classes7.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317954d;

    /* renamed from: e, reason: collision with root package name */
    public int f317955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f317956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f317957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f317956f = str;
        this.f317957g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f317956f, this.f317957g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317955e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("[startRouteActivityNew] entryPoint\uff1a ");
            String str = this.f317956f;
            sb6.append(str);
            m2.j("MicroMsg.KindaFlutterEngine", sb6.toString(), null);
            p1 p1Var2 = new p1(((s0) ((y) n0.c(y.class))).ma(), str, null);
            this.f317954d = p1Var2;
            this.f317955e = 1;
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
            p1Var = (p1) this.f317954d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(b0.c(new b()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        Context context = this.f317957g;
        this.f317954d = null;
        this.f317955e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
