package y45;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class p2 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList f429909a = new LinkedList();

    public static void a(boolean z16, int i16, boolean z17) {
        LinkedList linkedList = f429909a;
        if (linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackHelper", "notifySettle callback stack empty!, open:%B, speed:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
            return;
        }
        o2 o2Var = (o2) ((WeakReference) linkedList.get(0)).get();
        if (o2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackHelper", "notifySettle null, open:%B, speed:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
        } else {
            o2Var.onSettle(z16, i16, z17);
        }
    }

    public static void b(float f16) {
        LinkedList linkedList = f429909a;
        if (linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackHelper", "notifySwipe callback stack empty!, scrollParent:%f", Float.valueOf(f16));
            return;
        }
        o2 o2Var = (o2) ((WeakReference) linkedList.get(0)).get();
        if (o2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackHelper", "notifySwipe null, scrollParent:%f", Float.valueOf(f16));
        } else {
            o2Var.onSwipe(f16);
        }
    }

    public static boolean c(o2 o2Var) {
        LinkedList linkedList = f429909a;
        int size = linkedList.size();
        if (o2Var == null) {
            return true;
        }
        LinkedList linkedList2 = new LinkedList();
        int i16 = 0;
        while (true) {
            if (i16 >= linkedList.size()) {
                break;
            }
            if (o2Var == ((WeakReference) linkedList.get(i16)).get()) {
                linkedList.remove(i16);
                break;
            }
            linkedList2.add(0, Integer.valueOf(i16));
            i16++;
        }
        if (!o2Var.forceRemoveNoMatchOnPath() && linkedList2.size() == size) {
            return false;
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) linkedList.remove(((Integer) it.next()).intValue());
            if (weakReference != null) {
                weakReference.get();
            }
        }
        return linkedList2.isEmpty();
    }

    public static void d(o2 o2Var) {
        LinkedList linkedList = f429909a;
        linkedList.size();
        linkedList.add(0, new WeakReference(o2Var));
    }
}
