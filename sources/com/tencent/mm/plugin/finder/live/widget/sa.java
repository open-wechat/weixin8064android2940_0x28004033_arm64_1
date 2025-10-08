package com.tencent.mm.plugin.finder.live.widget;

import wq4.k91;

/* loaded from: classes.dex */
public final class sa extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f113126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(jb jbVar) {
        super(1);
        this.f113126d = jbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k91 it = (k91) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getInteger(2) == this.f113126d.M);
    }
}
