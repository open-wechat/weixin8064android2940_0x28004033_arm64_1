package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.autogen.events.GetIsSupportFaceEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.cg;

/* loaded from: classes.dex */
public class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetIsSupportFaceEvent getIsSupportFaceEvent = (GetIsSupportFaceEvent) iEvent;
        boolean z16 = false;
        if (getIsSupportFaceEvent == null) {
            m2.e("MicroMsg.FaceGetIsSupportListener", "hy: event is null", null);
            return false;
        }
        y yVar = y.INSTANCE;
        boolean zHasSystemFeature = a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.camera.front");
        boolean zC = s0.c(true);
        cg cgVar = getIsSupportFaceEvent.f51747g;
        if (!zHasSystemFeature) {
            cgVar.f212494b = 10001;
            cgVar.f212495c = "No front camera";
            lq2.c.e(10001, "No front camera");
        } else if (zC) {
            if (!oj.A() || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_face_flash_enable_pad, true)) {
                cgVar.f212495c = "ok";
                lq2.c.e(0, "ok");
            } else {
                cgVar.f212494b = CodecError.CONFIG_SURFACE_NULL;
                cgVar.f212495c = "Not support pad";
                lq2.c.e(CodecError.CONFIG_SURFACE_NOT_VALID, "Not support pad");
            }
        } else {
            cgVar.f212494b = 10002;
            cgVar.f212495c = "No necessary model found";
            lq2.c.e(10002, "No necessary model found");
        }
        cgVar.f212496d = 1;
        if (zHasSystemFeature && zC) {
            z16 = true;
        }
        cgVar.f212493a = z16;
        return true;
    }
}
