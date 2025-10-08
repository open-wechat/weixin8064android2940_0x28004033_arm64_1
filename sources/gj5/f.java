package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f247602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f247602d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f247602d;
        i0 i0Var = gVar.f247618c;
        Collection collectionValues = ((Map) jk5.b0.a(i0Var.f247630o, i0Var, i0.f247627s[0])).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            dk5.s sVarA = gVar.f247617b.f229900a.f229869d.a(gVar.f247618c, (lj5.q0) it.next());
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return (dk5.s[]) sk5.a.b(arrayList).toArray(new dk5.s[0]);
    }
}
