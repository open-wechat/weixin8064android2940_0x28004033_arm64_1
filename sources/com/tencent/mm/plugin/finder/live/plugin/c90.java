package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class c90 implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f106205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f106206b;

    public c90(kotlinx.coroutines.q qVar, Bitmap bitmap) {
        this.f106205a = qVar;
        this.f106206b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        Result.Companion companion = Result.INSTANCE;
        this.f106205a.resumeWith(Result.m311constructorimpl(this.f106206b));
    }
}
