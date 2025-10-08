package xh3;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f423821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f423822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f423823f;

    public c(int i16, String str, int i17) {
        this.f423821d = i16;
        this.f423822e = str;
        this.f423823f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = e.f423829a;
        Set set = (Set) e.f423830b.get(this.f423821d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d(this.f423822e, this.f423823f);
            }
        }
    }
}
