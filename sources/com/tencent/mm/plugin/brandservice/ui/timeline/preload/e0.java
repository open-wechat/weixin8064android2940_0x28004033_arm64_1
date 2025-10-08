package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import wq4.m96;

/* loaded from: classes6.dex */
public final class e0 {
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f88858J;
    public long K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public long Z;

    /* renamed from: a, reason: collision with root package name */
    public m96 f88859a;

    /* renamed from: a0, reason: collision with root package name */
    public long f88860a0;

    /* renamed from: b0, reason: collision with root package name */
    public long f88862b0;

    /* renamed from: c0, reason: collision with root package name */
    public long f88864c0;

    /* renamed from: d, reason: collision with root package name */
    public int f88865d;

    /* renamed from: d0, reason: collision with root package name */
    public long f88866d0;

    /* renamed from: e0, reason: collision with root package name */
    public long f88868e0;

    /* renamed from: f0, reason: collision with root package name */
    public long f88870f0;

    /* renamed from: g0, reason: collision with root package name */
    public long f88872g0;

    /* renamed from: h0, reason: collision with root package name */
    public long f88874h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f88876i0;

    /* renamed from: j, reason: collision with root package name */
    public long f88877j;

    /* renamed from: k, reason: collision with root package name */
    public long f88879k;

    /* renamed from: l, reason: collision with root package name */
    public long f88881l;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f88882l0;

    /* renamed from: m, reason: collision with root package name */
    public long f88883m;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f88884m0;

    /* renamed from: n, reason: collision with root package name */
    public long f88885n;

    /* renamed from: o, reason: collision with root package name */
    public long f88887o;

    /* renamed from: p, reason: collision with root package name */
    public long f88889p;

    /* renamed from: q, reason: collision with root package name */
    public long f88891q;

    /* renamed from: r, reason: collision with root package name */
    public long f88892r;

    /* renamed from: s, reason: collision with root package name */
    public long f88893s;

    /* renamed from: t, reason: collision with root package name */
    public long f88894t;

    /* renamed from: b, reason: collision with root package name */
    public String f88861b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f88863c = "";

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f88867e = oh5.h.a(new y(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f88869f = oh5.h.a(new b0(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f88871g = oh5.h.a(new z(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f88873h = oh5.h.a(new a0(this));

    /* renamed from: i, reason: collision with root package name */
    public long f88875i = -1;

    /* renamed from: u, reason: collision with root package name */
    public long f88895u = -1;

    /* renamed from: v, reason: collision with root package name */
    public long f88896v = -1;

    /* renamed from: w, reason: collision with root package name */
    public long f88897w = -1;

    /* renamed from: x, reason: collision with root package name */
    public long f88898x = -1;

    /* renamed from: y, reason: collision with root package name */
    public long f88899y = -1;

    /* renamed from: z, reason: collision with root package name */
    public long f88900z = -1;
    public long A = -1;
    public long B = -1;

    /* renamed from: j0, reason: collision with root package name */
    public String f88878j0 = "";

    /* renamed from: k0, reason: collision with root package name */
    public final oh5.g f88880k0 = oh5.h.a(d0.f88846d);

    /* renamed from: n0, reason: collision with root package name */
    public int f88886n0 = 10000;

    /* renamed from: o0, reason: collision with root package name */
    public final oh5.g f88888o0 = oh5.h.a(new c0(this));

    /* renamed from: p0, reason: collision with root package name */
    public final long f88890p0 = 3600000;

    public static final Long[] a(e0 e0Var, Long[] lArr, long... jArr) {
        e0Var.getClass();
        int i16 = 0;
        if (jArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long j16 = jArr[0];
        ph5.x0 it = new ji5.k(1, jArr.length - 1).iterator();
        while (((ji5.j) it).f280347f) {
            j16 *= jArr[it.b()];
        }
        if (j16 == 0) {
            kotlin.jvm.internal.o.g(lArr, "<this>");
            int length = lArr.length - 1;
            if (length >= 0) {
                while (true) {
                    lArr[i16] = -1L;
                    if (i16 == length) {
                        break;
                    }
                    i16++;
                }
            }
        }
        return lArr;
    }

    public static final String n(long j16, e0 e0Var) {
        return (e0Var.f(j16) > j16 ? 1 : (e0Var.f(j16) == j16 ? 0 : -1)) == 0 ? String.valueOf(j16) : "NaN";
    }

    public final String b(float f16, int i16) {
        return String.format("%." + i16 + 'f', Float.valueOf(f16));
    }

    public final int c() {
        return ((Number) ((oh5.n) this.f88869f).getValue()).intValue();
    }

    public final m96 d() {
        m96 m96Var = this.f88859a;
        if (m96Var != null) {
            return m96Var;
        }
        kotlin.jvm.internal.o.o("tmplParams");
        throw null;
    }

    public final String e() {
        return (String) ((oh5.n) this.f88880k0).getValue();
    }

    public final long f(long j16) {
        long j17 = this.f88890p0;
        return Math.min(Math.max(-j17, j16), j17);
    }

    public final String g() {
        StringBuilder sb6 = new StringBuilder();
        if (!this.L) {
            sb6.append("async;");
        }
        if (this.P) {
            sb6.append("mounted;");
        }
        if (this.T) {
            sb6.append("cache_tmpl;");
        }
        if (wk5.n0.K(sb6)) {
            sb6.append("ok;");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String h(CharSequence charSequence) {
        StringBuilder sb6 = new StringBuilder();
        if (g0.a().getBoolean("preload_tmpl_test_noredir", false)) {
            sb6.append(((Object) charSequence) + "no re-direct;");
        }
        boolean z16 = g0.a().getBoolean("preload_data", true);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UseNewProfile", "//mppagefastopen data false", null);
        }
        if (!z16) {
            sb6.append(((Object) charSequence) + "no preload data;");
        }
        if (g0.a().getBoolean("preload_tmpl_test_no_preload_next", false)) {
            sb6.append(((Object) charSequence) + "no preload webview;");
        }
        if (g0.a().getBoolean("preload_data_noexpire", false)) {
            sb6.append(((Object) charSequence) + "data no expire;");
        }
        if (g0.a().getBoolean("preload_tmpl_test_no_red", false)) {
            sb6.append(((Object) charSequence) + "no red;");
        }
        String headers = d().f404789m;
        kotlin.jvm.internal.o.f(headers, "headers");
        if (!wk5.n0.K(headers)) {
            sb6.append(d().f404789m);
        }
        if (wk5.n0.K(sb6)) {
            sb6.append("none;");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String i() {
        StringBuilder sb6 = new StringBuilder();
        if (this.V == 1) {
            sb6.append("relanuch;");
        }
        if (!this.U) {
            sb6.append("cold;");
        }
        if (wk5.n0.K(sb6)) {
            sb6.append("ok;");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String j() {
        StringBuilder sb6 = new StringBuilder();
        if (this.Q) {
            sb6.append("zip;");
        }
        if (this.R) {
            sb6.append("prefixMP;");
        }
        if (wk5.n0.K(sb6)) {
            sb6.append("none;");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String k() {
        StringBuilder sb6 = new StringBuilder();
        if (this.V == 2) {
            sb6.append("relanuch;");
        }
        if (!this.M) {
            sb6.append("cold;");
        }
        if (!this.O) {
            sb6.append("tmpl fail;");
        } else if (!this.N) {
            sb6.append("inject fail;");
        }
        if (this.f88884m0) {
            sb6.append("timeout;");
        } else if (this.f88882l0) {
            sb6.append("h5;");
        }
        if (this.S) {
            sb6.append("xweb_cc;");
        }
        if (wk5.n0.K(sb6)) {
            sb6.append("ok;");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void l(di5.q data) {
        String strB;
        int i16;
        kotlin.jvm.internal.o.g(data, "data");
        if (this.W && this.X) {
            tj4.a.b(d().f404791o, 132, 1, true);
            String strA = com.tencent.mm.pluginsdk.model.c.f178957a.a();
            long jMax = Math.max(this.f88879k, this.f88894t);
            long j16 = this.f88879k;
            long j17 = this.f88894t;
            this.Y = j16 < j17 ? 1 : 2;
            long j18 = this.f88877j;
            this.Z = jMax - j18;
            this.f88870f0 = this.f88887o - j18;
            long j19 = this.f88898x;
            long j26 = j19 - this.f88899y;
            this.f88868e0 = j26;
            this.f88872g0 = j17 - j18;
            this.f88874h0 = j17 - 0;
            this.f88881l = j16 - j18;
            long j27 = this.f88895u;
            long j28 = j27 - j18;
            this.f88860a0 = j28;
            long j29 = this.f88896v - j27;
            this.f88862b0 = j29;
            long j36 = this.f88891q - this.f88889p;
            this.f88866d0 = j36;
            long j37 = j19 - this.f88897w;
            this.f88864c0 = j37;
            this.f88875i = j26;
            this.f88876i0 = j28 + j29 + j36 + j37 + this.f88885n + this.f88883m;
            d();
            c();
            d();
            d();
            e();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                String str2 = this.f88863c;
                kotlin.jvm.internal.o.d(str2);
                strB = eo.r0.b(str2, rv.f32703b);
            } catch (UnsupportedEncodingException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Preload.Kv15862", e16, "url:%d", this.f88863c);
                strB = null;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(15862, Integer.valueOf(d().f404784e), strB, Integer.valueOf(c()), strA, Long.valueOf(f(this.Z)), Integer.valueOf(this.Y), Long.valueOf(f(this.f88881l)), Long.valueOf(f(this.f88872g0)), Integer.valueOf(this.M ? 1 : 0), Long.valueOf(f(this.A - this.f88900z)), Integer.valueOf(this.L ? 1 : 0), Long.valueOf(f(this.f88866d0)), Long.valueOf(f(this.f88874h0)), Long.valueOf(f(this.f88870f0)), Long.valueOf(f(this.f88885n)), Long.valueOf(f(this.f88883m)), Integer.valueOf(d().f404783d), d().f404788i, this.f88878j0, e(), Integer.valueOf(this.f88886n0), Long.valueOf(f(this.f88868e0)), Integer.valueOf(this.U ? 1 : 0), Long.valueOf(f(this.f88860a0)), Long.valueOf(f(this.f88862b0)), Long.valueOf(f(this.f88864c0)));
            kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(19);
            l0Var.a(strB);
            l0Var.a(Integer.valueOf(this.f88886n0));
            l0Var.a(strA);
            l0Var.a(Integer.valueOf(c()));
            l0Var.a(d().f404788i);
            l0Var.a(e());
            l0Var.a(this.f88878j0);
            l0Var.a(Integer.valueOf(this.L ? 1 : 0));
            l0Var.a(Integer.valueOf(!this.U ? 1 : 0));
            l0Var.a(Integer.valueOf(!this.M ? 1 : 0));
            l0Var.a(Integer.valueOf(this.V));
            l0Var.a(Integer.valueOf(this.P ? 1 : 0));
            l0Var.a(Integer.valueOf(this.N ? 1 : 0));
            l0Var.a(Long.valueOf(this.Z));
            oh5.g gVar = this.f88888o0;
            l0Var.b((Long[]) ((oh5.n) gVar).getValue());
            l0Var.a(this.f88861b);
            l0Var.a(Integer.valueOf(this.Q ? 1 : 0));
            l0Var.a(Integer.valueOf(this.S ? 1 : 0));
            l0Var.a(Long.valueOf(this.B));
            g0Var.c(16874, l0Var.d(new Object[l0Var.c()]));
            tj4.a.c(0);
            if (this.Q) {
                tj4.a.c(111);
                i16 = 1;
                tj4.a.b(d().f404791o, x61.b0.CTRL_INDEX, 1, true);
            } else {
                i16 = 1;
            }
            if (this.S) {
                tj4.a.c(113);
            }
            tj4.a.d(i16, this.Z);
            tj4.a.d(2, this.f88881l);
            long j38 = this.f88895u - this.f88877j;
            if (this.U) {
                tj4.a.d(10, this.Z);
                tj4.a.d(11, this.f88881l);
                tj4.a.d(12, j38);
                tj4.a.d(13, 0L);
                tj4.a.d(14, this.A - this.f88900z);
                tj4.a.d(15, this.f88898x - this.f88897w);
            } else {
                tj4.a.d(20, this.Z);
                tj4.a.d(21, this.f88881l);
                tj4.a.d(22, j38);
                tj4.a.d(23, 0L);
                if (!this.L) {
                    tj4.a.d(24, this.f88893s - this.f88892r);
                    tj4.a.c(107);
                }
            }
            String str3 = "[" + ph5.n0.e0(ph5.z.n0((Long[]) ((oh5.n) gVar).getValue(), 20), null, null, null, 0, null, null, 63, null) + ']';
            oh5.l lVar = new oh5.l("section", "[debug]");
            oh5.l lVar2 = new oh5.l("info", (String) ((oh5.n) this.f88867e).getValue());
            oh5.l lVar3 = new oh5.l("settings", h(""));
            oh5.l lVar4 = new oh5.l("section", "[process]");
            oh5.l lVar5 = new oh5.l("process", e());
            oh5.l lVar6 = new oh5.l("state", i());
            oh5.l lVar7 = new oh5.l("section", "[webview]");
            oh5.l lVar8 = new oh5.l("kind", this.f88878j0);
            oh5.l lVar9 = new oh5.l("state", k());
            oh5.l lVar10 = new oh5.l("section", "[tmpl]");
            oh5.l lVar11 = new oh5.l("uid", d().f404788i);
            oh5.l lVar12 = new oh5.l("tmplType", String.valueOf(d().f404783d));
            oh5.l lVar13 = new oh5.l(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(d().f404784e));
            oh5.l lVar14 = new oh5.l("md5", d().f404787h);
            oh5.l lVar15 = new oh5.l("time", m(d().f404790n));
            oh5.l lVar16 = new oh5.l("state", j());
            oh5.l lVar17 = new oh5.l("section", "[data]");
            oh5.l lVar18 = new oh5.l("dataSize", b(c() / 1024.0f, 2) + "Kb");
            oh5.l lVar19 = new oh5.l("dataTime", String.valueOf(this.f88866d0));
            oh5.l lVar20 = new oh5.l("cached", m(((Number) ((oh5.n) this.f88871g).getValue()).longValue()));
            oh5.l lVar21 = new oh5.l(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(((Number) ((oh5.n) this.f88873h).getValue()).intValue()));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f88865d);
            sb6.append('s');
            data.invoke("['FirstScreen', 'BindMP', 'WebView', 'WebViewUI', null, 'BindMM', 'JsAPI', 'GetA8Key', 'GetData', 'InjectData']", str3, ph5.c0.i(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, lVar19, lVar20, lVar21, new oh5.l("expire in", sb6.toString()), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(this.f88886n0)), new oh5.l("state", g())));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.Kv15862", "terry performance report:" + this.f88877j + '\n' + ph5.z.Y((Long[]) ((oh5.n) gVar).getValue(), null, null, null, 0, null, null, 63, null), null);
        }
    }

    public final String m(long j16) {
        String str = new SimpleDateFormat("MM/dd HH:mm:ss").format(new Date(j16));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public String toString() throws IOException {
        String str;
        Math.max(0L, this.A);
        Math.max(0L, this.A);
        ph5.z.Y((Long[]) ((oh5.n) this.f88888o0).getValue(), null, null, null, 0, null, null, 63, null);
        StringBuilder sb6 = new StringBuilder("\n            [debug]\n            info: ");
        sb6.append((String) ((oh5.n) this.f88867e).getValue());
        sb6.append("\n            settings: ");
        sb6.append(h("\n"));
        sb6.append("\n\n            [process]\n            process: ");
        sb6.append(e());
        sb6.append("\n            state: ");
        sb6.append(i());
        sb6.append("\n\n            [webview]\n            kind: ");
        sb6.append(this.f88878j0);
        sb6.append("\n            state: ");
        sb6.append(k());
        sb6.append("\n\n            [tmpl]\n            uid: ");
        sb6.append(d().f404788i);
        sb6.append("\n            tmplType: ");
        sb6.append(d().f404783d);
        sb6.append("\n            version: ");
        sb6.append(d().f404784e);
        sb6.append("\n            md5: ");
        sb6.append(d().f404787h);
        sb6.append("\n            time: ");
        sb6.append(m(d().f404790n));
        sb6.append("\n            state: ");
        sb6.append(j());
        sb6.append("\n\n            [data]\n            dataSize: ");
        sb6.append(b(c() / 1024.0f, 2));
        sb6.append("Kb\n            dataTime: ");
        sb6.append(this.f88866d0);
        sb6.append("\n            cached: ");
        sb6.append(m(((Number) ((oh5.n) this.f88871g).getValue()).longValue()));
        sb6.append("\n            version: ");
        sb6.append(((Number) ((oh5.n) this.f88873h).getValue()).intValue());
        sb6.append("\n            expire in: ");
        sb6.append(this.f88865d);
        sb6.append("s\n            scene: ");
        sb6.append(this.f88886n0);
        sb6.append("\n            state: ");
        sb6.append(g());
        sb6.append("\n\n            [performance](ms)\n            finishType: ");
        sb6.append(this.Y);
        sb6.append("\n            finishTime: ");
        sb6.append(this.Z);
        if (this.Z != Math.max(this.f88872g0, this.f88876i0)) {
            str = "/" + n(this.f88876i0, this);
        } else {
            str = "";
        }
        sb6.append(str);
        sb6.append("\n            firstScreenFinish: ");
        sb6.append(n(this.f88881l, this));
        sb6.append('/');
        sb6.append(n(this.f88876i0, this));
        sb6.append("\n            a8keyFinish: ");
        sb6.append(this.f88872g0);
        sb6.append("\n\n            client:\n            TmplCostTime: ");
        sb6.append(this.A - this.f88900z);
        sb6.append("\n            WebViewUICostTime: 0\n            NotifyPageCostTime: ");
        sb6.append(this.B - this.f88898x);
        sb6.append("\n\n            1.bindWebViewCostTime: ");
        sb6.append(this.f88860a0);
        sb6.append("\n            2.createWebViewCostTime: ");
        sb6.append(this.f88862b0);
        sb6.append("\n            3.getPageDataCostTime: ");
        sb6.append(this.f88866d0);
        sb6.append("\n            4.injectCostTime: ");
        sb6.append(n(this.f88864c0, this));
        sb6.append("\n            eval cost: ");
        sb6.append(this.f88875i);
        sb6.append("\n\n            js:\n            4.1.onReceivePageData: ");
        sb6.append(this.f88899y - this.f88887o);
        sb6.append("\n            5.ctWebCompile: ");
        sb6.append(this.f88885n);
        sb6.append("\n            6.renderTime: ");
        sb6.append(this.f88883m);
        sb6.append("\n\n            [js]webReceivePageDataTime: ");
        sb6.append(this.f88870f0);
        sb6.append("\n            a8KeyFinishTime: ");
        sb6.append(this.f88872g0);
        sb6.append("\n            getA8KeyCostTime: ");
        sb6.append(this.f88874h0);
        sb6.append("\n        ");
        return wk5.b0.b(sb6.toString());
    }
}
