package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public final class re extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f103060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Bitmap bitmap) {
        super(0);
        this.f103060d = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f103060d.isRecycled() ? "bad" : "good";
    }
}
