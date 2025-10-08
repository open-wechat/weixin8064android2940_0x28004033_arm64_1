package o51;

import android.content.Context;
import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterError;
import com.tencent.live2.jsplugin.player.V2TXLivePlayerJSAdapter;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tav.core.AssetExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class p1 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final V2TXLivePlayerJSAdapter f316603a;

    /* renamed from: b, reason: collision with root package name */
    public ITXLivePlayListener f316604b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f316605c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f316606d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f316607e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f316608f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f316609g = false;

    public p1(Context context) {
        this.f316603a = new V2TXLivePlayerJSAdapter(context);
    }

    public final void e(Bundle bundle, boolean z16) {
        this.f316606d = bundle.getBoolean("needEvent", this.f316606d);
        this.f316607e = bundle.getBoolean("autoPauseIfNavigate", this.f316607e);
        this.f316608f = bundle.getBoolean("autoPauseIfOpenNative", this.f316608f);
    }

    @Override // o51.k
    public boolean i() {
        return this.f316609g;
    }

    @Override // o51.k
    public k1 j() {
        return this.f316605c ? r(AssetExtension.SCENE_PLAY, null) : new k1();
    }

    @Override // o51.k
    public k1 k() {
        return new k1(this.f316603a.uninitLivePlayer());
    }

    @Override // o51.k
    public k1 l(Bundle bundle) throws JSONException {
        V2TXJSAdapterError v2TXJSAdapterErrorUpdateLivePlayer = this.f316603a.updateLivePlayer(bundle);
        int i16 = v2TXJSAdapterErrorUpdateLivePlayer.errorCode;
        if (-1 != i16 && -3 != i16) {
            e(bundle, true);
        }
        return new k1(v2TXJSAdapterErrorUpdateLivePlayer);
    }

    @Override // o51.k
    public void m(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        this.f316603a.setSnapshotListener(iTXSnapshotListener);
    }

    @Override // o51.k
    public void n(TXLivePlayer.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        this.f316603a.setAudioVolumeListener(iTXAudioVolumeEvaluationListener);
    }

    @Override // o51.k
    public k1 o(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        V2TXJSAdapterError v2TXJSAdapterErrorInitLivePlayer = this.f316603a.initLivePlayer(tXCloudVideoView, bundle);
        if (-1 != v2TXJSAdapterErrorInitLivePlayer.errorCode) {
            e(bundle, true);
        }
        return new k1(v2TXJSAdapterErrorInitLivePlayer);
    }

    @Override // o51.k
    public void p(boolean z16, TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        this.f316603a.takePhoto(z16, iTXSnapshotListener);
    }

    @Override // o51.k
    public k1 q(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 w0Var) {
        ITXLivePlayListener iTXLivePlayListener;
        m2.j("TXLivePlayerJSAdapterV2", "enterBackground, pauseType: %s", w0Var);
        u1 u1VarI1 = com.tencent.mm.plugin.appbrand.jsapi.media.n.f77090e.i1(this.f316607e, this.f316608f);
        m2.j("TXLivePlayerJSAdapterV2", "enterBackground, autoPauseStrategy: %s", u1VarI1);
        if (!u1VarI1.a(lVar, w0Var)) {
            this.f316605c = false;
            return new k1();
        }
        boolean zIsPlaying = this.f316603a.isPlaying();
        this.f316605c = zIsPlaying;
        if (!zIsPlaying) {
            return new k1();
        }
        if (this.f316606d && (iTXLivePlayListener = this.f316604b) != null) {
            iTXLivePlayListener.onPlayEvent(6000, new Bundle());
        }
        return r("stop", null);
    }

    @Override // o51.k
    public k1 r(String str, JSONObject jSONObject) throws JSONException {
        V2TXJSAdapterError v2TXJSAdapterErrorOperateLivePlayer = this.f316603a.operateLivePlayer(str, jSONObject);
        if (v2TXJSAdapterErrorOperateLivePlayer.errorCode == 0) {
            if ("pause".equalsIgnoreCase(str)) {
                this.f316609g = true;
            } else if ("resume".equalsIgnoreCase(str)) {
                this.f316609g = false;
            }
        }
        return new k1(v2TXJSAdapterErrorOperateLivePlayer);
    }

    @Override // o51.k
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.f316604b = iTXLivePlayListener;
        this.f316603a.setPlayListener(iTXLivePlayListener);
    }
}
