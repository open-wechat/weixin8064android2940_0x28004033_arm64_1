package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.graphics.Point;

/* loaded from: classes2.dex */
public class fi {
    public co2.i a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new co2.g(context, 0, 0, 0, false, false, 62, null);
    }

    public float b(Context context) {
        int i16;
        kotlin.jvm.internal.o.g(context, "context");
        int iC = com.tencent.mm.ui.nk.c(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        return i16 * eo2.a.f222480a.a(context);
    }
}
