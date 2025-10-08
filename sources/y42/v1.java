package y42;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.plugin.finder.viewmodel.component.fi;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class v1 extends fi {
    @Override // com.tencent.mm.plugin.finder.viewmodel.component.fi
    public float b(Context context) {
        int i16;
        kotlin.jvm.internal.o.g(context, "context");
        int iC = nk.c(context);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        return (i16 * eo2.a.f222480a.a(context)) + nk.c(context);
    }
}
