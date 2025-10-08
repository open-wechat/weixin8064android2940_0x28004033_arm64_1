package dz0;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f217541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217542e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f217543f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(kotlin.jvm.internal.h0 h0Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f217542e = h0Var;
        this.f217543f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(this.f217542e, this.f217543f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217541d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f217541d = 1;
            if (kotlinx.coroutines.j1.b(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlin.jvm.internal.h0 h0Var = this.f217542e;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        Context context = this.f217543f;
        h0Var.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getResources().getString(R.string.ggc), false, 0, null);
        return oh5.f0.f319900a;
    }
}
