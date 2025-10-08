package b25;

import android.content.Context;
import android.view.View;

/* loaded from: classes3.dex */
public final class l0 extends l43.e implements a25.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(l43.p apiCenter) {
        super(apiCenter, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new View(context);
    }
}
