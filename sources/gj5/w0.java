package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f247700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(f1 f1Var) {
        super(1);
        this.f247700d = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g name = (sj5.g) obj;
        kotlin.jvm.internal.o.g(name, "name");
        f1 f1Var = this.f247700d;
        f1 f1Var2 = f1Var.f247606c;
        if (f1Var2 != null) {
            return (Collection) ((jk5.r) f1Var2.f247609f).invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((d) ((jk5.o) f1Var.f247608e).invoke()).e(name).iterator();
        while (it.hasNext()) {
            ej5.h hVarT = f1Var.t((jj5.q) it.next());
            if (f1Var.r(hVarT)) {
                ((dj5.m) f1Var.f247605b.f229900a.f229872g).getClass();
                arrayList.add(hVarT);
            }
        }
        f1Var.j(arrayList, name);
        return arrayList;
    }
}
