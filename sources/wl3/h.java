package wl3;

import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import tl3.i0;
import vh5.l;

/* loaded from: classes9.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ j f393470d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f393471e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f393470d = jVar;
        this.f393471e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f393470d, this.f393471e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (cm3.a aVar2 : i0.g()) {
            String str = aVar2.f25254e;
            ArrayList arrayList2 = this.f393471e;
            if (!n0.M(arrayList2, str) || arrayList2.isEmpty()) {
                String str2 = aVar2.f25254e;
                if (str2 != null) {
                    yq4.i iVar = new yq4.i();
                    iVar.f438757d = str2;
                    arrayList.add(new vl3.a(iVar));
                    i0.k(str2, null);
                    i0.m(str2, null, 0L, 4, null);
                }
            }
        }
        ((g3) this.f393470d.f393476f).i(new a(arrayList, 4));
        return f0.f319900a;
    }
}
