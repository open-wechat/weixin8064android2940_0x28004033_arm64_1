package f74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.pigeon.ting.TingFinderContactInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f226589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TingFinderContactInfo f226590f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Context context, TingFinderContactInfo tingFinderContactInfo, Continuation continuation) {
        super(2, continuation);
        this.f226589e = context;
        this.f226590f = tingFinderContactInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f226589e, this.f226590f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226588d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f226588d = 1;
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
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_tab", 8);
        intent.putExtra("finder_username", this.f226590f.getUsername());
        intent.putExtra("KEY_FINDER_SELF_FLAG", true);
        a1Var.t(this.f226589e, intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true));
        return f0Var;
    }
}
