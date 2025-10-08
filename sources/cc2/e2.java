package cc2;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k21;

/* loaded from: classes.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22182d;

    /* renamed from: e, reason: collision with root package name */
    public int f22183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f22184f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22185g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(g2 g2Var, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22184f = g2Var;
        this.f22185g = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f22184f, this.f22185g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        g2 g2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22183e;
        g2 g2Var2 = this.f22184f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d2 d2Var = g2.f22260l;
            MMActivity mMActivity = this.f22185g.f22521d;
            String strE = np2.c.e(mMActivity);
            this.f22182d = g2Var2;
            this.f22183e = 1;
            obj = d2Var.b(mMActivity, "addItem", strE, this);
            if (obj == aVar) {
                return aVar;
            }
            g2Var = g2Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g2Var = (g2) this.f22182d;
            ResultKt.throwOnFailure(obj);
        }
        g2Var.f22262h = (k21) obj;
        g2Var2.f22263i = null;
        return oh5.f0.f319900a;
    }
}
