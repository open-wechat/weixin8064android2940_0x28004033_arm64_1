package l52;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class o implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295931d;

    public o(q qVar) {
        this.f295931d = qVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("BaseFinderMiniViewHelper", "onPause: loss focus", null);
        ah0.v.V(new l(this.f295931d));
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("BaseFinderMiniViewHelper", "onResume: gain focus", null);
        ah0.v.V(new m(this.f295931d));
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("BaseFinderMiniViewHelper", "onStop: loss focus", null);
        ah0.v.V(new n(this.f295931d));
    }
}
