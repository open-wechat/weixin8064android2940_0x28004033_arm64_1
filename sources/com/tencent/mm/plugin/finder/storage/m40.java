package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m40 f120022d = new m40();

    public m40() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        return Integer.valueOf((i17 - ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.df))) / 2);
    }
}
