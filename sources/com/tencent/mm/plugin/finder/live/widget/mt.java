package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class mt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f112532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pt f112533e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt(Bitmap bitmap, pt ptVar) {
        super(0);
        this.f112532d = bitmap;
        this.f112533e = ptVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f112532d == null) {
            pt ptVar = this.f112533e;
            ptVar.c(8);
            com.tencent.mm.sdk.platformtools.m2.j(ptVar.f112865c, "videos hidden since load image failed", null);
        }
        return oh5.f0.f319900a;
    }
}
