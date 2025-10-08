package com.tencent.mm.plugin.appbrand.utils;

import android.graphics.Bitmap;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class u2 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f85328d;

    public u2(String str, kotlinx.coroutines.q qVar) {
        this.f85328d = qVar;
    }

    @Override // wt0.u
    public void b() {
        Result.Companion companion = Result.INSTANCE;
        this.f85328d.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Load fail"))));
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        kotlinx.coroutines.q qVar = this.f85328d;
        if (bitmap != null) {
            qVar.resumeWith(Result.m311constructorimpl(bitmap));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.IconAttacher", "onBitmapLoaded, bitmap is null", null);
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Unexpected null bitmap"))));
    }
}
