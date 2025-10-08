package wl3;

import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f393472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f393473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f393472d = str;
        this.f393473e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f393472d, this.f393473e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        yq4.i iVar = new yq4.i();
        iVar.f438757d = this.f393472d;
        arrayList.add(new vl3.a(iVar));
        ((g3) this.f393473e.f393476f).i(new a(arrayList, 4));
        return f0.f319900a;
    }
}
