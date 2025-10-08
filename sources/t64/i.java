package t64;

import aw0.m2;

/* loaded from: classes4.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f361774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f361775e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f361776f;

    public i(k kVar, long j16, long j17) {
        this.f361774d = kVar;
        this.f361775e = j16;
        this.f361776f = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.ga().n(this.f361774d.f(), (int) this.f361775e, (int) this.f361776f, 0);
    }
}
