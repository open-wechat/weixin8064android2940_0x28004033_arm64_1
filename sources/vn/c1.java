package vn;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class c1 implements Camera.AutoFocusCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Camera.AutoFocusCallback f384753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f384754e;

    public c1(d1 d1Var, Camera.AutoFocusCallback autoFocusCallback) {
        this.f384754e = d1Var;
        this.f384753d = autoFocusCallback;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        if (this.f384754e.f384766c) {
            return;
        }
        this.f384753d.onAutoFocus(z16, camera);
    }
}
