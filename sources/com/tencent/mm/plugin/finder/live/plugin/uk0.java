package com.tencent.mm.plugin.finder.live.plugin;

import wq4.k91;

/* loaded from: classes.dex */
public final class uk0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f108572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin) {
        super(1);
        this.f108572d = finderVisitorRoleChooserPlugin;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k91 it = (k91) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f108572d.setVisitorRole(it);
        return oh5.f0.f319900a;
    }
}
