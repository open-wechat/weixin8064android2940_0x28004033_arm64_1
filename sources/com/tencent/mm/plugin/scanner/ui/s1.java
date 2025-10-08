package com.tencent.mm.plugin.scanner.ui;

import android.hardware.Camera;
import com.tencent.stubs.logger.Log;

/* loaded from: classes11.dex */
public class s1 implements Camera.AutoFocusCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f150284d;

    public s1(t1 t1Var) {
        this.f150284d = t1Var;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "camera auto focus call back", null);
        t1 t1Var = this.f150284d;
        dn3.a aVar = t1Var.f150308d.f150006g;
        aVar.getClass();
        try {
            Camera camera2 = aVar.f422471a;
            if (camera2 != null) {
                camera2.cancelAutoFocus();
            }
        } catch (Exception e16) {
            Log.w(xc5.c.f422470q, "cancelAutoFocus " + e16.getMessage());
        }
        t1Var.f150308d.f150006g.u();
    }
}
