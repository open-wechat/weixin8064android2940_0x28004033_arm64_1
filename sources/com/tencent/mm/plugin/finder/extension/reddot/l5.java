package com.tencent.mm.plugin.finder.extension.reddot;

import android.graphics.Point;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l5 f99918d = new l5();

    public l5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        return Float.valueOf((i17 * 2.0f) / 3);
    }
}
