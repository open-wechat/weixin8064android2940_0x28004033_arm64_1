package sw0;

import java.util.List;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f359395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f359396e;

    public g(String str, List list) {
        this.f359395d = str;
        this.f359396e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.f359397a.e(this.f359395d, this.f359396e);
    }
}
