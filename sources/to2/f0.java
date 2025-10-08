package to2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;
import wq4.tn2;

/* loaded from: classes2.dex */
public final class f0 extends d05.o0 {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f366212e = new LinkedList();

    public final e0 A3(al2 contextObj) {
        tn2 tn2Var;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GuideConfigVM", "[getConfig] contextId=" + contextObj.getString(1), null);
        String string = contextObj.getString(1);
        boolean z16 = string != null && wk5.i0.w(string, "34-", false);
        LinkedList linkedList = this.f366212e;
        if (z16) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((tn2) next).getInteger(0) == 1) {
                    obj = next;
                    break;
                }
            }
            tn2Var = (tn2) obj;
        } else {
            String string2 = contextObj.getString(1);
            if (string2 != null && wk5.i0.w(string2, "29-", false)) {
                Iterator it5 = linkedList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (((tn2) next2).getInteger(0) == 2) {
                        obj = next2;
                        break;
                    }
                }
                tn2Var = (tn2) obj;
            } else {
                Iterator it6 = linkedList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    Object next3 = it6.next();
                    if (((tn2) next3).getInteger(0) == 3) {
                        obj = next3;
                        break;
                    }
                }
                tn2Var = (tn2) obj;
            }
        }
        e0 e0Var = new e0();
        if (tn2Var != null) {
            e0Var.f366199a = tn2Var.getInteger(0);
            tn2Var.getInteger(1);
            tn2Var.getInteger(4);
            tn2Var.getInteger(5);
            tn2Var.getInteger(2);
            tn2Var.getInteger(6);
            tn2Var.getInteger(3);
            tn2Var.getInteger(7);
        }
        return e0Var;
    }
}
