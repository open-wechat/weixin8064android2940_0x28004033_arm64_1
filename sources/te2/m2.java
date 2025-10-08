package te2;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f363981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f363982f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(o2 o2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f363981e = o2Var;
        this.f363982f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f363981e, this.f363982f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363980d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tb2.e eVar = tb2.e.f363001m;
            if (eVar == null) {
                return f0Var;
            }
            m52.i iVar = m52.i.f302699a;
            o2 o2Var = this.f363981e;
            MMActivity mMActivity = o2Var.f363996e;
            String str = this.f363982f;
            l2 l2Var = new l2(o2Var);
            this.f363980d = 1;
            if (iVar.b(mMActivity, eVar, str, l2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
