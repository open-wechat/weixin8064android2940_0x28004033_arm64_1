package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.u04;

/* loaded from: classes2.dex */
public final class dv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final dv f126155d = new dv();

    public dv() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        u04 u04Var = new u04();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_POPUP_EXPOSE_INFO_STRING, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            u04Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV));
        }
        return u04Var;
    }
}
