package com.tencent.mm.plugin.ball.ui;

import android.graphics.Point;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes13.dex */
public abstract class e0 {
    public static void a(wh1.w wVar, Point point, Point point2, float f16, fi1.b bVar) {
        z5.b(a3.f181960a, R.string.l73);
        if (wVar.c()) {
            wVar.h(new z(bVar, point, wVar, point2, f16));
        } else {
            x3.h(new a0(bVar));
        }
    }

    public static void b(wh1.w wVar, Point point, fi1.b bVar) {
        a(wVar, point, null, -1.0f, bVar);
    }
}
