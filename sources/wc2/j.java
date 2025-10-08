package wc2;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f390489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f390490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f390491g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j16, di5.a aVar, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f390489e = j16;
        this.f390490f = aVar;
        this.f390491g = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f390489e, this.f390490f, this.f390491g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390488d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f390488d = 1;
            if (j1.b(this.f390489e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f390490f.invoke();
        this.f390491g.dismiss();
        return f0.f319900a;
    }
}
