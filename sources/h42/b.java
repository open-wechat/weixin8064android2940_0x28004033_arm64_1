package h42;

import java.util.Map;

/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f258919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f258920e;

    public b(Map.Entry entry, a aVar) {
        this.f258919d = entry;
        this.f258920e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((d) this.f258919d.getKey()).n0(this.f258920e);
    }
}
