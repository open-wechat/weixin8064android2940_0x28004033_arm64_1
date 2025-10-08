package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class l implements a {
    public void a(Object o16) {
        kotlin.jvm.internal.o.g(o16, "o");
        OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
        OverlayWindowLifecycleOwner.mainHandler.post(new k(this, o16));
    }

    public void b(Object o16) {
        kotlin.jvm.internal.o.g(o16, "o");
        OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
        OverlayWindowLifecycleOwner.overlayViews.remove(o16);
        if (OverlayWindowLifecycleOwner.overlayViews.isEmpty()) {
            overlayWindowLifecycleOwner.turnOff();
        }
    }
}
