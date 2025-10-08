package ld2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class m implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f297703d;

    public m(p pVar) {
        this.f297703d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (this.f297703d.f297748j) {
            return false;
        }
        p.a(this.f297703d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "ContinuousClickManager longClickTimer callback: clickCnt = " + this.f297703d.f297745g + ", state = " + this.f297703d.f297743e.name() + ", lastClickCnt = " + this.f297703d.f297746h, null);
        ah0.v.V(new l(this.f297703d));
        return true;
    }
}
