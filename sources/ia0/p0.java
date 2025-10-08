package ia0;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.textstatus.ui.FlutterTextStatusTransparentActivity;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f268654d;

    /* renamed from: e */
    public final /* synthetic */ r0 f268655e;

    /* renamed from: f */
    public final /* synthetic */ String f268656f;

    /* renamed from: g */
    public final /* synthetic */ Map f268657g;

    /* renamed from: h */
    public final /* synthetic */ String f268658h;

    /* renamed from: i */
    public final /* synthetic */ Context f268659i;

    /* renamed from: m */
    public final /* synthetic */ FlutterPageStyle f268660m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, String str, Map map, String str2, Context context, FlutterPageStyle flutterPageStyle, Continuation continuation) {
        super(2, continuation);
        this.f268655e = r0Var;
        this.f268656f = str;
        this.f268657g = map;
        this.f268658h = str2;
        this.f268659i = context;
        this.f268660m = flutterPageStyle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f268655e, this.f268656f, this.f268657g, this.f268658h, this.f268659i, this.f268660m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws ClassNotFoundException {
        Class cls;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268654d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f268654d = 1;
            obj = this.f268655e.aa(this.f268656f, this.f268657g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        bd0.p1 p1Var = (bd0.p1) obj;
        String str = this.f268658h;
        if (wk5.n0.K(str)) {
            int i17 = FlutterTextStatusTransparentActivity.f163498v;
            cls = FlutterTextStatusTransparentActivity.class;
        } else {
            cls = Class.forName(str);
        }
        Context context = this.f268659i;
        FlutterPageStyle flutterPageStyle = this.f268660m;
        this.f268654d = 2;
        if (bd0.p1.u(p1Var, context, flutterPageStyle, cls, null, null, this, 24, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
