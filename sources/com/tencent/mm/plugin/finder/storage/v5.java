package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final v5 f120542d = new v5();

    public v5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        Iterator it = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).f115630e.iterator();
        while (it.hasNext()) {
            ((cj2.i1) it.next()).e(true, "clearAllCache");
        }
        return oh5.f0.f319900a;
    }
}
