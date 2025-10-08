package qq2;

import android.content.Context;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f339032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f339033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f339034f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f339035g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h0 h0Var, Map map, Context context, Continuation continuation) {
        super(2, continuation);
        this.f339033e = h0Var;
        this.f339034f = map;
        this.f339035g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f339033e, this.f339034f, this.f339035g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objKa;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339032d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0 h0Var = this.f339033e;
            String str = h0Var.f339058q;
            Map map = this.f339034f;
            this.f339032d = 1;
            objKa = h0.Ka(h0Var, "watch_later", str, map, null, this, 8, null);
            if (objKa == aVar) {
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
            objKa = obj;
        }
        Context context = this.f339035g;
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        this.f339032d = 2;
        if (p1.u((p1) objKa, context, flutterPageStyle, null, null, null, this, 28, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
