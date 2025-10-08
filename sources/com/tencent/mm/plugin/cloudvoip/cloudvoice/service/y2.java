package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.text.TextPaint;
import android.util.Size;
import android.view.TextureView;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.base.MMTextureView;
import java.util.Timer;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class y2 extends MMTextureView implements d, h, TextureView.SurfaceTextureListener, uo1.c {

    /* renamed from: h */
    public int f90707h;

    /* renamed from: i */
    public final String f90708i;

    /* renamed from: m */
    public int f90709m;

    /* renamed from: n */
    public int f90710n;

    /* renamed from: o */
    public int f90711o;

    /* renamed from: p */
    public int f90712p;

    /* renamed from: q */
    public int f90713q;

    /* renamed from: r */
    public final q3 f90714r;

    /* renamed from: s */
    public Timer f90715s;

    /* renamed from: t */
    public boolean f90716t;

    /* renamed from: u */
    public int f90717u;

    /* renamed from: v */
    public boolean f90718v;

    /* renamed from: w */
    public boolean f90719w;

    /* renamed from: x */
    public int f90720x;

    /* renamed from: y */
    public Size f90721y;

    /* renamed from: z */
    public c f90722z;

    public y2(Context context, no1.c cVar, JSONObject jSONObject) {
        super(context);
        this.f90707h = 0;
        this.f90708i = "";
        this.f90709m = -1;
        this.f90712p = 0;
        this.f90713q = 0;
        this.f90716t = false;
        this.f90717u = 0;
        this.f90718v = false;
        this.f90719w = false;
        this.f90720x = 0;
        this.f90721y = new Size(0, 0);
        this.f90722z = null;
        this.f90709m = cVar.f312986a;
        this.f90708i = cVar.f312987b;
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setFilterBitmap(false);
        setSurfaceTextureListener(this);
        m(jSONObject);
        if (jSONObject.optBoolean("debug", false)) {
            TextPaint textPaint = new TextPaint();
            textPaint.setColor(-65536);
            textPaint.setTextSize(25.0f);
            textPaint.setAntiAlias(true);
            this.f90716t = false;
            this.f90715s = new Timer("CloudVoIP_video_info");
            this.f90714r = new q3();
            if (this.f90715s == null || this.f90716t) {
                return;
            }
            this.f90716t = true;
            this.f90715s.schedule(new x2(this), 1000L, 1000L);
        }
    }

    public boolean A() {
        return this.f90719w;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "enter full screen to direction %s", Integer.valueOf(i16));
        c cVar = this.f90722z;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVideoView", "enter full screen: full screen delegate is null", null);
        } else {
            cVar.c(i16);
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicHeight() {
        int i16 = this.f90713q;
        return i16 > 0 ? i16 : zc1.z.d(getHeight());
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getLogicWidth() {
        int i16 = this.f90712p;
        return i16 > 0 ? i16 : zc1.z.d(getWidth());
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getMemberId() {
        return this.f90709m;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public String getOpenId() {
        return this.f90708i;
    }

    public int getRenderRotation() {
        return this.f90720x;
    }

    public Size getRenderSize() {
        return this.f90721y;
    }

    public Object getRenderTarget() {
        return getSurfaceTexture();
    }

    public int getSameLayerSurfaceHeight() {
        return this.f90711o;
    }

    public int getSameLayerSurfaceWidth() {
        return this.f90710n;
    }

    public int getScaleType() {
        return this.f90717u;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public int getViewId() {
        return this.f90707h;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void h(int i16) {
        if (i16 == this.f90709m) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "updateMemberId, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", memberId:[" + this.f90709m + "->" + i16 + "]", null);
        this.f90709m = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void i() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "exit full screen", null);
        c cVar = this.f90722z;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceVideoView", "exit full screen: full screen delegate is null", null);
        } else {
            cVar.i();
        }
    }

    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "uint, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", memberId:" + this.f90709m, null);
        synchronized (this) {
        }
    }

    public void m(JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "update, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", memberId:" + this.f90709m + ", data:" + jSONObject.toString(), null);
        k();
        o(jSONObject);
    }

    public void o(JSONObject jSONObject) {
        this.f90707h = jSONObject.optInt("viewId");
        String strOptString = jSONObject.optString(V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT, "fill");
        if (strOptString.equals("fill")) {
            this.f90717u = 0;
        } else if (strOptString.equals("contain")) {
            this.f90717u = 1;
        } else if (strOptString.equals("cover")) {
            this.f90717u = 2;
        }
        String strOptString2 = jSONObject.optString("type", "camera");
        if (strOptString2.equals("video")) {
            this.f90718v = true;
        } else if (strOptString2.equals("screen")) {
            this.f90719w = true;
        }
        int iOptInt = jSONObject.optInt("rotation", 0);
        if (iOptInt == 0 || iOptInt == 90 || iOptInt == 180 || iOptInt == 270) {
            this.f90720x = iOptInt;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "init, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", memberId:" + this.f90709m + ", data:" + jSONObject.toString(), null);
        synchronized (this) {
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("onSurfaceTextureAvailable, surface:");
        sb6.append(surfaceTexture == null ? "isNull" : "nonNull");
        sb6.append(", viewId:");
        sb6.append(this.f90707h);
        sb6.append(", openId:");
        sb6.append(this.f90708i);
        sb6.append(", mId:");
        sb6.append(this.f90709m);
        sb6.append(", width:");
        sb6.append(i16);
        sb6.append(", height:");
        sb6.append(i17);
        sb6.append(", size: [");
        sb6.append(getWidth());
        sb6.append(",");
        sb6.append(getHeight());
        sb6.append("]");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", sb6.toString(), null);
        C();
        this.f90721y = new Size(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "onSurfaceTextureDestroyed, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", mId:" + this.f90709m, null);
        Timer timer = this.f90715s;
        if (timer != null) {
            timer.cancel();
            this.f90715s = null;
        }
        q3 q3Var = this.f90714r;
        if (q3Var == null) {
            return false;
        }
        q3Var.removeCallbacksAndMessages(null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoView", "onSurfaceTextureSizeChanged, viewId:" + this.f90707h + ", openId:" + this.f90708i + ", mId:" + this.f90709m + ", width:" + i16 + ", height:" + i17 + ", size: [" + getWidth() + "," + getHeight() + "]", null);
        this.f90721y = new Size(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public boolean q(int i16, int i17) {
        return false;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public void setFullScreenDelegate(c cVar) {
        this.f90722z = cVar;
    }

    public void setScreenOri(int i16) {
    }

    public boolean v() {
        return this.f90718v;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d
    public boolean y() {
        return this instanceof u;
    }
}
