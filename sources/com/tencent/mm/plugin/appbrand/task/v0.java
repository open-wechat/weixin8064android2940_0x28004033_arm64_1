package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public enum v0 {
    WASERVICE(1, Integer.MAX_VALUE, com.tencent.mm.plugin.appbrand.service.c0.class, h7.class),
    WAGAME(2, 2, b31.p.class, l31.o.class),
    NIL(0, 0, null, null);


    /* renamed from: d */
    public final Class f83992d;

    v0(int i16, int i17, Class cls, Class cls2) {
        this.f83992d = cls;
    }

    public static v0 c(boolean z16) {
        return z16 ? WAGAME : WASERVICE;
    }

    public static int h() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_wagame_task_num, 2);
        m2.j("AppBrandServiceType", "getGameTaskExptNum exp:%d", Integer.valueOf(iSa));
        if (iSa <= 0) {
            return 2;
        }
        return iSa;
    }
}
