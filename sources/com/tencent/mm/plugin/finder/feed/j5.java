package com.tencent.mm.plugin.finder.feed;

import wq4.c30;

/* loaded from: classes.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f101178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(String str) {
        super(1);
        this.f101178d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(kotlin.jvm.internal.o.b(((c30) obj).getString(0), this.f101178d));
    }
}
