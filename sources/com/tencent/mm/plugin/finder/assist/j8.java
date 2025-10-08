package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes.dex */
public final class j8 {

    /* renamed from: a */
    public static final j8 f96799a = new j8();

    public final int a() {
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        if (d()) {
            return i17;
        }
        if (i17 >= i16) {
            i16 = i17;
        }
        return i16;
    }

    public final int b(Context context) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        int iC = nk.c(context);
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        if (d()) {
            return i17 - iC;
        }
        if (i17 >= i16) {
            i16 = i17;
        }
        return i16 - iC;
    }

    public final int c() {
        int i16;
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        boolean zD = d();
        int i17 = pgVarA.f196354a;
        return (!zD && i17 > (i16 = pgVarA.f196355b)) ? i16 : i17;
    }

    public final boolean d() {
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return z16;
    }
}
