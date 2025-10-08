package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Build;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public class j implements TextureRegistry.OnFrameConsumedListener {

    /* renamed from: a */
    public final /* synthetic */ l f83703a;

    public j(l lVar) {
        this.f83703a = lVar;
    }

    @Override // io.flutter.view.TextureRegistry.OnFrameConsumedListener
    public void onFrameConsumed() {
        if (Build.VERSION.SDK_INT == 29) {
            this.f83703a.f83722q.decrementAndGet();
        }
    }
}
