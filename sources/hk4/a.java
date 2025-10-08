package hk4;

import java.util.ArrayList;
import java.util.Iterator;
import yb0.y2;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f262448a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f262449b = new ArrayList();

    public void a(int i16, int i17) {
        ArrayList arrayList = f262449b;
        synchronized (arrayList) {
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((gk4.a) ((y2) it.next())).a(i16, i17);
            }
        }
    }
}
