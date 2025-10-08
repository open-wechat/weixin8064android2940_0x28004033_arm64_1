package cd2;

import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.videocomposition.effect.EffectRenderView;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.TXLivePlayer;
import java.util.Map;
import org.json.JSONException;
import rb2.q0;
import s00.x0;
import wm4.d5;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes13.dex */
public final class r extends y45.r {

    /* renamed from: e */
    public final e64.t f23008e;

    /* renamed from: f */
    public final Map f23009f;

    /* renamed from: g */
    public int f23010g;

    /* renamed from: h */
    public s12 f23011h;

    /* renamed from: i */
    public TXLivePlayer f23012i;

    /* renamed from: m */
    public SurfaceTexture f23013m;

    /* renamed from: n */
    public final n f23014n;

    /* renamed from: o */
    public final View f23015o;

    /* renamed from: p */
    public final EffectRenderView f23016p;

    /* renamed from: q */
    public boolean f23017q;

    /* renamed from: r */
    public ho4.j0 f23018r;

    static {
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        d5.a();
    }

    public r(String str, FrameLayout frameLayout, e64.j0 j0Var, e64.t tVar, Map liveInfoCache) {
        kotlin.jvm.internal.o.g(liveInfoCache, "liveInfoCache");
        this.f23008e = tVar;
        this.f23009f = liveInfoCache;
        this.f23014n = new n(this);
        View viewInflate = View.inflate(a3.f181960a, R.layout.axv, null);
        this.f23015o = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.fjk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f23016p = (EffectRenderView) viewFindViewById;
        if (frameLayout != null) {
            frameLayout.addView(viewInflate);
        }
        m();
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
        if (this.f23017q || gp.b.y() || gp.b.F(a3.f181960a, false)) {
            l();
        } else {
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.v.f263813c, new p(this));
            this.f23018r = j0VarIg;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                z16 = true;
            }
        }
        TXLivePlayer tXLivePlayer = this.f23012i;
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
        ho4.j0 j0Var = this.f23018r;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f23018r = null;
    }

    public final void m() {
        StringBuilder sb6 = new StringBuilder("switchToImage liveId:");
        s12 s12Var = this.f23011h;
        sb6.append(s12Var != null ? s12Var.getString(0) : null);
        m2.j("LivePullDownView", sb6.toString(), null);
        this.f23010g = 0;
        TXLivePlayer tXLivePlayer = this.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.stopPlay(true);
        }
        l();
    }

    public final void n() {
        StringBuilder sb6 = new StringBuilder("switchToVideo liveId:");
        s12 s12Var = this.f23011h;
        sb6.append(s12Var != null ? s12Var.getString(0) : null);
        m2.j("LivePullDownView", sb6.toString(), null);
        this.f23010g = 1;
        s12 s12Var2 = this.f23011h;
        if (s12Var2 != null) {
            jp1 jp1Var = (jp1) this.f23009f.get(s12Var2.getString(0));
            if (jp1Var != null && jp1Var.getInteger(2) != 2) {
                ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
                TXLivePlayer tXLivePlayer = this.f23012i;
                if (tXLivePlayer != null) {
                    tXLivePlayer.startLivePlay(jp1Var.getString(3), 1);
                }
            }
            StringBuilder sb7 = new StringBuilder("switchToVideo streamUrl:");
            sb7.append(jp1Var != null ? jp1Var.getString(3) : null);
            m2.j("LivePullDownView", sb7.toString(), null);
        }
    }

    public final void o(s12 s12Var) throws JSONException {
        String string;
        if (s12Var == null) {
            return;
        }
        this.f23011h = s12Var;
        String string2 = s12Var.getString(1);
        s12 s12Var2 = this.f23011h;
        m2.j("LivePullDownView", "tryGetLiveInfo anchorUsername:" + string2 + " liveId:" + (s12Var2 != null ? s12Var2.getString(0) : null), null);
        s12 s12Var3 = this.f23011h;
        if (s12Var3 != null) {
            String string3 = s12Var3.getString(0);
            Map map = this.f23009f;
            jp1 jp1Var = (jp1) map.get(string3);
            if (jp1Var == null || jp1Var.getInteger(2) != 2) {
                String string4 = s12Var3.getString(1);
                if (string4 == null) {
                    string4 = "";
                }
                new q0(string4, new o(this)).j();
            }
            StringBuilder sb6 = new StringBuilder("tryGetLiveInfo cacheLiveStatus:");
            jp1 jp1Var2 = (jp1) map.get(s12Var3.getString(0));
            sb6.append(jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(2)) : null);
            m2.j("LivePullDownView", sb6.toString(), null);
        }
        this.f23012i = new TXLivePlayer(a3.f181960a);
        TXLivePlayConfig tXLivePlayConfig = new TXLivePlayConfig();
        tXLivePlayConfig.setAutoAdjustCacheTime(false);
        tXLivePlayConfig.setMaxAutoAdjustCacheTime(5.0f);
        tXLivePlayConfig.setMinAutoAdjustCacheTime(5.0f);
        tXLivePlayConfig.setCacheTime(5.0f);
        TXLivePlayer tXLivePlayer = this.f23012i;
        if (tXLivePlayer != null) {
            tXLivePlayer.setPlayerView(null);
        }
        TXLivePlayer tXLivePlayer2 = this.f23012i;
        if (tXLivePlayer2 != null) {
            tXLivePlayer2.setPlayListener(this.f23014n);
        }
        TXLivePlayer tXLivePlayer3 = this.f23012i;
        if (tXLivePlayer3 != null) {
            tXLivePlayer3.enableHardwareDecode(true);
        }
        sh0.x.f356157a.a("LivePullDownView");
        TXLivePlayer tXLivePlayer4 = this.f23012i;
        if (tXLivePlayer4 != null) {
            tXLivePlayer4.setConfig(tXLivePlayConfig);
        }
        TXLivePlayer tXLivePlayer5 = this.f23012i;
        if (tXLivePlayer5 != null) {
            tXLivePlayer5.setRenderMode(0);
        }
        e64.t tVar = this.f23008e;
        Integer numValueOf = tVar != null ? Integer.valueOf(tVar.f219339e) : null;
        this.f23017q = numValueOf != null && numValueOf.intValue() == 0;
        EffectRenderView effectRenderView = this.f23016p;
        effectRenderView.getEffectManager().d();
        effectRenderView.setSurfaceCallback(new m(this));
        s12 s12Var4 = this.f23011h;
        if (s12Var4 == null || (string = s12Var4.getString(0)) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0.g9((x0) mVarC, x8.E1(string), false, null, new q(this), 0, null, null, null, 246, null);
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
