package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.content.Context;
import android.provider.Settings;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.plugin.voip.video.OpenGlView;
import com.tencent.mm.plugin.voip.video.camera.prev.CaptureView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class n0 extends RelativeLayout implements d, pd4.d {

    /* renamed from: d */
    public int f90508d;

    /* renamed from: e */
    public final String f90509e;

    /* renamed from: f */
    public int f90510f;

    /* renamed from: g */
    public int f90511g;

    /* renamed from: h */
    public final r f90512h;

    /* renamed from: i */
    public final CaptureView f90513i;

    /* renamed from: m */
    public final OpenGlRender f90514m;

    /* renamed from: n */
    public final OpenGlView f90515n;

    /* renamed from: o */
    public final boolean f90516o;

    /* renamed from: p */
    public boolean f90517p;

    /* renamed from: q */
    public int f90518q;

    /* renamed from: r */
    public int f90519r;

    /* renamed from: s */
    public c f90520s;

    public n0(Context context, no1.c cVar, int i16, int i17) {
        super(context);
        this.f90508d = 0;
        this.f90509e = "";
        this.f90510f = -1;
        this.f90511g = 0;
        this.f90512h = null;
        this.f90517p = false;
        this.f90518q = 0;
        this.f90519r = 0;
        this.f90520s = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "anlin OpenVoiceOpenGlView: mWidth: " + i16 + ", height: " + i17, null);
        this.f90512h = new r(i16, i17);
        this.f90510f = cVar.f312986a;
        this.f90509e = cVar.f312987b;
        OpenGlView openGlView = new OpenGlView(context);
        this.f90515n = openGlView;
        OpenGlRender openGlRender = new OpenGlRender(openGlView, null, 0);
        this.f90514m = openGlRender;
        this.f90516o = true;
        openGlView.setRenderer(openGlRender);
        openGlView.setRenderMode(0);
        addView(openGlView);
        CaptureView captureView = new CaptureView(context);
        this.f90513i = captureView;
        addView(captureView, new RelativeLayout.LayoutParams(1, 1));
        captureView.setVisibility(0);
        captureView.setAlpha(0.0f);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean A() {
        return false;
    }

    public float[] a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("position"));
            float fH = zc1.z.h(jSONObject2, "left", 0.0f);
            float fH2 = zc1.z.h(jSONObject2, "top", 0.0f);
            float fH3 = zc1.z.h(jSONObject2, "width", 0.0f);
            float fH4 = zc1.z.h(jSONObject2, "height", 0.0f);
            int iOptInt = jSONObject.optInt("zIndex", 0);
            try {
                this.f90518q = (int) jSONObject2.optDouble("width", 0.0d);
                this.f90519r = (int) jSONObject2.optDouble("height", 0.0d);
            } catch (Exception unused) {
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "w:%f, h:%f, logicWidth:%d, logicHeight:%d", Float.valueOf(fH3), Float.valueOf(fH4), Integer.valueOf(this.f90518q), Integer.valueOf(this.f90519r));
            return new float[]{fH, fH2, fH3, fH4, iOptInt};
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "enter full screen to direction %s", Integer.valueOf(i16));
        c cVar = this.f90520s;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "enter full screen: full screen delegate is null", null);
        } else {
            cVar.c(i16);
        }
    }

    @Override // pd4.d
    public void d(int i16) {
        if (Settings.System.getInt(getContext().getContentResolver(), "accelerometer_rotation", 0) != 0) {
            no1.h.a(i16, this.f90512h.f335673d);
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicHeight() {
        int i16 = this.f90519r;
        return i16 > 0 ? i16 : zc1.z.d(getHeight());
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicWidth() {
        int i16 = this.f90518q;
        return i16 > 0 ? i16 : zc1.z.d(getWidth());
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getMemberId() {
        return this.f90510f;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public String getOpenId() {
        return this.f90509e;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getViewId() {
        return this.f90508d;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void h(int i16) {
        if (i16 == this.f90510f) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "updateMemberId, viewId:" + this.f90508d + ", openId:" + this.f90509e + ", memberId:[" + this.f90510f + "->" + i16 + "]", null);
        this.f90510f = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void i() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "exit full screen", null);
        c cVar = this.f90520s;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "exit full screen: full screen delegate is null", null);
        } else {
            cVar.i();
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "uint, viewId:" + this.f90508d + ", openId:" + this.f90509e + ", memberId:" + this.f90510f, null);
        this.f90512h.i();
        this.f90512h.getClass();
        OpenGlRender openGlRender = this.f90514m;
        WeakReference weakReference = openGlRender.f167015e;
        if (weakReference != null && weakReference.get() != null) {
            OpenGlView openGlView = (OpenGlView) openGlRender.f167015e.get();
            com.tencent.mm.sdk.platformtools.m2.o("OpenGlRender", "releaseSurfaceTexture:%s", openGlView);
            openGlView.b(new od4.s(openGlRender));
            Object obj = OpenGlRender.E;
            synchronized (obj) {
                try {
                    obj.wait(100L);
                    com.tencent.mm.sdk.platformtools.m2.j("OpenGlRender", "releaseSurfaceTexture wait finish", null);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("OpenGlRender", e16, "", new Object[0]);
                }
            }
        }
        this.f90514m.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0076  */
    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(org.json.JSONObject r10) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "back"
            java.lang.String r1 = "camera:"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "update, viewId:"
            r2.<init>(r3)
            int r3 = r9.f90508d
            r2.append(r3)
            java.lang.String r3 = ", openId:"
            r2.append(r3)
            java.lang.String r3 = r9.f90509e
            r2.append(r3)
            java.lang.String r3 = ", memberId:"
            r2.append(r3)
            int r3 = r9.f90510f
            r2.append(r3)
            java.lang.String r3 = ", data:"
            r2.append(r3)
            java.lang.String r3 = r10.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.OpenVoice.OpenVoiceOpenGlView"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            float[] r2 = r9.a(r10)     // Catch: org.json.JSONException -> Lb7
            if (r2 == 0) goto L50
            com.tencent.mm.plugin.voip.video.OpenGlView r5 = r9.f90515n     // Catch: org.json.JSONException -> Lb7
            android.graphics.SurfaceTexture r6 = com.tencent.mm.plugin.voip.model.v2protocal.f166781r2     // Catch: org.json.JSONException -> Lb7
            r7 = 2
            r7 = r2[r7]     // Catch: org.json.JSONException -> Lb7
            int r7 = (int) r7     // Catch: org.json.JSONException -> Lb7
            r8 = 3
            r2 = r2[r8]     // Catch: org.json.JSONException -> Lb7
            int r2 = (int) r2     // Catch: org.json.JSONException -> Lb7
            r5.onSurfaceTextureSizeChanged(r6, r7, r2)     // Catch: org.json.JSONException -> Lb7
        L50:
            java.lang.String r2 = "config"
            org.json.JSONObject r10 = r10.optJSONObject(r2)     // Catch: org.json.JSONException -> Lb7
            r2 = 1
            if (r10 == 0) goto L76
            java.lang.String r5 = "camera"
            java.lang.String r10 = r10.optString(r5, r0)     // Catch: org.json.JSONException -> Lb7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lb7
            r5.<init>(r1)     // Catch: org.json.JSONException -> Lb7
            r5.append(r10)     // Catch: org.json.JSONException -> Lb7
            java.lang.String r1 = r5.toString()     // Catch: org.json.JSONException -> Lb7
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)     // Catch: org.json.JSONException -> Lb7
            boolean r10 = r10.equals(r0)     // Catch: org.json.JSONException -> Lb7
            if (r10 == 0) goto L76
            r10 = 0
            goto L77
        L76:
            r10 = r2
        L77:
            boolean r0 = r9.f90517p     // Catch: org.json.JSONException -> Lb7
            if (r10 == r0) goto Lc1
            r9.f90517p = r10     // Catch: org.json.JSONException -> Lb7
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.r r10 = r9.f90512h     // Catch: org.json.JSONException -> Lb7
            r10.a()     // Catch: org.json.JSONException -> Lb7
            com.tencent.mm.plugin.voip.video.OpenGlRender r10 = r9.f90514m     // Catch: org.json.JSONException -> Lb7
            boolean r0 = r10.f167028r     // Catch: org.json.JSONException -> Lb7
            if (r0 == 0) goto Lc1
            wm4.k4 r0 = r10.f167024n     // Catch: org.json.JSONException -> Lb7
            if (r0 != 0) goto L8d
            goto Lc1
        L8d:
            int r0 = r10.f167026p     // Catch: org.json.JSONException -> Lb7
            if (r0 == 0) goto Lc1
            int r0 = r10.f167027q     // Catch: org.json.JSONException -> Lb7
            if (r0 != 0) goto L96
            goto Lc1
        L96:
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch     // Catch: org.json.JSONException -> Lb7
            r0.<init>(r2)     // Catch: org.json.JSONException -> Lb7
            java.lang.ref.WeakReference r1 = r10.f167015e     // Catch: org.json.JSONException -> Lb7
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r1.get()     // Catch: org.json.JSONException -> Lb7
            com.tencent.mm.plugin.voip.video.OpenGlView r1 = (com.tencent.mm.plugin.voip.video.OpenGlView) r1     // Catch: org.json.JSONException -> Lb7
            if (r1 == 0) goto Laf
            od4.t r2 = new od4.t     // Catch: org.json.JSONException -> Lb7
            r2.<init>(r10, r0)     // Catch: org.json.JSONException -> Lb7
            r1.b(r2)     // Catch: org.json.JSONException -> Lb7
        Laf:
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS     // Catch: org.json.JSONException -> Lb7 java.lang.InterruptedException -> Lc1
            r1 = 2
            r0.await(r1, r10)     // Catch: org.json.JSONException -> Lb7 java.lang.InterruptedException -> Lc1
            goto Lc1
        Lb7:
            r10 = move-exception
            java.lang.String r0 = "parse position error. Exception :%s"
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r10)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.n0.m(org.json.JSONObject):void");
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void o(JSONObject jSONObject) throws IOException {
        this.f90508d = jSONObject.optInt("viewId");
        this.f90517p = true;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("camera", "back");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "camera:" + strOptString, null);
            if (strOptString.equals("back")) {
                this.f90517p = false;
            }
        }
        boolean z16 = this.f90517p;
        r rVar = this.f90512h;
        rVar.e(this, z16);
        CaptureView captureView = this.f90513i;
        if (captureView != null) {
            rVar.f335682p = captureView;
            captureView.setSurfaceChangeCallback(rVar);
            rVar.f335681o = true;
        }
        rVar.h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "init, viewId:" + this.f90508d + ", openId:" + this.f90509e + ", memberId:" + this.f90510f + ", data:" + jSONObject.toString(), null);
        td4.e.b().f363757d = new m0(this);
        try {
            float[] fArrA = a(jSONObject);
            if (fArrA != null) {
                this.f90515n.f((int) fArrA[2], (int) fArrA[3]);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "parse position error. Exception :%s", e16);
        }
        OpenGlRender openGlRender = this.f90514m;
        openGlRender.f167012b = true;
        openGlRender.j();
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean q(int i16, int i17) {
        return this.f90512h.o(i16, i17);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void setFullScreenDelegate(c cVar) {
        this.f90520s = cVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean v() {
        return false;
    }

    @Override // pd4.d
    public void w(byte[] bArr, long j16, int i16, int i17, int i18, int i19, double d16) throws InterruptedException {
        boolean z16;
        int i26;
        int i27;
        OpenGlView openGlView;
        int i28 = this.f90511g;
        this.f90511g = i28 + 1;
        if (i28 % 50 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceOpenGlView", "onFrameDataReady, w:" + i16 + ",h:" + i17 + ",format:" + i18 + ",len:" + bArr.length + ",size:" + j16 + ",rotate:" + i19 + ",time:" + d16, null);
        }
        v2 v2Var = o2.INSTANCE.f90566h;
        synchronized (v2Var) {
            z16 = v2Var.f90683c;
        }
        if (z16) {
            int i29 = OpenGlRender.B;
            OpenGlRender openGlRender = this.f90514m;
            if (openGlRender.f167028r && openGlRender.f167024n != null && bArr.length >= i16 * i17) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                openGlRender.f167025o = bArr;
                WeakReference weakReference = openGlRender.f167015e;
                if (weakReference != null && (openGlView = (OpenGlView) weakReference.get()) != null) {
                    openGlView.b(new od4.u(openGlRender, i16, i17, 0, countDownLatch));
                }
                try {
                    countDownLatch.await(2L, TimeUnit.SECONDS);
                } catch (InterruptedException unused) {
                }
            }
            o2 o2Var = o2.INSTANCE;
            o2Var.getClass();
            o2Var.m(new v1(o2Var, i18 + i19, i16, i17, bArr));
            r rVar = this.f90512h;
            if (rVar.f335673d) {
                int i36 = OpenGlRender.B;
                i26 = 16;
            } else {
                i26 = 0;
            }
            if (rVar.f335674e) {
                int i37 = OpenGlRender.B;
                i27 = 12;
            } else {
                int i38 = OpenGlRender.B;
                i27 = 4;
            }
            this.f90514m.c(bArr, i16, i17, i26 + 3 + i27, true, 3);
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean y() {
        return true;
    }
}
