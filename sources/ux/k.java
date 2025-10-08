package ux;

import android.content.Context;
import com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f376596d;

    /* renamed from: e, reason: collision with root package name */
    public int f376597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f376598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f376599g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Map map, Context context, Continuation continuation) {
        super(2, continuation);
        this.f376598f = map;
        this.f376599g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f376598f, this.f376599g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bd0.p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376597e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var2 = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "ecs", null);
            p1Var2.f14380f = true;
            this.f376596d = p1Var2;
            this.f376597e = 1;
            if (p1Var2.n("give_gift", this.f376598f, this) == aVar) {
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
            p1Var = (bd0.p1) this.f376596d;
            ResultKt.throwOnFailure(obj);
        }
        p1Var.a(ph5.b0.c(new p()));
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        Context context = this.f376599g;
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        this.f376596d = null;
        this.f376597e = 2;
        if (p1Var.r(context, flutterPageStyle, EcsGiftFlutterUI.class, null, this) == aVar) {
            return aVar;
        }
        l lVar2 = l.f376608a;
        return oh5.f0.f319900a;
    }
}
