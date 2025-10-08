package xm2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.Iterator;
import org.json.JSONObject;
import wq4.c40;
import wq4.q04;

/* loaded from: classes13.dex */
public final class a0 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final VideoCompositionPlayView f424798a;

    /* renamed from: b, reason: collision with root package name */
    public final gk3.c f424799b;

    /* renamed from: c, reason: collision with root package name */
    public final EffectManager f424800c;

    /* renamed from: d, reason: collision with root package name */
    public final long f424801d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f424802e;

    public a0(Context context, q04 media) {
        String strAa;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(media, "media");
        EffectManager effectManager = new EffectManager();
        this.f424800c = effectManager;
        this.f424798a = new VideoCompositionPlayView(context);
        c40 c40Var = (c40) media.getCustom(21);
        c40 c40Var2 = c40Var == null ? new c40() : c40Var;
        c40Var2.f396130h = "";
        c40Var2.f396129g = false;
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        gk3.c cVarE = com.tencent.mm.plugin.vlog.model.x.e(c40Var2);
        this.f424799b = cVarE;
        ((gk3.f) cVarE).e();
        bv4.m mVarC = bv4.n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        l65.w wVarMa = ((f12.o2) ((jb0.v) mVarC)).Ma(c40Var2, effectManager, cVarE, null, 0);
        this.f424801d = wVarMa.j();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_finder_post_hdr_cover_color_correct, 1) == 1) {
            Iterator it = wVarMa.f296265l.iterator();
            while (it.hasNext()) {
                l65.j jVar = (l65.j) it.next();
                if (jVar.f296187b == 2 && (strAa = ((um0.s) ((vm0.e) bv4.n0.c(vm0.e.class))).aa(jVar.f296186a)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(strAa);
                        ((ib0.o) ((jb0.w) bv4.n0.c(jb0.w.class))).aa(wVarMa, jSONObject.optInt("colorStandard"), jSONObject.optInt("colorTransfer"), Integer.valueOf(jSONObject.optInt("ffmpegColorPrimaries")));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        this.f424798a.l(wVarMa);
    }

    @Override // xm2.l9
    public void a(di5.a onReady, di5.a onDestroy, di5.l onSeekFrame) {
        kotlin.jvm.internal.o.g(onReady, "onReady");
        kotlin.jvm.internal.o.g(onDestroy, "onDestroy");
        kotlin.jvm.internal.o.g(onSeekFrame, "onSeekFrame");
        this.f424802e = onDestroy;
        this.f424798a.setPlayerCallback(new z(this, onReady, onSeekFrame));
    }

    @Override // xm2.l9
    public void destroy() {
        ((gk3.f) this.f424799b).a();
        this.f424800c.k();
        this.f424798a.g();
        di5.a aVar = this.f424802e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // xm2.l9
    public Bitmap getBitmap() {
        return this.f424798a.getBitmap();
    }

    @Override // xm2.l9
    public long getCurrentPositionMs() {
        return this.f424798a.getPosition();
    }

    @Override // xm2.l9
    public View getView() {
        return this.f424798a;
    }

    @Override // xm2.l9
    public void resume() {
        this.f424798a.i();
    }

    @Override // xm2.l9
    public void seekTo(long j16) {
        this.f424798a.j(j16 + this.f424801d);
    }
}
