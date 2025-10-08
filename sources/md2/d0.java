package md2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.r7;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import wq4.d24;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f303989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d24 f303990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f303991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d24 f303992g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.n f303993h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(d24 d24Var, AppCompatActivity appCompatActivity, d24 d24Var2, us4.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f303990e = d24Var;
        this.f303991f = appCompatActivity;
        this.f303992g = d24Var2;
        this.f303993h = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f303990e, this.f303991f, this.f303992g, this.f303993h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303989d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d24 d24Var = this.f303990e;
            int integer = d24Var.getInteger(18);
            AppCompatActivity appCompatActivity = this.f303991f;
            if (integer == 1) {
                f5 f5Var = (f5) bv4.n0.c(f5.class);
                this.f303989d = 1;
                ((w6) f5Var).getClass();
                Object objX = r7.f97042a.x(appCompatActivity, d24Var, this);
                if (objX != aVar) {
                    objX = f0Var;
                }
                if (objX == aVar) {
                    return aVar;
                }
            } else {
                s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                this.f303989d = 2;
                if (((com.tencent.mm.feature.finder.live.v4) x0Var).Sa(appCompatActivity, this.f303992g, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f303993h.a("");
        return f0Var;
    }
}
