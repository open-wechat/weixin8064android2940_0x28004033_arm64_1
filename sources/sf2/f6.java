package sf2;

import android.content.res.Resources;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f355356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(z5 z5Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f355356d = z5Var;
        this.f355357e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f6(this.f355356d, this.f355357e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        f6 f6Var = (f6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a6 a6Var = (a6) this.f355356d;
        a6Var.getClass();
        ArrayList drawables = this.f355357e;
        kotlin.jvm.internal.o.g(drawables, "drawables");
        ((k6) a6Var.f355262f).a(true, a6Var.f355257a.B3(a6Var.f355258b, a6Var.f355259c, a6Var.f355260d, a6Var.f355261e, drawables));
        return oh5.f0.f319900a;
    }
}
