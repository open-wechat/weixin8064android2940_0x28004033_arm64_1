package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a50 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f125695d;

    /* renamed from: e, reason: collision with root package name */
    public long f125696e;

    /* renamed from: f, reason: collision with root package name */
    public int f125697f;

    /* renamed from: g, reason: collision with root package name */
    public int f125698g;

    /* renamed from: h, reason: collision with root package name */
    public final long f125699h;

    /* renamed from: i, reason: collision with root package name */
    public final int f125700i;

    /* renamed from: m, reason: collision with root package name */
    public int f125701m;

    /* renamed from: n, reason: collision with root package name */
    public int f125702n;

    /* renamed from: o, reason: collision with root package name */
    public long f125703o;

    /* renamed from: p, reason: collision with root package name */
    public long f125704p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f125705q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f125706r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f125707s;

    /* renamed from: t, reason: collision with root package name */
    public FinderFullSeekBarLayout f125708t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a50(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125699h = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119037g7).getValue()).p()).longValue();
        this.f125700i = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119052h7).getValue()).p()).intValue();
        this.f125703o = -1L;
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4("Finder.SilentPlayControlUIC", (com.tencent.mm.sdk.platformtools.d4) new z40(this), true);
        e4Var.setLogging(false);
        this.f125707s = e4Var;
    }

    public static final void B3(a50 a50Var, long j16, int i16, int i17, boolean z16) {
        a50Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SilentPlayControlUIC", "[pausePlay] feedId=" + ah0.v.t(j16) + " isImage=" + z16 + " limitPlayDuration=" + a50Var.f125699h + " limitPlayCount=" + a50Var.f125700i, null);
        a50Var.C3(1, z16, j16, i16, i17, true);
        ah0.v.V(new x40(z16, a50Var));
    }

    public final void C3(int i16, boolean z16, long j16, int i17, int i18, boolean z17) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            lf0.g gVar = new lf0.g();
            gVar.h("feedid", ah0.v.t(j16));
            if (!z16) {
                lf0.g gVar2 = new lf0.g();
                gVar2.o("current_play_sec", i17);
                gVar2.o("video_duration", i18);
                gVar.h("video_play_info", gVar2);
            }
            gVar.o("pause_type", i16);
            if (i16 == 1) {
                lf0.g gVar3 = new lf0.g();
                gVar3.o("replay_cnt", this.f125695d);
                gVar3.p("freeze_sec", (System.currentTimeMillis() - this.f125696e) / 1000);
                gVar.h("auto_pause", gVar3);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SilentPlayControlUIC", "[report] isExposed=" + z17 + ' ' + gVar, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            g0Var.c(21875, al2VarJ3.getString(0), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)), Integer.valueOf(1 ^ (z17 ? 1 : 0)), Long.valueOf(System.currentTimeMillis()), "button_goon_play", wk5.i0.r(string, ",", ";", false), al2VarJ3.getString(2), Integer.valueOf(al2VarJ3.getInteger(7)));
        }
    }

    public final void D3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SilentPlayControlUIC", "[reset] playCount=" + this.f125695d + " playTime=" + (System.currentTimeMillis() - this.f125696e) + "ms source=" + str, null);
        this.f125695d = 0;
        this.f125696e = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        D3("onKeyDown");
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        this.f125707s.d();
        this.f125708t = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        D3("WINDOW_FOCUS");
    }
}
