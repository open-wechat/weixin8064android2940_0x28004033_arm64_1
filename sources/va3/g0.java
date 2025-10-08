package va3;

import android.content.Context;
import android.util.Base64;
import android.widget.FrameLayout;
import b94.e2;
import b94.k2;
import b94.n2;
import b94.p2;
import b94.v0;
import b94.x2;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.unit_rc.BaseObjectDef;
import f74.d3;
import f74.j4;
import f74.k8;
import f74.v4;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import gf5.yy;
import gf5.zy;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Future;
import p64.y0;
import pa0.z2;
import rd5.t0;
import urgen.ur_0025.UR_65C4;
import urgen.ur_0025.UR_C8FE;
import vj.i9;
import vj.q8;
import vj.u8;
import vj.u9;
import vj.v9;
import wk5.n0;
import wq4.v06;

/* loaded from: classes9.dex */
public class g0 extends y45.r {

    /* renamed from: e */
    public final FrameLayout f380625e;

    /* renamed from: f */
    public final e64.t f380626f;

    /* renamed from: g */
    public final String f380627g;

    /* renamed from: h */
    public long f380628h;

    /* renamed from: i */
    public final v06 f380629i;

    /* renamed from: m */
    public d3 f380630m;

    /* renamed from: n */
    public boolean f380631n;

    /* renamed from: o */
    public final TingMusicLyricsView f380632o;

    /* renamed from: p */
    public boolean f380633p;

    /* renamed from: q */
    public final x2 f380634q;

    /* renamed from: r */
    public boolean f380635r;

    /* renamed from: s */
    public Future f380636s;

    /* renamed from: t */
    public int f380637t;

    /* renamed from: u */
    public boolean f380638u;

    /* renamed from: v */
    public boolean f380639v;

    /* renamed from: w */
    public boolean f380640w;

    /* renamed from: x */
    public final int f380641x;

    static {
        new HashMap();
    }

    public g0(String str, FrameLayout container, e64.j0 j0Var, e64.t tVar) {
        String str2;
        kotlin.jvm.internal.o.g(container, "container");
        this.f380625e = container;
        this.f380626f = tVar;
        this.f380627g = "MicroMsg.TingPullDownView";
        v06 v06Var = new v06();
        this.f380629i = v06Var;
        Context context = container.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TingMusicLyricsView tingMusicLyricsView = new TingMusicLyricsView(context);
        container.addView(tingMusicLyricsView);
        this.f380632o = tingMusicLyricsView;
        if (j0Var != null) {
            try {
                str2 = j0Var.f219192g;
            } catch (Exception e16) {
                m2.e(m(), "getOftenRead exp: %s", e16.getMessage());
            }
        } else {
            str2 = null;
        }
        v06Var.parseFrom(Base64.decode(str2, 2));
        m2.j(m(), "bindMvView " + hashCode(), null);
        this.f380634q = new e0(this);
        this.f380641x = 1;
    }

    @Override // y45.r
    public void a() {
        m2.j(m(), "beforeJumpDetail", null);
        ((t0) t0.f344539d).B(new z(this));
    }

    @Override // y45.r
    public void b() {
        a();
    }

    @Override // y45.r
    public long c() {
        return this.f380641x;
    }

    @Override // y45.r
    public void f() {
        this.f429916d = false;
        m2.j(m(), "Ting.onPostClose", null);
        this.f380635r = false;
        Future future = this.f380636s;
        Boolean boolValueOf = future != null ? Boolean.valueOf(future.cancel(false)) : null;
        boolean z16 = gp.b.y() || gp.b.F(this.f380625e.getContext(), false);
        boolean z17 = x8.H1(this.f380628h) >= 5;
        if (kotlin.jvm.internal.o.b(((k8) n()).sa().o(), this.f380630m)) {
            m2.j(m(), "onPostClose task not change", null);
        } else {
            m2.j(m(), "onPostClose stop current task", null);
            d3 d3Var = this.f380630m;
            if (d3Var != null) {
                ((do5.n) ((z74.b0) d3Var).F()).stop();
            }
        }
        d3 d3Var2 = this.f380630m;
        if (d3Var2 != null) {
            ((z74.b0) d3Var2).m1(this.f380634q);
        }
        this.f380630m = null;
        m2.j(m(), "onPostClose@" + hashCode() + ' ' + z16 + ' ' + this.f380639v + ' ' + z17 + ' ' + this.f380638u + " 0 " + this.f380637t + ", cancelRet: " + boolValueOf, null);
        TingMusicLyricsView tingMusicLyricsView = this.f380632o;
        if (tingMusicLyricsView != null) {
            tingMusicLyricsView.b();
        }
    }

    @Override // y45.r
    public void g() {
        fz fzVarD;
        boolean z16 = true;
        this.f429916d = true;
        m2.j(m(), "Ting.onPostOpen", null);
        TingMusicLyricsView tingMusicLyricsView = this.f380632o;
        if (tingMusicLyricsView != null) {
            tingMusicLyricsView.a();
        }
        this.f380638u = ((k8) n()).cb();
        this.f380640w = true;
        boolean zB = false;
        this.f380639v = false;
        v06 v06Var = this.f380629i;
        String str = v06Var.f412142d;
        if (str != null && !n0.K(str)) {
            z16 = false;
        }
        if (z16) {
            m2.e(m(), "onPostOpenInner listen_id is null or blank", null);
            return;
        }
        if (this.f380638u) {
            i9 i9VarN = n();
            String listen_id = v06Var.f412142d;
            kotlin.jvm.internal.o.f(listen_id, "listen_id");
            ((k8) i9VarN).getClass();
            e2 e2VarH0 = o74.r.f317237d.h0();
            if (e2VarH0 != null && v4.b(e2VarH0).h()) {
                kb0 kb0VarC = v4.c(e2VarH0);
                zB = kotlin.jvm.internal.o.b((kb0VarC == null || (fzVarD = kb0VarC.d()) == null) ? null : fzVarD.getListenId(), listen_id);
            }
            this.f380639v = zB;
            if (!zB) {
                o();
                kotlin.jvm.internal.o.d(str);
                l(str);
            }
        } else {
            kotlin.jvm.internal.o.d(str);
            l(str);
        }
        m2.j(m(), "onPostOpen@" + hashCode() + ' ' + this.f380639v + "  " + this.f380638u, null);
        this.f380628h = x8.i1();
    }

    @Override // v55.i0
    public String getTag() {
        return "TingPullDownView";
    }

    @Override // y45.r
    public void h() {
        this.f380640w = false;
        m2.j(m(), "Ting.onPreClose needShowFloatBallWhenClose: " + this.f380633p, null);
        if (this.f380633p) {
            ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).getClass();
            y0.f325511a.a(true);
            this.f380633p = false;
        }
    }

    @Override // y45.r
    public void i() {
        boolean zDa = ((j4) ((u8) bv4.n0.c(u8.class))).da();
        this.f380633p = zDa;
        if (zDa) {
            ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).Ba(true);
        }
        m2.j(m(), "Ting.onPreOpen hasTingFloatBallBefore: " + zDa, null);
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).getClass();
        y0.f325511a.a(false);
    }

    @Override // y45.r
    public void j(float f16) {
    }

    public final void l(String listenId) {
        String str;
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        d3 d3Var = this.f380630m;
        h0Var.f292782d = d3Var;
        if (d3Var != null) {
            m2.j(m(), "doPlay do not createPlayer", null);
            return;
        }
        d3 d3VarT = ((k8) n()).sa().T(false, ((z2) ((q8) bv4.n0.c(q8.class))).Fa() ? g74.a.f236594n : g74.a.f236588e);
        h0Var.f292782d = d3VarT;
        this.f380630m = d3VarT;
        m2.j(m(), "doPlay createPlayer", null);
        a0 a0Var = new a0(new WeakReference(this));
        if (!this.f380631n) {
            v06 v06Var = this.f380629i;
            String str2 = v06Var.f412142d;
            if (!(str2 == null || n0.K(str2))) {
                this.f380631n = true;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                zy zyVar = new zy();
                yy yyVar = new yy();
                yyVar.f246487d = v06Var.f412142d;
                boolean[] zArr = yyVar.f246494n;
                zArr[1] = true;
                yyVar.f246491h = true;
                zArr[11] = true;
                yyVar.f246488e = 1;
                zArr[2] = true;
                zyVar.f246796d.add(yyVar);
                zyVar.f246798f[3] = true;
                byte[] byteArray = zyVar.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                lVar.f66574a = new u9(byteArray);
                lVar.f66575b = new v9();
                lVar.f66576c = "/cgi-bin/mmlistenappsvr/articlegettext";
                lVar.f66577d = 5950;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                m2.j(m(), "getMMListenItem callback listenId = " + v06Var.f412142d, null);
                c3.d(oVarA, new c0(this, a0Var), false);
            }
        }
        vc0 vc0Var = vc0.TingScene_UnDefined;
        x74.e eVar = new x74.e(null, 0, 2001, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        x74.f fVar = eVar.f421313s;
        fVar.f421324g = listenId;
        e64.t tVar = this.f380626f;
        if (tVar != null && (str = tVar.f219342h) != null) {
            fVar.f421321d.put("textstatus", str);
        }
        x74.l.r(eVar, false, null, null, 12, null);
        ((z74.b0) ((d3) h0Var.f292782d)).w0(this.f380634q);
        int i16 = p2.f13487e;
        BaseObjectDef baseObjectDef = (n2) UR_65C4.UR_C306(new String[]{listenId});
        kotlin.jvm.internal.o.e(baseObjectDef, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.ur.PlayTaskService");
        ((do5.c) baseObjectDef).o0(2001);
        e2 e2VarF = ((z74.b0) ((d3) h0Var.f292782d)).F();
        b0 b0Var = new b0(h0Var);
        v0 v0Var = new v0();
        v0Var.f13520g = b0Var;
        UR_C8FE.UR_3FE9(((k2) e2VarF).getCppPointer(), baseObjectDef, v0Var);
    }

    public String m() {
        return this.f380627g;
    }

    public i9 n() {
        return (i9) bv4.n0.c(i9.class);
    }

    public void o() {
        this.f380637t = ((k8) n()).ma();
        ((k8) n()).Hb();
        ((k8) n()).ya();
    }

    @Override // y45.r, d05.g
    public void onDestroy() {
        m2.j(m(), "onDestroy@" + hashCode(), null);
    }
}
