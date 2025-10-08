package hk1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.nj;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f262361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f262362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jk1.e f262363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, jk1.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f262362e = oVar;
        this.f262363f = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f262362e, this.f262363f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f262361d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AppCompatActivity activity = this.f262362e.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
            nj njVar = this.f262363f.f280497d;
            this.f262361d = 1;
            jk1.d dVar = ((BizPCRecentReadUI) activity).f88628g;
            dVar.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            new jk1.h(njVar).j().K(new jk1.b(dVar, nVar));
            if (nVar.a() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
