package p42;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.zc5;

/* loaded from: classes8.dex */
public final class l implements i {

    /* renamed from: a, reason: collision with root package name */
    public zc5 f324297a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f324298b = new LinkedList();

    public String toString() {
        StringBuilder sb6 = new StringBuilder("isolateNode=");
        zc5 zc5Var = this.f324297a;
        ArrayList arrayList = null;
        sb6.append(zc5Var != null ? zc5Var.toJSON() : null);
        sb6.append(";containerNodes=");
        LinkedList linkedList = this.f324298b;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((zc5) it.next()).toJSON());
            }
        }
        sb6.append(arrayList);
        return sb6.toString();
    }
}
