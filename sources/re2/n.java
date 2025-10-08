package re2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class n implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f344597d;

    public n(s sVar) {
        this.f344597d = sVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        s sVar = this.f344597d;
        sVar.getClass();
        ah0.v.V(new k(sVar));
        return true;
    }
}
