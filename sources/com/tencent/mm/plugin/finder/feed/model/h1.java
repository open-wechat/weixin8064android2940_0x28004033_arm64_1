package com.tencent.mm.plugin.finder.feed.model;

import wq4.rv1;

/* loaded from: classes.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f102042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(String str) {
        super(1);
        this.f102042d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.D0(((rv1) obj).getString(4), this.f102042d));
    }
}
