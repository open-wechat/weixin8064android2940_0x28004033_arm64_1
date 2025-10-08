package com.tencent.mm.plugin.voipmp.platform;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import z75.a1;
import z75.t0;
import z75.z0;

/* loaded from: classes10.dex */
class ZIDL_GNpdI8iE4B extends ZidlBaseBridge implements f {

    /* renamed from: a, reason: collision with root package name */
    public g f167238a;

    private native void ZIDL_AX(long j16, long j17, boolean z16);

    public void ZIDL_AV(long j16, int i16) {
        f fVar;
        f fVar2;
        g gVar = this.f167238a;
        de4.x xVar = i16 != 0 ? i16 != 1 ? i16 != 2 ? null : de4.x.VoIPMPSystemAuthRequestTypeCamera : de4.x.VoIPMPSystemAuthRequestTypeMicrophone : de4.x.VoIPMPSystemAuthRequestTypeUnknown;
        a1 a1Var = (a1) gVar;
        a1Var.getClass();
        m2.j("voipmp.systemauth", "requestAsync ... (type=" + xVar + ')', null);
        int i17 = xVar == null ? -1 : z75.n0.f442625a[xVar.ordinal()];
        if (i17 == 1) {
            Context context = a3.f181960a;
            boolean zFa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new z0(a1Var, j16, context));
            m2.j("voipmp.systemauth", "check microphone (checkMicroPhone=" + zFa + ')', null);
            if (!zFa || (fVar = a1Var.f442571a) == null) {
                return;
            }
            ((ZIDL_GNpdI8iE4B) fVar).v(j16, true);
            return;
        }
        if (i17 != 2) {
            m2.e("voipmp.systemauth", "unknonw type", null);
            return;
        }
        Context context2 = a3.f181960a;
        boolean zFa2 = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context2, "android.permission.CAMERA", 19, "", "", new t0(a1Var, j16, context2));
        m2.j("voipmp.systemauth", "check camera (checkCamera=" + zFa2 + ')', null);
        if (!zFa2 || (fVar2 = a1Var.f442571a) == null) {
            return;
        }
        ((ZIDL_GNpdI8iE4B) fVar2).v(j16, true);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        g gVar = (g) obj;
        this.f167238a = gVar;
        a1 a1Var = (a1) gVar;
        a1Var.getClass();
        m2.j("voipmp.systemauth", "setCallback ... (callback=" + this + ')', null);
        a1Var.f442571a = this;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.f
    public void v(long j16, boolean z16) {
        ZIDL_AX(this.nativeHandler, j16, z16);
    }
}
