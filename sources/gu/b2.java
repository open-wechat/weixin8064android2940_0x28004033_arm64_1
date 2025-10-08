package gu;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.ui.brandservice.BrandServiceNotifySettingUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f255870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f255871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f255872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(g2 g2Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f255871e = g2Var;
        this.f255872f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f255871e, this.f255872f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f255870d;
        g2 g2Var = this.f255871e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (g2Var.f255923i == null) {
                g2Var.f255923i = new bd0.p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "brand_service_settings", null);
                bd0.p1 p1Var = g2Var.f255923i;
                if (p1Var != null) {
                    this.f255870d = 1;
                    if (p1Var.n("/", null, this) == aVar) {
                        return aVar;
                    }
                }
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
        bd0.p1 p1Var2 = g2Var.f255923i;
        if (p1Var2 != null) {
            p1Var2.b(g2Var);
        }
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        bd0.p1 p1Var3 = g2Var.f255923i;
        if (p1Var3 != null) {
            Context context = this.f255872f;
            this.f255870d = 2;
            if (p1Var3.r(context, flutterPageStyle, BrandServiceNotifySettingUI.class, null, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
