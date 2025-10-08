package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class r extends qd4.b {
    @Override // qd4.b
    public void g() {
        try {
            vn.d1 d1Var = this.f335676g;
            if (d1Var == null || !this.f335680n) {
                return;
            }
            d1Var.g(this.I);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoiceCameraRender", e16, "setPreviewCallback error: %s", e16.getMessage());
        }
    }

    @Override // qd4.b
    public void l() {
    }

    public boolean m() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraRender", "startPreview", null);
        try {
            pd4.d dVar = this.f335687u;
            if (dVar != null) {
                dVar.s(16);
            }
            g();
            this.f335676g.k();
            pd4.d dVar2 = this.f335687u;
            if (dVar2 != null) {
                dVar2.s(21);
            }
            Camera.Parameters parametersC = this.f335676g.c();
            this.f335677h = parametersC;
            Camera.Size previewSize = parametersC.getPreviewSize();
            if (nd4.b0.f310395l) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(this.f335676g.f384765b, cameraInfo);
                this.B = cameraInfo.orientation;
            }
            if (previewSize != null) {
                int i16 = previewSize.width;
                int i17 = previewSize.height;
                this.f335678i = new vn.q1(i16, i17);
                this.f335687u.Z(i16, i17);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraRender", "Camera Open Success, preview available : w,h:" + previewSize.width + "," + previewSize.height, null);
            }
            this.f335688v = true;
            return true;
        } catch (Exception e16) {
            pd4.d dVar3 = this.f335687u;
            if (dVar3 != null) {
                dVar3.s(2);
            }
            this.f335688v = false;
            this.f335675f = 1;
            pd4.d dVar4 = this.f335687u;
            if (dVar4 != null) {
                dVar4.r();
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoiceCameraRender", "startPreview:error" + e16.toString(), null);
            return false;
        }
    }

    public boolean n() {
        vn.d1 d1Var;
        if (!this.f335688v || (d1Var = this.f335676g) == null) {
            return true;
        }
        this.f335689w = false;
        if (!d1Var.f384766c) {
            this.f335676g.g(null);
        }
        try {
            pd4.d dVar = this.f335687u;
            if (dVar != null) {
                dVar.s(17);
            }
            this.f335676g.l();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoiceCameraRender", "stopPreview:error" + e16.toString(), null);
        }
        this.f335688v = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraRender", "stopPreview", null);
        return true;
    }

    public boolean o(int i16, int i17) {
        if (!this.f335673d ? pd4.e.f326674a.f335700h == null : pd4.e.f326674a.f335699g == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraRender", "switchPreviewSize w:%d, h:%d, mSize.w:%d, mSize.h:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f335678i.f384902a), Integer.valueOf(this.f335678i.f384903b));
        vn.q1 q1Var = this.f335678i;
        try {
            vn.q1 q1VarB = qd4.b.b(this.f335676g, i16, i17);
            int i18 = q1VarB.f384902a;
            int i19 = q1VarB.f384903b;
            if (i18 / i19 != i16 / i17) {
                return false;
            }
            int i26 = q1Var.f384902a;
            vn.q1 q1Var2 = this.f335678i;
            if (i26 == q1Var2.f384902a && i19 == q1Var2.f384903b) {
                return false;
            }
            n();
            j(this.f335676g, i18, i19);
            k(this.f335676g, this.f335673d);
            Camera.Parameters parametersC = this.f335676g.c();
            this.f335677h = parametersC;
            Camera.Size previewSize = parametersC.getPreviewSize();
            if (previewSize != null) {
                this.f335678i = new vn.q1(previewSize.width, previewSize.height);
            }
            m();
            this.f335692z = i16;
            this.A = i17;
            vn.q1 q1Var3 = this.f335678i;
            return (q1Var3 == null || q1Var3 == q1Var) ? false : true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoiceCameraRender", e16, "switchPreviewSize", new Object[0]);
            if (q1Var != null) {
                try {
                    n();
                    this.f335688v = false;
                    j(this.f335676g, q1Var.f384902a, q1Var.f384903b);
                    m();
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoiceCameraRender", "boom in recovery camera preview", null);
                }
            }
            return false;
        }
    }
}
