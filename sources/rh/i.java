package rh;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import vi.j;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final i f345935c = new i();

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f345933a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f345934b = new ArrayList();

    public static final void a(i iVar, ArrayList arrayList, int i16) {
        ArrayList arrayList2;
        iVar.getClass();
        synchronized (arrayList) {
            arrayList2 = new ArrayList(arrayList);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).a(i16);
            } catch (Throwable th6) {
                j.d("Matrix.TrimMemoryNotifier", th6, "", new Object[0]);
            }
        }
        synchronized (iVar) {
            Runtime.getRuntime().gc();
        }
    }

    public final void b(a callback) {
        o.g(callback, "callback");
        ArrayList arrayList = f345934b;
        synchronized (arrayList) {
            arrayList.add(callback);
        }
    }

    public final void c(a callback) {
        o.g(callback, "callback");
        ArrayList arrayList = f345933a;
        synchronized (arrayList) {
            arrayList.add(callback);
        }
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2;
        synchronized (arrayList) {
            arrayList2 = new ArrayList(arrayList);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).b();
            } catch (Throwable th6) {
                j.d("Matrix.TrimMemoryNotifier", th6, "", new Object[0]);
            }
        }
        synchronized (this) {
            Runtime.getRuntime().gc();
        }
    }
}
