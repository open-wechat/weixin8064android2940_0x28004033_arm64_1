package nl;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import ti1.q0;

/* loaded from: classes6.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f312554a = new i0();

    public final void a() {
        r4 r4VarFa = ((q0) ((co4.q) n0.c(co4.q.class))).fa();
        String[] strArrB = r4VarFa.b();
        if (strArrB != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArrB) {
                kotlin.jvm.internal.o.d(str);
                if (wk5.i0.w(str, "voip-start-", false)) {
                    arrayList.add(str);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                r4VarFa.remove((String) it.next());
                arrayList2.add(r4VarFa);
            }
        }
    }
}
