package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.qb2;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2 f99973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(qb2 qb2Var) {
        super(0);
        this.f99973d = qb2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f99973d.getString(1);
        return string == null ? "" : string;
    }
}
