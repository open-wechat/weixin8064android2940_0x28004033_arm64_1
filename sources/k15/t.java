package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285697d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285697d.getIntent(), "INTENT_KEY_HALFSCREEN_FULLSCREEN_LISTENER");
        if (kotlin.jvm.internal.m0.f(objA, 0)) {
            return (di5.a) objA;
        }
        return null;
    }
}
