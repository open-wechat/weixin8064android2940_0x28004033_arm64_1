package r51;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public abstract class g3 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList f342117a;

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f342118b;

    static {
        new LinkedList();
        f342117a = new LinkedList();
        f342118b = new LinkedList();
    }

    public static boolean a(ie1.f fVar) {
        LinkedList linkedList = f342117a;
        synchronized (linkedList) {
            if (linkedList.size() > 0) {
                return false;
            }
            linkedList.push(fVar);
            return true;
        }
    }
}
