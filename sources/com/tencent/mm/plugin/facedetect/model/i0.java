package com.tencent.mm.plugin.facedetect.model;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.autogen.events.RequestInternalFaceVerifyEvent;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.mr;
import dl.nr;

/* loaded from: classes.dex */
public class i0 extends com.tencent.mm.sdk.event.n {
    public i0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RequestInternalFaceVerifyEvent requestInternalFaceVerifyEvent = (RequestInternalFaceVerifyEvent) iEvent;
        boolean z16 = false;
        if (requestInternalFaceVerifyEvent == null) {
            return false;
        }
        y yVar = y.INSTANCE;
        mr mrVar = requestInternalFaceVerifyEvent.f52043g;
        Context context = mrVar.f213607a;
        Bundle bundle = mrVar.f213608b;
        int i16 = mrVar.f213609c;
        m2.j("MicroMsg.FaceDetectManager", "start wx internal face verify", null);
        if (context != null && bundle != null) {
            int i17 = FaceFlashPermissionUI.f129046m;
            bundle.putBoolean("face_permission_check", true);
            FaceFlashPermissionUI.L6(context, bundle, i16);
            z16 = true;
        }
        nr nrVar = requestInternalFaceVerifyEvent.f52044h;
        nrVar.f213699a = z16;
        if (!z16) {
            Bundle bundle2 = new Bundle();
            nrVar.f213700b = bundle2;
            bundle2.putInt("err_code", CodecError.FLUSH_CODECEXCEPTION);
            nrVar.f213700b.putString("err_msg", "face detect not support");
        }
        return true;
    }
}
