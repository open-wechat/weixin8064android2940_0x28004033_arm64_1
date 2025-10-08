package u70;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.i95;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final g1 f370480d = new g1();

    public g1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        List finishData = (List) obj;
        List chooseData = (List) obj2;
        kotlin.jvm.internal.o.g(finishData, "finishData");
        kotlin.jvm.internal.o.g(chooseData, "chooseData");
        ArrayList arrayList = new ArrayList(ph5.d0.q(chooseData, 10));
        Iterator it = chooseData.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(((i95) it.next()).getString(1));
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (!finishData.contains((String) it5.next())) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}
