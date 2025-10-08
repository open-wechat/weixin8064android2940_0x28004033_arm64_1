package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f34165d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
        try {
            return new vi.a0(Class.forName("android.view.ViewRootImpl"), "mView");
        } catch (Throwable th6) {
            vi.j.d("Matrix.OverlayWindowLifecycleOwner", th6, "", new Object[0]);
            return null;
        }
    }
}
