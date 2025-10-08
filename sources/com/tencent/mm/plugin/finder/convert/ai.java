package com.tencent.mm.plugin.finder.convert;

import android.graphics.Point;

/* loaded from: classes.dex */
public final class ai extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ai f97376d = new ai();

    public ai() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        return Integer.valueOf(i17);
    }
}
