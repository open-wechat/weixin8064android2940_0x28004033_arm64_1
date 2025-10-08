package va3;

import android.content.Context;
import android.widget.FrameLayout;
import b94.a5;
import b94.e2;
import b94.k2;
import b94.n2;
import b94.p2;
import b94.v0;
import b94.x2;
import bv4.n0;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import f74.d3;
import f74.j4;
import f74.k8;
import gf5.kb0;
import gf5.vc0;
import java.util.Map;
import java.util.concurrent.Future;
import p64.y0;
import pa0.z2;
import pp2.gb;
import urgen.ur_0025.UR_65C4;
import urgen.ur_0025.UR_C8FE;
import vj.i9;
import vj.q8;
import vj.u8;
import wq4.i72;
import wq4.rh4;

/* loaded from: classes9.dex */
public class p extends y45.r {

    /* renamed from: e, reason: collision with root package name */
    public final e64.j0 f380663e;

    /* renamed from: f, reason: collision with root package name */
    public final e64.t f380664f;

    /* renamed from: g, reason: collision with root package name */
    public final String f380665g;

    /* renamed from: h, reason: collision with root package name */
    public d3 f380666h;

    /* renamed from: i, reason: collision with root package name */
    public final TingMusicLyricsView f380667i;

    /* renamed from: m, reason: collision with root package name */
    public final i9 f380668m;

    /* renamed from: n, reason: collision with root package name */
    public rh4 f380669n;

    /* renamed from: o, reason: collision with root package name */
    public i72 f380670o;

    /* renamed from: p, reason: collision with root package name */
    public String f380671p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f380672q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f380673r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f380674s;

    /* renamed from: t, reason: collision with root package name */
    public Future f380675t;

    /* renamed from: u, reason: collision with root package name */
    public final x2 f380676u;

    public p(String str, FrameLayout container, e64.j0 j0Var, e64.t tVar, int i16) {
        String string;
        TingMusicLyricsView tingMusicLyricsView;
        kotlin.jvm.internal.o.g(container, "container");
        this.f380663e = j0Var;
        this.f380664f = tVar;
        this.f380665g = "MicroMsg.MusicPullDownViewNew";
        this.f380668m = (i9) n0.c(i9.class);
        this.f380671p = "";
        Context context = container.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TingMusicLyricsView tingMusicLyricsView2 = new TingMusicLyricsView(context);
        container.addView(tingMusicLyricsView2);
        this.f380667i = tingMusicLyricsView2;
        try {
            m();
        } catch (Exception e16) {
            m2.e(l(), " exp: " + e16.getMessage(), null);
        }
        rh4 rh4Var = this.f380669n;
        if (rh4Var != null && (string = rh4Var.getString(15)) != null && (tingMusicLyricsView = this.f380667i) != null) {
            tingMusicLyricsView.setupLyricContent(string);
        }
        this.f380676u = new m(this);
    }

    @Override // y45.r
    public void f() {
        this.f429916d = false;
        this.f380674s = false;
        Future future = this.f380675t;
        Boolean boolValueOf = future != null ? Boolean.valueOf(future.cancel(false)) : null;
        if (kotlin.jvm.internal.o.b(((k8) this.f380668m).sa().o(), this.f380666h)) {
            m2.j(l(), "onPostClose task not change", null);
        } else {
            m2.j(l(), "onPostClose stop current task", null);
            d3 d3Var = this.f380666h;
            if (d3Var != null) {
                ((do5.n) ((z74.b0) d3Var).F()).stop();
            }
        }
        d3 d3Var2 = this.f380666h;
        if (d3Var2 != null) {
            ((z74.b0) d3Var2).m1(this.f380676u);
        }
        this.f380666h = null;
        m2.j(l(), "onPostClose cancelRet: " + boolValueOf, null);
    }

    @Override // y45.r
    public void g() {
        String str;
        this.f429916d = true;
        TingMusicLyricsView tingMusicLyricsView = this.f380667i;
        if (tingMusicLyricsView != null) {
            tingMusicLyricsView.a();
        }
        k8 k8Var = (k8) this.f380668m;
        k8Var.cb();
        this.f380672q = true;
        i72 i72Var = this.f380670o;
        if (i72Var == null) {
            m2.e(l(), "musicShareObject is  null ", null);
            return;
        }
        kb0 kb0VarB = v40.f120541a.b(i72Var, k.b(this.f380663e, i72Var));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        d3 d3Var = this.f380666h;
        h0Var.f292782d = d3Var;
        if (d3Var != null) {
            m2.j(l(), "onPostOpenInner do not createPlayer", null);
            return;
        }
        d3 d3VarT = k8Var.sa().T(false, ((z2) ((q8) n0.c(q8.class))).Fa() ? g74.a.f236594n : g74.a.f236588e);
        h0Var.f292782d = d3VarT;
        this.f380666h = d3VarT;
        m2.j(l(), "onPostOpenInner createPlayer", null);
        vc0 vc0Var = vc0.TingScene_UnDefined;
        x74.e eVar = new x74.e(null, 0, 2001, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        e64.t tVar = this.f380664f;
        if (tVar != null && (str = tVar.f219342h) != null) {
            eVar.f421313s.f421321d.put("textstatus", str);
        }
        x74.l.r(eVar, false, null, kb0VarB, 4, null);
        ((z74.b0) ((d3) h0Var.f292782d)).w0(this.f380676u);
        int i16 = p2.f13487e;
        kb0[] item = (kb0[]) ph5.b0.c(kb0VarB).toArray(new kb0[0]);
        kotlin.jvm.internal.o.g(item, "item");
        BaseObjectDef baseObjectDef = (n2) UR_65C4.UR_0E93(a5.a(item));
        kotlin.jvm.internal.o.e(baseObjectDef, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.ur.PlayTaskService");
        ((do5.c) baseObjectDef).o0(2001);
        e2 e2VarF = ((z74.b0) ((d3) h0Var.f292782d)).F();
        n nVar = new n(h0Var);
        v0 v0Var = new v0();
        v0Var.f13520g = nVar;
        UR_C8FE.UR_3FE9(((k2) e2VarF).getCppPointer(), baseObjectDef, v0Var);
    }

    @Override // v55.i0
    public String getTag() {
        return "MusicPullDownViewNew";
    }

    @Override // y45.r
    public void h() {
        this.f380672q = false;
        m2.j(l(), "onPreClose needShowFloatBallWhenClose: " + this.f380673r, null);
        if (this.f380673r) {
            ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).getClass();
            y0.f325511a.a(true);
        }
    }

    @Override // y45.r
    public void i() {
        this.f380673r = ((j4) ((u8) n0.c(u8.class))).da();
        m2.j(l(), "onPreOpen hasTingFloatBallBefore: " + this.f380673r, null);
        ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).getClass();
        y0.f325511a.a(false);
    }

    @Override // y45.r
    public void j(float f16) {
    }

    public String l() {
        return this.f380665g;
    }

    public final void m() {
        String strL;
        StringBuilder sb6;
        String string;
        m2.j(l(), "parseXml", null);
        e64.j0 j0Var = this.f380663e;
        if (j0Var == null) {
            return;
        }
        try {
            try {
                Map mapC = da.c(j0Var.f219191f, "MusicVideoStatusOpenParams", null);
                if (mapC != null) {
                    i72 i72Var = new i72();
                    k.a(i72Var, ".MusicVideoStatusOpenParams", mapC);
                    this.f380670o = i72Var;
                    rh4 rh4VarB = gb.b(".MusicVideoStatusOpenParams", mapC);
                    this.f380669n = rh4VarB;
                    String string2 = rh4VarB.getString(2);
                    if (string2 == null || string2.length() == 0) {
                        i72 i72Var2 = this.f380670o;
                        if (i72Var2 == null || (string = i72Var2.getString(8)) == null) {
                            string = "";
                        }
                    } else {
                        rh4 rh4Var = this.f380669n;
                        string = String.valueOf(rh4Var != null ? rh4Var.getString(2) : null);
                    }
                    this.f380671p = string;
                    String strL2 = l();
                    Object[] objArr = new Object[5];
                    i72 i72Var3 = this.f380670o;
                    objArr[0] = i72Var3 != null ? i72Var3.getString(12) : null;
                    rh4 rh4Var2 = this.f380669n;
                    objArr[1] = rh4Var2 != null ? rh4Var2.getString(6) : null;
                    i72 i72Var4 = this.f380670o;
                    objArr[2] = i72Var4 != null ? i72Var4.getString(13) : null;
                    rh4 rh4Var3 = this.f380669n;
                    objArr[3] = rh4Var3 != null ? rh4Var3.getString(9) : null;
                    objArr[4] = j0Var.f219191f;
                    m2.j(strL2, "jumpToMv ext: %s, %s, identification: %s, %s, xml: %s", objArr);
                }
                strL = l();
                sb6 = new StringBuilder("finderMvSongInfo:");
            } catch (Exception e16) {
                m2.e(l(), "process TextStatusJumpInfo fail:" + e16.getLocalizedMessage(), null);
                strL = l();
                sb6 = new StringBuilder("finderMvSongInfo:");
            }
            sb6.append(this.f380670o);
            sb6.append(", musicShareOjbect:");
            sb6.append(this.f380669n);
            sb6.append(", cover_url:");
            sb6.append(this.f380671p);
            m2.j(strL, sb6.toString(), null);
        } catch (Throwable th6) {
            m2.j(l(), "finderMvSongInfo:" + this.f380670o + ", musicShareOjbect:" + this.f380669n + ", cover_url:" + this.f380671p, null);
            throw th6;
        }
    }
}
