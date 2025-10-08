package com.tencent.mm.plugin.flash;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import vn.d1;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f128866d;

    public a0(d0 d0Var) {
        this.f128866d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f128866d;
        d0Var.getClass();
        m2.j("MicroMsg.FaceFlashManagerCamera", "closeCamera start", null);
        com.tencent.mm.plugin.facedetect.model.v.b().d(d0Var.f129018r);
        d1 d1Var = d0Var.f129004d;
        if (d1Var != null) {
            try {
                if (d0Var.f129011k) {
                    d0Var.f129011k = false;
                    d1Var.l();
                    d0Var.f129004d.g(null);
                    m2.j("MicroMsg.FaceFlashManagerCamera", "stop preview, not previewing", null);
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.FaceFlashManagerCamera", "Error setting camera preview: " + e16.getMessage(), null);
            }
            try {
                try {
                    d0Var.f129004d.g(null);
                    d0Var.f129004d.d();
                } catch (Exception e17) {
                    m2.j("MicroMsg.FaceFlashManagerCamera", "Error setting camera preview: " + e17.getMessage(), null);
                }
            } finally {
                d0Var.f129004d = null;
            }
        }
        m2.j("MicroMsg.FaceFlashManagerCamera", "closeCamera end", null);
        if (d0Var.f129002b == null) {
            return;
        }
        q3 q3Var = d0Var.f129003c;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        m2.j("MicroMsg.FaceFlashManagerCamera", "stop camera thread", null);
        d0Var.f129002b.quitSafely();
        d0Var.f129002b = null;
        d0Var.f129003c = null;
        d0Var.f129017q = null;
        m2.j("MicroMsg.FaceFlashManagerCamera", "stop camera thread finish", null);
    }
}
