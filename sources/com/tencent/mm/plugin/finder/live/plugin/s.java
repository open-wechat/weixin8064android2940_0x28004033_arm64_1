package com.tencent.mm.plugin.finder.live.plugin;

import wq4.d62;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f108193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zd2.j f108194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(n0 n0Var, zd2.j jVar) {
        super(0);
        this.f108193d = n0Var;
        this.f108194e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        d62 d62Var;
        zd2.j jVar = this.f108194e;
        if (jVar == null || (d62Var = jVar.f443847b) == null || (string = d62Var.getString(0)) == null) {
            string = "";
        }
        n0.v1(this.f108193d, string, false, 2, null);
        return oh5.f0.f319900a;
    }
}
