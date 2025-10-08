package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285622d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285622d.getIntent(), "INTENT_KEY_HALFSCREEN_VISIBLE_LISTENER");
        if (kotlin.jvm.internal.m0.f(objA, 1)) {
            return (di5.l) objA;
        }
        return null;
    }
}
