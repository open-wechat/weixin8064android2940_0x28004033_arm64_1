package k15;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285683d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = CircleToSearchHalfScreen.I;
        CircleToSearchHalfScreen circleToSearchHalfScreen = this.f285683d;
        int iY = circleToSearchHalfScreen.Y();
        Context context = circleToSearchHalfScreen.getContext();
        if (context == null) {
            context = a3.f181960a;
        }
        return Integer.valueOf(iY - (nk.c(context) + nk.h(context)));
    }
}
