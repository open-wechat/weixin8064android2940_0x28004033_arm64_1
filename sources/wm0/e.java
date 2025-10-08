package wm0;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e implements Camera.AutoFocusCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f393532d;

    public e(i iVar) {
        this.f393532d = iVar;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z16, Camera camera) {
        String str;
        i iVar = this.f393532d;
        String str2 = iVar.f393536w;
        iVar.f393503e.f424791l = true;
        if (iVar.K) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
            if (parameters.getFocusMode() == null || (str = iVar.f393503e.f424792m) == null) {
                return;
            }
            parameters.setFocusMode(str);
            camera.setParameters(parameters);
        } catch (Exception unused) {
            m2.e(iVar.f393536w, "auto focus return while camera is release", null);
        }
    }
}
