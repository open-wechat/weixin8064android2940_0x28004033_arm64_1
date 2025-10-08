package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.cn3;

/* loaded from: classes9.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a6 f100267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(a6 a6Var) {
        super(1);
        this.f100267d = a6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((cn3) obj).getInteger(0) >= this.f100267d.f99587j);
    }
}
