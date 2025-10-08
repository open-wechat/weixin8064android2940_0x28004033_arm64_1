package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285619d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285619d.getIntent(), "INTENT_KEY_HALFSCREEN_STATUS_LISTENER");
        if (kotlin.jvm.internal.m0.f(objA, 2)) {
            return (di5.p) objA;
        }
        return null;
    }
}
