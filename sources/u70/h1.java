package u70;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.i95;

/* loaded from: classes.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final h1 f370491d = new h1();

    public h1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String finishData = (String) obj;
        List chooseData = (List) obj2;
        kotlin.jvm.internal.o.g(finishData, "finishData");
        kotlin.jvm.internal.o.g(chooseData, "chooseData");
        ArrayList arrayList = new ArrayList(ph5.d0.q(chooseData, 10));
        Iterator it = chooseData.iterator();
        while (it.hasNext()) {
            arrayList.add(((i95) it.next()).getString(0));
        }
        Iterator it5 = arrayList.iterator();
        boolean z16 = true;
        while (it5.hasNext()) {
            String str = (String) it5.next();
            kotlin.jvm.internal.o.d(str);
            if (!wk5.n0.y(finishData, str, false)) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}
