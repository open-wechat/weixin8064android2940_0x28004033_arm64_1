package ni5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y3 f311811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(y3 y3Var) {
        super(0);
        this.f311811d = y3Var;
    }

    @Override // di5.a
    public Object invoke() {
        List upperBounds = this.f311811d.f311822d.getUpperBounds();
        kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new w3((kk5.o0) it.next(), null, 2, null));
        }
        return arrayList;
    }
}
