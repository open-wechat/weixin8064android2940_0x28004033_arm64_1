package s74;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f353562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f353563f;

    public b1(String str, boolean z16, long j16, Object[] objArr) {
        this.f353561d = str;
        this.f353562e = z16;
        this.f353563f = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = (ArrayList) d1.f353576b.remove(this.f353561d);
        if (arrayList != null) {
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((xu0.d) it.next()).a(this.f353562e, this.f353563f);
            }
        }
    }
}
