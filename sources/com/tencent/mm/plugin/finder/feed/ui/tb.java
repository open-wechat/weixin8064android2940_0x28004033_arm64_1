package com.tencent.mm.plugin.finder.feed.ui;

import wq4.wl5;

/* loaded from: classes3.dex */
public final class tb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f104752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(String str) {
        super(1);
        this.f104752d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        wl5 it = (wl5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.getString(0), this.f104752d));
    }
}
