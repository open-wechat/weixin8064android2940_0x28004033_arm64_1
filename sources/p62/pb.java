package p62;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.ey1;

/* loaded from: classes2.dex */
public final class pb {

    /* renamed from: b */
    public static int f325060b;

    /* renamed from: a */
    public static final pb f325059a = new pb();

    /* renamed from: c */
    public static final List f325061c = new ArrayList();

    public final int a(int i16) {
        Iterator it = ((ArrayList) f325061c).iterator();
        int i17 = 0;
        while (it.hasNext()) {
            if (((ey1) it.next()).getInteger(0) == i16) {
                return i17;
            }
            i17++;
        }
        return -1;
    }

    public final ey1 b(int i16) {
        Object next;
        List list = f325061c;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((ey1) next).getInteger(0) == i16) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        ey1 ey1Var = (ey1) next;
        return ey1Var == null ? (ey1) ph5.n0.X(list) : ey1Var;
    }

    public final void c(int i16, boolean z16, List list) {
        StringBuilder sb6 = new StringBuilder("#updateStyles version=");
        sb6.append(i16);
        sb6.append(" disable=");
        sb6.append(z16);
        sb6.append(" size=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeHelper", sb6.toString(), null);
        List list2 = f325061c;
        if (list != null && (!list.isEmpty())) {
            f325060b = i16;
            ((ArrayList) list2).clear();
            ((ArrayList) list2).addAll(list);
        } else if (z16) {
            f325060b = i16;
            ((ArrayList) list2).clear();
        }
    }
}
