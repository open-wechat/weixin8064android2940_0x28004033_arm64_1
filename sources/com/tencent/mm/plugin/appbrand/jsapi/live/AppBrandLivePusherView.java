package com.tencent.mm.plugin.appbrand.jsapi.live;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.WindowManager;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.utils.g4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.ui.TXCloudVideoView;
import f51.d;
import java.util.HashMap;
import o51.g;
import o51.h;
import o51.i;
import o51.j;
import o51.k1;
import o51.l;
import o51.l0;
import o51.o0;
import o51.q1;
import o51.u0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AppBrandLivePusherView extends TXCloudVideoView {

    /* renamed from: d */
    public g4 f76734d;

    /* renamed from: e */
    public final Handler f76735e;

    /* renamed from: f */
    public int f76736f;

    /* renamed from: g */
    public final h f76737g;

    /* renamed from: h */
    public String f76738h;

    /* renamed from: i */
    public l f76739i;

    /* renamed from: m */
    public ITXLivePushListener f76740m;

    /* renamed from: n */
    public j f76741n;

    /* renamed from: o */
    public i f76742o;

    public AppBrandLivePusherView(Context context) {
        super(context);
        this.f76735e = new Handler(getContext().getMainLooper());
        this.f76736f = 0;
        this.f76737g = new h(this);
        this.f76738h = "";
        b(context);
    }

    public int getRotationAngle() {
        return ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public final void b(Context context) {
        this.f76739i = new q1(context);
        setBackgroundColor(-16777216);
        g4 g4Var = new g4(getContext(), new g(this));
        this.f76734d = g4Var;
        g4Var.enable();
        c(getRotationAngle());
    }

    public final boolean c(int i16) {
        if (i16 == this.f76736f) {
            return false;
        }
        this.f76736f = i16;
        m2.j("MicroMsg.AppBrandLivePusherView", "orientation changed senorAngle = " + i16, null);
        this.f76739i.m(i16);
        return true;
    }

    public void d(d dVar, int i16, String str, HashMap map) throws JSONException {
        m2.s("MicroMsg.AppBrandLivePusherView", "onError code:%d msg:%s", Integer.valueOf(i16), str);
        i iVar = this.f76742o;
        if (iVar != null) {
            o0 o0Var = (o0) iVar;
            o0Var.getClass();
            m2.j("MicroMsg.JsApiInsertLivePusher", "onError, error:%s", Integer.valueOf(i16));
            u0 u0Var = new u0(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", dVar.f225937a);
                jSONObject.put("errCode", i16);
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("errMsg", str);
                jSONObject.put("livePusherId", o0Var.f316596a);
                if (map != null && !map.isEmpty()) {
                    jSONObject.put("data", new JSONObject(map));
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiInsertLivePusher", "onError fail", e16);
            }
            u0Var.f76779f = jSONObject.toString();
            o0Var.f316597b.j(u0Var, null);
        }
    }

    public void e() {
        k1 k1VarK = ((q1) this.f76739i).k();
        m2.j("MicroMsg.AppBrandLivePusherView", "onDestroy code:%d info:%s", Integer.valueOf(k1VarK.f316580a), k1VarK.f316581b);
        j jVar = this.f76741n;
        if (jVar != null) {
            l0 l0Var = (l0) jVar;
            x xVar = l0Var.f316584b;
            t tVar = l0Var.f316583a;
            tVar.l(xVar);
            tVar.r(l0Var.f316585c);
        }
    }

    public boolean f(String str, JSONObject jSONObject) {
        k1 k1VarG = ((q1) this.f76739i).g(str, jSONObject);
        m2.j("MicroMsg.AppBrandLivePusherView", "onOperate code:%d info:%s", Integer.valueOf(k1VarG.f316580a), k1VarG.f316581b);
        return k1VarG.f316580a == 0;
    }

    public void g(Bundle bundle) {
        k1 k1VarF = ((q1) this.f76739i).f(bundle);
        m2.j("MicroMsg.AppBrandLivePusherView", "onUpdate code:%d info:%s", Integer.valueOf(k1VarF.f316580a), k1VarF.f316581b);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getRotationAngle());
    }

    public void setAudioVolumeNotifyListener(TXLivePusher.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        ((q1) this.f76739i).l(iTXAudioVolumeEvaluationListener);
    }

    public void setBGMNotifyListener(TXLivePusher.OnBGMNotify onBGMNotify) {
        ((q1) this.f76739i).i(onBGMNotify);
    }

    public void setOnErrorListener(i iVar) {
        this.f76742o = iVar;
    }

    public void setOnExitListener(j jVar) {
        this.f76741n = jVar;
    }

    public void setOnPushEventListener(ITXLivePushListener iTXLivePushListener) {
        this.f76740m = iTXLivePushListener;
        ((q1) this.f76739i).setPushListener(iTXLivePushListener);
    }

    public void setSnapshotListener(TXLivePusher.ITXSnapshotListener iTXSnapshotListener) {
        ((q1) this.f76739i).d(iTXSnapshotListener);
    }

    public AppBrandLivePusherView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f76735e = new Handler(getContext().getMainLooper());
        this.f76736f = 0;
        this.f76737g = new h(this);
        this.f76738h = "";
        b(context);
    }
}
