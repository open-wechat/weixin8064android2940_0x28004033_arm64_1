package y62;

/* loaded from: classes3.dex */
public final class m3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f431236d;

    public m3(di5.l lVar) {
        this.f431236d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ah0.v.V(new l3(this.f431236d));
        return true;
    }
}
