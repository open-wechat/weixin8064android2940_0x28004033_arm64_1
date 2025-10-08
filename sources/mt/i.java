package mt;

import ah0.v;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f306542d;

    public i(k kVar) {
        this.f306542d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.V(new h(this.f306542d));
    }
}
