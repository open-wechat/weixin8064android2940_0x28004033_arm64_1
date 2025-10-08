package v63;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class k implements Camera.AutoFocusCallback {

    /* renamed from: d */
    public final /* synthetic */ n f379394d;

    public k(n nVar) {
        this.f379394d = nVar;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        l lVar = this.f379394d.C;
        n.R = true;
    }
}
