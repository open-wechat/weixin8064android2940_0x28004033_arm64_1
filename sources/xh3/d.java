package xh3;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f423826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f423827e;

    public d(int i16, String str) {
        this.f423826d = i16;
        this.f423827e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f423829a;
        Set set = (Set) e.f423830b.get(this.f423826d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(this.f423827e);
            }
        }
    }
}
