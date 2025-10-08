package o51;

import android.content.Context;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends TXCloudVideoView {

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f316551d;

    /* renamed from: e */
    public k f316552e;

    /* renamed from: f */
    public c f316553f;

    /* renamed from: g */
    public e f316554g;

    /* renamed from: h */
    public int f316555h;

    /* renamed from: i */
    public boolean f316556i;

    /* renamed from: m */
    public d f316557m;

    public f(com.tencent.mm.plugin.appbrand.jsapi.l lVar, Context context) {
        super(context);
        this.f316551d = lVar;
        this.f316552e = new o1(context);
    }

    public void a() {
        k1 k1VarK = ((o1) this.f316552e).k();
        m2.j("MicroMsg.AppBrandLivePlayerView", "onDestroy code:%d info:%s", Integer.valueOf(k1VarK.f316580a), k1VarK.f316581b);
        d dVar = this.f316557m;
        if (dVar != null) {
            r rVar = (r) dVar;
            com.tencent.mm.plugin.appbrand.jsapi.v vVar = rVar.f316616b;
            com.tencent.mm.plugin.appbrand.jsapi.t tVar = rVar.f316615a;
            tVar.r(vVar);
            tVar.l(rVar.f316617c);
        }
    }

    public final void b(boolean z16) throws JSONException {
        e eVar;
        if (!this.f316556i || (eVar = this.f316554g) == null) {
            return;
        }
        int i16 = this.f316555h;
        s sVar = (s) eVar;
        sVar.getClass();
        w wVar = new w(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fullScreen", z16);
            jSONObject.put(TencentLocation.EXTRA_DIRECTION, i16);
            jSONObject.put("livePlayerId", sVar.f316621a);
        } catch (JSONException unused) {
        }
        wVar.f76779f = jSONObject.toString();
        sVar.f316622b.j(wVar, null);
    }

    public boolean c(String str, JSONObject jSONObject) {
        k1 k1VarR = ((o1) this.f316552e).r(str, jSONObject);
        m2.j("MicroMsg.AppBrandLivePlayerView", "onOperate code:%d info:%s", Integer.valueOf(k1VarR.f316580a), k1VarR.f316581b);
        return k1VarR.f316580a == 0;
    }

    public void setAudioVolumeEventListener(TXLivePlayer.ITXAudioVolumeEvaluationListener iTXAudioVolumeEvaluationListener) {
        ((o1) this.f316552e).n(iTXAudioVolumeEvaluationListener);
    }

    public void setExitListener(d dVar) {
        this.f316557m = dVar;
    }

    public void setFullScreenDelegate(c cVar) {
        this.f316553f = cVar;
    }

    public void setNeedEvent(boolean z16) {
        this.f316556i = z16;
    }

    public void setOnFullScreenChangeListener(e eVar) {
        this.f316554g = eVar;
    }

    public void setPlayEventListener(ITXLivePlayListener iTXLivePlayListener) {
        ((o1) this.f316552e).setPlayListener(iTXLivePlayListener);
    }

    public void setSnapshotListener(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        ((o1) this.f316552e).m(iTXSnapshotListener);
    }
}
