package xh3;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f423818d;

    /* renamed from: e */
    public final /* synthetic */ String f423819e;

    public b(int i16, String str) {
        this.f423818d = i16;
        this.f423819e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f423829a;
        Set set = (Set) e.f423830b.get(this.f423818d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(this.f423819e);
            }
        }
    }
}
