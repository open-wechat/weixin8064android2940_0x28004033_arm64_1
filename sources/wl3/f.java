package wl3;

import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;
import tl3.i0;
import vh5.l;

/* loaded from: classes9.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f393468d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f393468d = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f393468d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (cm3.a aVar2 : i0.g()) {
            yq4.i iVar = new yq4.i();
            iVar.f438757d = aVar2.f25254e;
            iVar.f438760g = aVar2.f25255f;
            arrayList.add(new vl3.a(iVar));
        }
        ((g3) this.f393468d.f393476f).i(new a(arrayList, 5));
        return f0.f319900a;
    }
}
