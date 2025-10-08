package b15;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11121d;

    public i(boolean z16) {
        this.f11121d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11121d) {
            return;
        }
        m2.j("NearbyEntryPreferenceMgr", "handleNearbyEntranceRedDot notify but enableShowNearByEntranceRedDot = false ,remove NearByEntrance ShowInfo", null);
    }
}
