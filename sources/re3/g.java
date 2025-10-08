package re3;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public final class g implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f344645d;

    public g(l lVar) {
        this.f344645d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        this.f344645d.d();
        return true;
    }
}
