package f74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f226960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f226961f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f226962g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f226963h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Context context, String str, String str2, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f226960e = context;
        this.f226961f = str;
        this.f226962g = str2;
        this.f226963h = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f226960e, this.f226961f, this.f226962g, this.f226963h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226959d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f226959d = 1;
                ((TingFlutterActivity) aVar2).S6(this);
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oq4.l.j(this.f226960e, this.f226961f, this.f226962g, this.f226963h, null);
        return f0Var;
    }
}
