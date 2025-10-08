package com.tencent.mm.plugin.finder.live.widget;

import wq4.s62;

/* loaded from: classes.dex */
public final class p40 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s62 f112786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p40(s62 s62Var) {
        super(1);
        this.f112786d = s62Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f112786d.getList(1).contains((String) obj));
    }
}
