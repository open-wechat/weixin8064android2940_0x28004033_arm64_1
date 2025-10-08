package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285703d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f285703d.getIntent().getBooleanExtra("INTENT_KEY_HALFSCREEN_BUNDLE", false));
    }
}
