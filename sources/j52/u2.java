package j52;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277238d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f277239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f277240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(s3 s3Var, Continuation continuation) {
        super(2, continuation);
        this.f277240f = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u2 u2Var = new u2(this.f277240f, continuation);
        u2Var.f277239e = obj;
        return u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277238d;
        s3 s3Var = this.f277240f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f277239e;
            Intent intent = s3Var.getActivity().getIntent();
            int intExtra = intent != null ? intent.getIntExtra("KEY_ENTER_LIVE_SCENE_STAMP", 0) : 0;
            t2 t2Var = new t2(16);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            mc2.c cVar = new mc2.c(t2Var, (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d), s3Var.getActivity(), 16, intExtra);
            this.f277238d = 1;
            obj = iq1.l.j(cVar, false, this, 1, null);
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
        th5.l f7257e2 = s3Var.getMainScope().getF7257e();
        s2 s2Var = new s2((com.tencent.mm.modelbase.f) obj, s3Var, null);
        this.f277238d = 2;
        if (kotlinx.coroutines.l.g(f7257e2, s2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
