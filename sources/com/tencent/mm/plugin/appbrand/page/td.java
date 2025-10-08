package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import kotlin.Result;

/* loaded from: classes.dex */
public final class td extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f82026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(kotlinx.coroutines.q qVar) {
        super(1);
        this.f82026d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((kotlinx.coroutines.r) this.f82026d).resumeWith(Result.m311constructorimpl((Bitmap) obj));
        return oh5.f0.f319900a;
    }
}
