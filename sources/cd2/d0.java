package cd2;

import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.videocomposition.effect.EffectRenderView;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.TXLivePlayer;
import java.util.Map;
import org.json.JSONException;
import pp2.h4;
import rb2.q0;
import s00.x0;
import wm4.d5;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes13.dex */
public final class d0 extends y45.r {

    /* renamed from: e */
    public final Map f22970e;

    /* renamed from: f */
    public int f22971f;

    /* renamed from: g */
    public s12 f22972g;

    /* renamed from: h */
    public TXLivePlayer f22973h;

    /* renamed from: i */
    public SurfaceTexture f22974i;

    /* renamed from: m */
    public final EffectRenderView f22975m;

    /* renamed from: n */
    public boolean f22976n;

    /* renamed from: o */
    public ho4.j0 f22977o;

    static {
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        d5.a();
    }

    public d0(String str, FrameLayout frameLayout, e64.j0 j0Var, e64.t tVar, Map liveInfoCache) throws JSONException {
        String string;
        Map mapC;
        kotlin.jvm.internal.o.g(liveInfoCache, "liveInfoCache");
        this.f22970e = liveInfoCache;
        a0 a0Var = new a0(this);
        View viewInflate = View.inflate(a3.f181960a, R.layout.axv, null);
        View viewFindViewById = viewInflate.findViewById(R.id.fjk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        EffectRenderView effectRenderView = (EffectRenderView) viewFindViewById;
        this.f22975m = effectRenderView;
        if (frameLayout != null) {
            frameLayout.addView(viewInflate);
        }
        m();
        if (j0Var != null && (mapC = da.c(j0Var.f219191f, "finderLive", null)) != null) {
            this.f22972g = h4.m("", mapC);
        }
        StringBuilder sb6 = new StringBuilder("tryGetLiveInfo anchorUsername:");
        s12 s12Var = this.f22972g;
        sb6.append(s12Var != null ? s12Var.getString(1) : null);
        sb6.append(" liveId:");
        s12 s12Var2 = this.f22972g;
        sb6.append(s12Var2 != null ? s12Var2.getString(0) : null);
        m2.j("LivePullDownView", sb6.toString(), null);
        s12 s12Var3 = this.f22972g;
        if (s12Var3 != null) {
            jp1 jp1Var = (jp1) liveInfoCache.get(s12Var3.getString(0));
            if (jp1Var == null || jp1Var.getInteger(2) != 2) {
                String string2 = s12Var3.getString(1);
                new q0(string2 != null ? string2 : "", new b0(this)).j();
            }
            StringBuilder sb7 = new StringBuilder("tryGetLiveInfo cacheLiveStatus:");
            jp1 jp1Var2 = (jp1) liveInfoCache.get(s12Var3.getString(0));
            sb7.append(jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(2)) : null);
            m2.j("LivePullDownView", sb7.toString(), null);
        }
        this.f22973h = new TXLivePlayer(a3.f181960a);
        TXLivePlayConfig tXLivePlayConfig = new TXLivePlayConfig();
        tXLivePlayConfig.setAutoAdjustCacheTime(false);
        tXLivePlayConfig.setMaxAutoAdjustCacheTime(5.0f);
        tXLivePlayConfig.setMinAutoAdjustCacheTime(5.0f);
        tXLivePlayConfig.setCacheTime(5.0f);
        TXLivePlayer tXLivePlayer = this.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setPlayerView(null);
        }
        TXLivePlayer tXLivePlayer2 = this.f22973h;
        if (tXLivePlayer2 != null) {
            tXLivePlayer2.setPlayListener(a0Var);
        }
        TXLivePlayer tXLivePlayer3 = this.f22973h;
        if (tXLivePlayer3 != null) {
            tXLivePlayer3.enableHardwareDecode(true);
        }
        sh0.x.f356157a.a("LivePullDownView");
        TXLivePlayer tXLivePlayer4 = this.f22973h;
        if (tXLivePlayer4 != null) {
            tXLivePlayer4.setConfig(tXLivePlayConfig);
        }
        TXLivePlayer tXLivePlayer5 = this.f22973h;
        if (tXLivePlayer5 != null) {
            tXLivePlayer5.setRenderMode(0);
        }
        Integer numValueOf = tVar != null ? Integer.valueOf(tVar.f219339e) : null;
        this.f22976n = numValueOf != null && numValueOf.intValue() == 0;
        effectRenderView.getEffectManager().d();
        effectRenderView.setSurfaceCallback(new z(this));
        s12 s12Var4 = this.f22972g;
        if (s12Var4 == null || (string = s12Var4.getString(0)) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0.g9((x0) mVarC, x8.E1(string), false, null, new y(viewInflate), 0, null, null, null, 246, null);
    }

    @Override // y45.r
    public boolean e() {
        return true;
    }

    @Override // y45.r
    public void f() {
        this.f429916d = false;
        m();
    }

    @Override // y45.r
    public void g() {
        this.f429916d = true;
        boolean z16 = false;
        if (this.f22976n || gp.b.y() || gp.b.F(a3.f181960a, false)) {
            l();
        } else {
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.v.f263813c, new c0(this));
            this.f22977o = j0VarIg;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                z16 = true;
            }
        }
        TXLivePlayer tXLivePlayer = this.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.setMute(true ^ z16);
        }
        n();
    }

    @Override // v55.i0
    public String getTag() {
        return "LivePullDownView";
    }

    @Override // y45.r
    public void h() {
    }

    @Override // y45.r
    public void i() {
    }

    @Override // y45.r
    public void j(float f16) {
    }

    public final void l() {
        ho4.j0 j0Var = this.f22977o;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f22977o = null;
    }

    public final void m() {
        StringBuilder sb6 = new StringBuilder("switchToImage liveId:");
        s12 s12Var = this.f22972g;
        sb6.append(s12Var != null ? s12Var.getString(0) : null);
        m2.j("LivePullDownView", sb6.toString(), null);
        this.f22971f = 0;
        TXLivePlayer tXLivePlayer = this.f22973h;
        if (tXLivePlayer != null) {
            tXLivePlayer.stopPlay(true);
        }
        l();
    }

    public final void n() {
        StringBuilder sb6 = new StringBuilder("switchToVideo liveId:");
        s12 s12Var = this.f22972g;
        sb6.append(s12Var != null ? s12Var.getString(0) : null);
        m2.j("LivePullDownView", sb6.toString(), null);
        s12 s12Var2 = this.f22972g;
        if (s12Var2 != null) {
            this.f22971f = 1;
            jp1 jp1Var = (jp1) this.f22970e.get(s12Var2.getString(0));
            if (jp1Var != null && jp1Var.getInteger(2) != 2) {
                ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
                TXLivePlayer tXLivePlayer = this.f22973h;
                if (tXLivePlayer != null) {
                    tXLivePlayer.startLivePlay(jp1Var.getString(3), 1);
                }
            }
            StringBuilder sb7 = new StringBuilder("switchToVideo streamUrl:");
            sb7.append(jp1Var != null ? jp1Var.getString(3) : null);
            m2.j("LivePullDownView", sb7.toString(), null);
        }
    }

    @Override // y45.r, d05.g
    public void onDestroy() {
        l();
    }

    @Override // y45.r, d05.g
    public void onPause() {
    }

    @Override // y45.r, d05.g
    public void onResume() {
    }
}
