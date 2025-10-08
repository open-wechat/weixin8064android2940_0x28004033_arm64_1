package k15;

import android.view.View;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285681d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = CircleToSearchHalfScreen.I;
        CircleToSearchHalfScreen circleToSearchHalfScreen = this.f285681d;
        View viewS = circleToSearchHalfScreen.S();
        viewS.setOutlineProvider(new t55.a(true, true, 0.0f));
        viewS.setClipToOutline(true);
        di5.a aVar = (di5.a) ((oh5.n) circleToSearchHalfScreen.f195675y).getValue();
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
