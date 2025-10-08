package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.content.Context;
import android.provider.Settings;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import java.io.IOException;
import kotlinx.coroutines.r3;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class u extends y2 implements f, pd4.d {
    public final kotlinx.coroutines.x0 A;
    public final r B;
    public g C;
    public boolean D;
    public int E;
    public int F;
    public int G;
    public final boolean H;

    public u(Context context, no1.c cVar, JSONObject jSONObject, int i16, int i17) {
        super(context, cVar, jSONObject);
        this.A = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
        this.B = new r(i16, i17);
        this.E = 1;
        this.H = true;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean A() {
        return false;
    }

    public final boolean E(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("camera", "back");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraVideoView", "camera:" + strOptString, null);
            if (kotlin.jvm.internal.o.b(strOptString, "back")) {
                return false;
            }
        }
        return true;
    }

    public final void F() {
        g gVar = this.C;
        if (gVar != null) {
            int sameLayerSurfaceWidth = getSameLayerSurfaceWidth();
            int sameLayerSurfaceHeight = getSameLayerSurfaceHeight();
            z71.j jVar = (z71.j) gVar;
            if (jVar.f442318o == sameLayerSurfaceWidth && jVar.f442319p == sameLayerSurfaceHeight) {
                return;
            }
            jVar.f442318o = sameLayerSurfaceWidth;
            jVar.f442319p = sameLayerSurfaceHeight;
            jVar.s();
        }
    }

    @Override // pd4.d
    public void d(int i16) {
        if (Settings.System.getInt(getContext().getContentResolver(), "accelerometer_rotation", 0) != 0) {
            no1.h.a(i16, this.B.f335673d);
            this.E = i16;
            F();
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraVideoView", "uint, viewId:" + getViewId() + ", openId:" + getOpenId() + ", memberId:" + getMemberId(), null);
        r rVar = this.B;
        rVar.i();
        rVar.getClass();
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void m(JSONObject data) throws IOException {
        kotlin.jvm.internal.o.g(data, "data");
        if (this.H) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraVideoView", "update, viewId:" + getViewId() + ", openId:" + getOpenId() + ", memberId:" + getMemberId() + ", data:" + data, null);
            boolean zE = E(data);
            if (zE != this.D) {
                this.D = zE;
                this.B.a();
            }
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void o(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoiceCameraVideoView", "init: " + data, null);
        this.f90707h = data.optInt("viewId");
        this.D = E(data);
        String strOptString = data.optString(V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT, "fill");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3143043) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && strOptString.equals("contain")) {
                        this.f90717u = 1;
                    }
                } else if (strOptString.equals("cover")) {
                    this.f90717u = 2;
                }
            } else if (strOptString.equals("fill")) {
                this.f90717u = 0;
            }
        }
        this.B.e(this, this.D);
        kotlinx.coroutines.l.d(this.A, null, null, new t(getMemberId() + "_video", this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean q(int i16, int i17) {
        return this.B.o(i16, i17);
    }

    public void setSameLayerCallback(g gVar) {
        this.C = gVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean v() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0041  */
    @Override // pd4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(byte[] r7, long r8, int r10, int r11, int r12, int r13, double r14) {
        /*
            r6 = this;
            java.lang.String r8 = "pBuffer"
            kotlin.jvm.internal.o.g(r7, r8)
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2 r8 = com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2.INSTANCE
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.v2 r9 = r8.f90566h
            monitor-enter(r9)
            boolean r13 = r9.f90683c     // Catch: java.lang.Throwable -> L52
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L52
            if (r13 != 0) goto L10
            return
        L10:
            int r9 = r6.F
            if (r9 != r10) goto L18
            int r9 = r6.G
            if (r9 == r11) goto L1f
        L18:
            r6.F = r10
            r6.G = r11
            r6.F()
        L1f:
            int r9 = r6.E
            if (r9 == 0) goto L41
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.r r13 = r6.B
            r14 = 1
            r15 = 90
            if (r9 == r14) goto L39
            r14 = 2
            if (r9 == r14) goto L36
            r14 = 3
            if (r9 == r14) goto L31
            goto L41
        L31:
            int r9 = r13.f335686t
            if (r9 != r15) goto L43
            goto L3e
        L36:
            int r12 = r12 + 512
            goto L3e
        L39:
            int r9 = r13.f335686t
            if (r9 != r15) goto L3e
            goto L43
        L3e:
            int r12 = r12 + 1024
            goto L43
        L41:
            int r12 = r12 + 512
        L43:
            r2 = r12
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.v1 r9 = new com.tencent.mm.plugin.cloudvoip.cloudvoice.service.v1
            r0 = r9
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8.m(r9)
            return
        L52:
            r7 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L52
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.u.w(byte[], long, int, int, int, int, double):void");
    }
}
