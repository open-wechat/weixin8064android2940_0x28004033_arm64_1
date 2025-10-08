package dj;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f211864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f211865e;

    public q(String str, Runnable runnable) {
        this.f211864d = str;
        this.f211865e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MagicAdCommonFeatureService", "innerPullAds, delay pull ads task evaluate, posIds: " + this.f211864d, null);
        this.f211865e.run();
    }
}
