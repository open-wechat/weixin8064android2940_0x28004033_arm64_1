package com.tencent.mm.plugin.finder.feed;

import wq4.fx4;
import wq4.kx4;

/* loaded from: classes2.dex */
public final class yl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f105299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fx4 f105300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl(di5.l lVar, fx4 fx4Var) {
        super(0);
        this.f105299d = lVar;
        this.f105300e = fx4Var;
    }

    @Override // di5.a
    public Object invoke() {
        kx4 kx4Var = this.f105300e.f399476e;
        String str = kx4Var != null ? kx4Var.f403547m : null;
        if (str == null) {
            str = "";
        }
        this.f105299d.invoke(str);
        return oh5.f0.f319900a;
    }
}
