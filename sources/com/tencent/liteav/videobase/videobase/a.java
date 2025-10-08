package com.tencent.liteav.videobase.videobase;

import android.view.View;

/* loaded from: classes13.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final View f28362a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28363b;

    private a(View view, int i16) {
        this.f28362a = view;
        this.f28363b = i16;
    }

    public static Runnable a(View view, int i16) {
        return new a(view, i16);
    }

    @Override // java.lang.Runnable
    public final void run() {
        DisplayTarget.lambda$setVisibility$0(this.f28362a, this.f28363b);
    }
}
