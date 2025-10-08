package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.content.Context;
import android.provider.Settings;
import com.tencent.mm.plugin.voip.video.camera.prev.CaptureView;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class v extends CaptureView implements d, pd4.d {

    /* renamed from: h, reason: collision with root package name */
    public int f90667h;

    /* renamed from: i, reason: collision with root package name */
    public final String f90668i;

    /* renamed from: m, reason: collision with root package name */
    public int f90669m;

    /* renamed from: n, reason: collision with root package name */
    public int f90670n;

    /* renamed from: o, reason: collision with root package name */
    public final r f90671o;

    /* renamed from: p, reason: collision with root package name */
    public c f90672p;

    public v(Context context, no1.c cVar, int i16, int i17) {
        super(context);
        this.f90667h = 0;
        this.f90668i = "";
        this.f90669m = -1;
        this.f90670n = 0;
        this.f90671o = null;
        this.f90672p = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "anlin OpenVoiceCameraView: mWidth: " + i16 + ", height: " + i17, null);
        this.f90671o = new r(i16, i17);
        this.f90669m = cVar.f312986a;
        this.f90668i = cVar.f312987b;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean A() {
        return false;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "enter full screen to direction %s", Integer.valueOf(i16));
        c cVar = this.f90672p;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceCameraView", "enter full screen: full screen delegate is null", null);
        } else {
            cVar.c(i16);
        }
    }

    @Override // pd4.d
    public void d(int i16) {
        if (Settings.System.getInt(getContext().getContentResolver(), "accelerometer_rotation", 0) != 0) {
            no1.h.a(i16, this.f90671o.f335673d);
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicHeight() {
        return getHeight();
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicWidth() {
        return getWidth();
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getMemberId() {
        return this.f90669m;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public String getOpenId() {
        return this.f90668i;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getViewId() {
        return this.f90667h;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void h(int i16) {
        if (i16 == this.f90669m) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "updateMemberId, viewId:" + this.f90667h + ", openId:" + this.f90668i + ", memberId:[" + this.f90669m + "->" + i16 + "]", null);
        this.f90669m = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void i() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "exit full screen", null);
        c cVar = this.f90672p;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceCameraView", "exit full screen: full screen delegate is null", null);
        } else {
            cVar.i();
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "uint, viewId:" + this.f90667h + ", openId:" + this.f90668i + ", memberId:" + this.f90669m, null);
        r rVar = this.f90671o;
        rVar.i();
        rVar.getClass();
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void m(JSONObject jSONObject) throws IOException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "update, viewId:" + this.f90667h + ", openId:" + this.f90668i + ", memberId:" + this.f90669m + ", data:" + jSONObject.toString(), null);
        k();
        o(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(org.json.JSONObject r8) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.String r0 = "viewId"
            int r0 = r8.optInt(r0)
            r7.f90667h = r0
            java.lang.String r0 = "config"
            org.json.JSONObject r0 = r8.optJSONObject(r0)
            r1 = 1
            r2 = 0
            java.lang.String r3 = "MicroMsg.OpenVoice.OpenVoiceCameraView"
            if (r0 == 0) goto L36
            java.lang.String r4 = "camera"
            java.lang.String r5 = "back"
            java.lang.String r0 = r0.optString(r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "camera:"
            r4.<init>(r6)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L36
            r0 = 0
            goto L37
        L36:
            r0 = r1
        L37:
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.r r4 = r7.f90671o
            r4.e(r7, r0)
            r4.f335682p = r7
            r7.setSurfaceChangeCallback(r4)
            r4.f335681o = r1
            r4.h()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "init, viewId:"
            r0.<init>(r1)
            int r1 = r7.f90667h
            r0.append(r1)
            java.lang.String r1 = ", openId:"
            r0.append(r1)
            java.lang.String r1 = r7.f90668i
            r0.append(r1)
            java.lang.String r1 = ", memberId:"
            r0.append(r1)
            int r1 = r7.f90669m
            r0.append(r1)
            java.lang.String r1 = ", data:"
            r0.append(r1)
            java.lang.String r8 = r8.toString()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.v.o(org.json.JSONObject):void");
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean q(int i16, int i17) {
        return this.f90671o.o(i16, i17);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void setFullScreenDelegate(c cVar) {
        this.f90672p = cVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean v() {
        return false;
    }

    @Override // pd4.d
    public void w(byte[] bArr, long j16, int i16, int i17, int i18, int i19, double d16) {
        boolean z16;
        int i26 = this.f90670n;
        this.f90670n = i26 + 1;
        if (i26 % 50 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceCameraView", "onFrameDataReady, w:" + i16 + ",h:" + i17 + ",format:" + i18 + ",len:" + bArr.length + ",size:" + j16 + ",rotate:" + i19 + ",time:" + d16, null);
        }
        o2 o2Var = o2.INSTANCE;
        v2 v2Var = o2Var.f90566h;
        synchronized (v2Var) {
            z16 = v2Var.f90683c;
        }
        if (z16) {
            o2Var.m(new v1(o2Var, i18 + i19, i16, i17, bArr));
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean y() {
        return true;
    }
}
