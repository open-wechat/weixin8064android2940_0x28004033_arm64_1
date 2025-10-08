package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285693d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285693d.getIntent(), "INTENT_KEY_HALFSCREEN_DRAWER_LISTENER");
        if (objA instanceof w65.d) {
            return (w65.d) objA;
        }
        return null;
    }
}
