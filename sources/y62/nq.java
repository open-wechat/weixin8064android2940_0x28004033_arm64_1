package y62;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class nq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f431361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(er erVar, qb2.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f431361e = erVar;
        this.f431362f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nq(this.f431361e, this.f431362f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431360d;
        er erVar = this.f431361e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            lq lqVar = new lq(this.f431362f, erVar, null);
            this.f431360d = 1;
            if (kotlinx.coroutines.l.g(o0Var, lqVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = er.V;
        erVar.m4();
        ViewGroup viewGroup = erVar.f430556J;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            bd2.q qVar = ((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14522f;
            if (qVar != null) {
                qVar.h(true, new mq(erVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
