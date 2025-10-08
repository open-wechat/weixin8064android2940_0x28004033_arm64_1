package r75;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.x37;
import wq4.y37;

/* loaded from: classes11.dex */
public abstract class g1 {
    public static final boolean a(x37 x37Var, x37 newData) {
        boolean z16;
        kotlin.jvm.internal.o.g(x37Var, "<this>");
        kotlin.jvm.internal.o.g(newData, "newData");
        LinkedList layoutList = newData.f413980e;
        kotlin.jvm.internal.o.f(layoutList, "layoutList");
        Iterator it = layoutList.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            int i16 = ((y37) it.next()).f414879d;
            LinkedList layoutList2 = x37Var.f413980e;
            kotlin.jvm.internal.o.f(layoutList2, "layoutList");
            Iterator it5 = layoutList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((y37) it5.next()).f414879d == i16) {
                    z16 = true;
                    break;
                }
            }
        } while (z16);
        return true;
    }

    public static final String b(x37 x37Var) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(x37Var, "<this>");
        StringBuilder sb6 = new StringBuilder("x2cPreloadData size:" + x37Var.f413980e.size() + '\n');
        LinkedList layoutList = x37Var.f413980e;
        kotlin.jvm.internal.o.f(layoutList, "layoutList");
        Iterator it = layoutList.iterator();
        while (it.hasNext()) {
            sb6.append(a3.f181960a.getResources().getResourceEntryName(((y37) it.next()).f414879d) + '\n');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
