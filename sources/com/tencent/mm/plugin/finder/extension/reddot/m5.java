package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m5 f99926d = new m5();

    public m5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        return Float.valueOf((i17 * 2.0f) / 3);
    }
}
