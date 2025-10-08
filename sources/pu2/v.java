package pu2;

import androidx.lifecycle.j0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f330776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f330777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330778f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f330776d = xVar;
        this.f330777e = str;
        this.f330778f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f330776d, this.f330777e, this.f330778f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar = this.f330776d;
        List listVc = ((hu2.h) xVar.f330784h.getValue()).vc(this.f330777e, this.f330778f);
        j0 j0Var = xVar.f330781e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(listVc, 10));
        Iterator it = listVc.iterator();
        while (it.hasNext()) {
            arrayList.add(new fu2.c(null, ((hu2.g) it.next()).y0(), false, 701, 5, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (hashSet.add(((fu2.c) next).f233647b.f233652a)) {
                arrayList2.add(next);
            }
        }
        j0Var.postValue(arrayList2);
        return f0.f319900a;
    }
}
