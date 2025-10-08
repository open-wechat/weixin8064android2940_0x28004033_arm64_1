package gj5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f247574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(f1 f1Var) {
        super(1);
        this.f247574d = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g name = (sj5.g) obj;
        kotlin.jvm.internal.o.g(name, "name");
        ArrayList arrayList = new ArrayList();
        f1 f1Var = this.f247574d;
        tk5.a.a(arrayList, ((jk5.q) f1Var.f247610g).invoke(name));
        f1Var.n(name, arrayList);
        ti5.m mVarQ = f1Var.q();
        int i16 = wj5.i.f392520a;
        if (wj5.i.o(mVarQ, ti5.h.f364888h)) {
            return ph5.n0.Q0(arrayList);
        }
        fj5.l lVar = f1Var.f247605b;
        return ph5.n0.Q0(lVar.f229900a.f229883r.c(lVar, arrayList));
    }
}
