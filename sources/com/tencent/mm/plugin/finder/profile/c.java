package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f116404d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        return Integer.valueOf(i17);
    }
}
