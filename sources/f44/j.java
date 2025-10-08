package f44;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import bi1.i0;
import bi1.l0;
import bi1.p0;
import bi1.r0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di1.n1;
import f74.b6;
import kotlin.jvm.internal.o;
import pa0.k3;
import pa0.z2;
import rd5.t0;
import vj.g9;
import vj.q8;
import vj.w8;
import wt.z;
import zh1.r;

/* loaded from: classes9.dex */
public final class j extends c44.h {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f225882m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f225883n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f225884o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f225885p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, c44.b callback, int i16) {
        AudioPanelTaskBarBaseView audioPanelTaskBarViewRecommendV2;
        super(context, callback, i16, null, 0);
        o.g(context, "context");
        o.g(callback, "callback");
        this.f225882m = oh5.h.a(d.f225874d);
        this.f225883n = oh5.h.a(c.f225873d);
        this.f225884o = oh5.h.a(new g(this));
        this.f225885p = oh5.h.a(new f(this));
        r controller = getController();
        int audioPanelShowStyle = getAudioPanelShowStyle();
        FrameLayout parent = getContainerView();
        r0 r0Var = (r0) controller;
        r0Var.getClass();
        o.g(parent, "parent");
        m2.j("MicroMsg.AudioPanelTaskBarController", "createContentView style: " + audioPanelShowStyle + ", parent: " + parent + ", " + r0Var.hashCode(), null);
        if (audioPanelShowStyle == 0) {
            ((b6) ((g9) n0.c(g9.class))).Fa(f74.l.f226807e);
            audioPanelTaskBarViewRecommendV2 = new AudioPanelTaskBarViewRecommendV2(context);
        } else if (audioPanelShowStyle == 1) {
            ((t0) t0.f344539d).p(bi1.n0.f16272d);
            ((b6) ((g9) n0.c(g9.class))).Fa(f74.l.f226808f);
            audioPanelTaskBarViewRecommendV2 = ((z2) ((q8) n0.c(q8.class))).Sa() ? new AudioPanelTaskBarViewV5(context, null) : new AudioPanelTaskBarViewV4(context, null);
        } else if (audioPanelShowStyle != 2) {
            ((b6) ((g9) n0.c(g9.class))).Fa(f74.l.f226807e);
            audioPanelTaskBarViewRecommendV2 = new AudioPanelTaskBarViewRecommendV2(context);
        } else {
            ((b6) ((g9) n0.c(g9.class))).Fa(f74.l.f226809g);
            audioPanelTaskBarViewRecommendV2 = new AudioPanelTaskBarViewRecommendMusicList(context, null);
        }
        oh5.g gVar = r0.f16293l;
        w8 w8Var = (w8) ((oh5.n) gVar).getValue();
        i0 i0Var = r0.f16290i;
        ((k3) w8Var).da(i0Var);
        ((k3) ((w8) ((oh5.n) gVar).getValue())).aa(i0Var);
        w8 w8Var2 = (w8) ((oh5.n) gVar).getValue();
        oh5.g gVar2 = r0.f16291j;
        l0 listener = (l0) ((oh5.n) gVar2).getValue();
        k3 k3Var = (k3) w8Var2;
        k3Var.getClass();
        o.g(listener, "listener");
        k3Var.f326008f.remove(listener);
        w8 w8Var3 = (w8) ((oh5.n) gVar).getValue();
        l0 listener2 = (l0) ((oh5.n) gVar2).getValue();
        k3 k3Var2 = (k3) w8Var3;
        k3Var2.getClass();
        o.g(listener2, "listener");
        k3Var2.f326008f.add(listener2);
        r0.f16284c = true;
        r0.f16283b = audioPanelTaskBarViewRecommendV2;
        this.f19552i.addView(audioPanelTaskBarViewRecommendV2, new FrameLayout.LayoutParams(-1, -2));
        r controller2 = getController();
        a aVar = new a(callback);
        ((r0) controller2).getClass();
        r0.f16288g = aVar;
        n1 n1Var = r0.f16283b;
        if (n1Var != null) {
            n1Var.setOnEnterTingPlayerCallback(aVar);
        }
        r controller3 = getController();
        b bVar = new b(this);
        ((r0) controller3).getClass();
        r0.f16287f = bVar;
        r controller4 = getController();
        int audioPanelShowStyle2 = getAudioPanelShowStyle();
        ((r0) controller4).getClass();
        if (audioPanelShowStyle2 != 1) {
            return;
        }
        ((t0) t0.f344539d).p(p0.f16278d);
    }

    private final int getAudioPanelShowStyle() {
        return ((Number) ((oh5.n) this.f225883n).getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r getController() {
        Object value = ((oh5.n) this.f225882m).getValue();
        o.f(value, "getValue(...)");
        return (r) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getNoticeTitleTextView() {
        return (TextView) ((oh5.n) this.f225885p).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getTingRedDotArea() {
        return (View) ((oh5.n) this.f225884o).getValue();
    }

    @Override // c44.h
    public void b() {
        n1 n1Var;
        ((r0) getController()).getClass();
        if (r0.f16284c && (n1Var = r0.f16283b) != null) {
            n1Var.a();
        }
    }

    @Override // c44.h
    public String e() {
        z zVar = (z) n0.c(z.class);
        Context context = getContext();
        int iGa = ((vt.b) ((z) n0.c(z.class))).ga();
        ((vt.b) zVar).getClass();
        if (context == null) {
            context = a3.f181960a;
        }
        if (iGa == 2) {
            String string = context.getString(R.string.mc9);
            o.f(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.l8r);
        o.f(string2, "getString(...)");
        return string2;
    }
}
