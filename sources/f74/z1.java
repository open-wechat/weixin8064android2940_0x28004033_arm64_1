package f74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227127e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227128f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f227129g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(String str, String str2, Context context, Continuation continuation) {
        super(2, continuation);
        this.f227127e = str;
        this.f227128f = str2;
        this.f227129g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f227127e, this.f227128f, this.f227129g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227126d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f227126d = 1;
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
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", ah0.v.Y(this.f227127e));
        intent.putExtra("feed_object_nonceId", ah0.v.Y(this.f227128f));
        intent.putExtra("key_reuqest_scene", 35);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.I(this.f227129g, intent, true);
        return f0Var;
    }
}
