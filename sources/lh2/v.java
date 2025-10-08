package lh2;

import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;

/* loaded from: classes9.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyPersonV1UIC f298168d;

    public v(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298168d = nearbyPersonV1UIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f298168d.M3();
    }
}
