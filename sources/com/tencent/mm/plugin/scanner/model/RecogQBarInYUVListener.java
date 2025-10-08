package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.RequestRecogQBarInYuvEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.or;

@Deprecated
/* loaded from: classes9.dex */
public class RecogQBarInYUVListener extends IListener<RequestRecogQBarInYuvEvent> {

    /* renamed from: d, reason: collision with root package name */
    public boolean f149443d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.facedetect.model.u0 f149444e;

    public RecogQBarInYUVListener() {
        super(com.tencent.mm.app.b0.f50648d);
        this.f149443d = false;
        this.f149444e = null;
        this.__eventId = 1252797776;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        or orVar = ((RequestRecogQBarInYuvEvent) iEvent).f52045g;
        com.tencent.mm.plugin.facedetect.model.u0 u0Var = orVar.f213786d;
        if (!this.f149443d || u0Var == null) {
            this.f149444e = u0Var;
            this.f149443d = true;
            int i16 = orVar.f213784b;
            int i17 = orVar.f213785c;
            byte[] bArr = orVar.f213783a;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Integer.valueOf(i17);
            objArr[2] = Integer.valueOf(bArr != null ? bArr.length : 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarInYUVListener", "hy: request scanning width: %d, height: %d, yuvLen: %d", objArr);
            Bitmap bitmapE = com.tencent.mm.sdk.platformtools.x.E(bArr, i16, i17, null);
            if (bitmapE != null) {
                gc5.z zVarB = ic5.a.b(bitmapE, new int[2]);
                if (zVarB != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarInYUVListener", "decode success", null);
                    com.tencent.mm.plugin.facedetect.model.u0 u0Var2 = this.f149444e;
                    if (u0Var2 != null) {
                        ((cz1.k) u0Var2).a(zVarB.f237465f, com.tencent.mm.plugin.scanner.i1.a(zVarB.f237464e), -1);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarInYUVListener", "decode failed", null);
                    ((cz1.k) this.f149444e).a("", -2, -1);
                }
            }
            this.f149443d = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecogQBarInYUVListener", "hy: is decoding. direct return", null);
            ((cz1.k) u0Var).a("", -1, -1);
        }
        return false;
    }
}
