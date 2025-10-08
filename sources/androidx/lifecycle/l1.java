package androidx.lifecycle;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7311a = new HashMap();

    public final void a() {
        Iterator it = this.f7311a.values().iterator();
        while (it.hasNext()) {
            ((c1) it.next()).clear();
        }
        this.f7311a.clear();
    }
}
