package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.ad0;

/* loaded from: classes9.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p8 f99988d = new p8();

    public p8() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra it = (ra) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa() && !m2.a(Integer.valueOf(it.field_ctrInfo.f404135e));
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", "[disposeRedDotAtPathIgnoreList]  match,\u9752\u5c11\u5e74\u6a21\u5f0f\u4e14\u53ea\u770b\u5173\u6ce8\u7684\u6a21\u5f0f\u4e0b\u53eadispose\u5173\u6ce8\u7684\u7ea2\u70b9\u5c55\u793a, ctrlType:" + it.field_ctrInfo.f404135e, null);
        }
        return Boolean.valueOf(z16);
    }
}
