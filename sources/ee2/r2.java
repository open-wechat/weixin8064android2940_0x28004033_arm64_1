package ee2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.w8;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.live.plugin.a50;
import com.tencent.mm.plugin.finder.live.plugin.a60;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.c8;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import com.tencent.mm.plugin.finder.live.plugin.d5;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.plugin.finder.live.plugin.h8;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.hv;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.j5;
import com.tencent.mm.plugin.finder.live.plugin.j8;
import com.tencent.mm.plugin.finder.live.plugin.k70;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.plugin.kn;
import com.tencent.mm.plugin.finder.live.plugin.l60;
import com.tencent.mm.plugin.finder.live.plugin.ll;
import com.tencent.mm.plugin.finder.live.plugin.mx;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.o5;
import com.tencent.mm.plugin.finder.live.plugin.o8;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.q5;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.s3;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.tx;
import com.tencent.mm.plugin.finder.live.plugin.ul;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.v5;
import com.tencent.mm.plugin.finder.live.plugin.v9;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.rtmp.TXLivePlayConfig;
import md2.k4;
import org.json.JSONException;
import p62.z3;
import pp2.qa;
import qb2.dd;
import qb2.nc;
import qb2.w6;
import tw4.u7;
import yc2.h4;
import yc2.i4;
import zd2.c6;

/* loaded from: classes3.dex */
public final class r2 extends w62.e {
    public oz A;
    public mx B;
    public tx C;
    public fy D;
    public hv E;
    public ev F;
    public ev G;
    public re2.f H;
    public se2.n I;

    /* renamed from: J */
    public cp2.e f220683J;
    public cp2.k0 K;
    public com.tencent.mm.plugin.finder.live.plugin.w0 L;
    public com.tencent.mm.plugin.finder.live.plugin.y0 M;
    public rk N;
    public ll O;
    public ul P;
    public o8 Q;
    public v5 R;
    public kn S;
    public no T;
    public ni U;
    public s3 V;
    public x00 W;
    public iv X;
    public ka Y;
    public v10 Z;

    /* renamed from: a0 */
    public j5 f220684a0;

    /* renamed from: b0 */
    public h8 f220685b0;

    /* renamed from: c0 */
    public q5 f220686c0;

    /* renamed from: d0 */
    public eh f220687d0;

    /* renamed from: e0 */
    public int f220688e0;

    /* renamed from: f0 */
    public View f220689f0;

    /* renamed from: g */
    public final String f220690g;

    /* renamed from: g0 */
    public v9 f220691g0;

    /* renamed from: h */
    public h90 f220692h;

    /* renamed from: h0 */
    public ka2.w f220693h0;

    /* renamed from: i */
    public o5 f220694i;

    /* renamed from: i0 */
    public sa f220695i0;

    /* renamed from: j */
    public k70 f220696j;

    /* renamed from: j0 */
    public j8 f220697j0;

    /* renamed from: k */
    public za0 f220698k;

    /* renamed from: k0 */
    public l60 f220699k0;

    /* renamed from: l */
    public sg f220700l;

    /* renamed from: l0 */
    public a50 f220701l0;

    /* renamed from: m */
    public c8 f220702m;

    /* renamed from: m0 */
    public boolean f220703m0;

    /* renamed from: n */
    public ul2.t f220704n;

    /* renamed from: n0 */
    public boolean f220705n0;

    /* renamed from: o */
    public vf f220706o;

    /* renamed from: o0 */
    public int f220707o0;

    /* renamed from: p */
    public a60 f220708p;

    /* renamed from: p0 */
    public final e4 f220709p0;

    /* renamed from: q */
    public d5 f220710q;

    /* renamed from: r */
    public yw f220711r;

    /* renamed from: s */
    public bu f220712s;

    /* renamed from: t */
    public cz f220713t;

    /* renamed from: u */
    public av f220714u;

    /* renamed from: v */
    public v40 f220715v;

    /* renamed from: w */
    public a80 f220716w;

    /* renamed from: x */
    public pb0 f220717x;

    /* renamed from: y */
    public n6 f220718y;

    /* renamed from: z */
    public nr f220719z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f220690g = "FinderLiveSecondaryStartUIC";
        this.f220709p0 = new e4("LiveCommonInfoPlugin::Timer", (d4) new q2(this), true);
    }

    public static final View f(r2 r2Var, int i16, View view) {
        r2Var.getClass();
        View viewInflate = ((ViewStub) view.findViewById(i16)).inflate();
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x029c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(ee2.r2 r27, android.view.View r28, int r29, java.lang.Object r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ee2.r2.g(ee2.r2, android.view.View, int, java.lang.Object):void");
    }

    @Override // w62.e
    public void e(td2.b baseRouter) throws JSONException {
        FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView;
        ViewStub viewStub;
        ViewStub viewStub2;
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        super.e(baseRouter);
        nc.f334681a.w();
        zd2.v0 v0Var = (zd2.v0) c(zd2.v0.class);
        String strE = np2.c.e(this.f389177b);
        kotlin.jvm.internal.o.g(strE, "<set-?>");
        v0Var.f444185n = strE;
        com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(baseRouter, ((zd2.v0) c(zd2.v0.class)).f444185n, false, 2, null);
        td2.b bVar = this.f389178c;
        if (bVar != null) {
            this.f220692h = (h90) m(new y(bVar));
            this.D = (fy) m(new j0(this, bVar));
            this.C = (tx) m(new u0(this, bVar));
            this.B = (mx) m(new f1(this, bVar));
            this.f220696j = (k70) m(new q1(bVar));
            this.H = (re2.f) m(new w1(bVar));
            this.f220683J = (cp2.e) m(new x1(bVar));
            this.K = (cp2.k0) m(new y1(bVar));
            this.L = (com.tencent.mm.plugin.finder.live.plugin.w0) m(new z1(bVar));
            this.M = (com.tencent.mm.plugin.finder.live.plugin.y0) m(new p(bVar));
            this.f220698k = (za0) m(new q(bVar));
            this.f220700l = (sg) m(new r(bVar));
            ViewGroup viewGroup = (ViewGroup) bVar.findViewById(R.id.jp);
            this.f220704n = viewGroup != null ? new ul2.t(viewGroup, bVar) : null;
            this.f220708p = (a60) m(new s(bVar));
            this.f220706o = (vf) m(new t(bVar));
            this.f220707o0 = R.id.eqz;
            d5 d5Var = (d5) m(new u(bVar));
            this.f220710q = d5Var;
            if (d5Var != null) {
                k4 k4Var = k4.f304092a;
                d5Var.f106337s = k4Var.X1(this.f389186a) || k4Var.D1(this.f389186a);
            }
            this.f220711r = (yw) m(new v(bVar));
            this.f220712s = (bu) m(new w(bVar));
            this.f220713t = (cz) m(new x(bVar, this));
            this.f220714u = (av) m(new z(bVar));
            this.f220702m = (c8) m(new c0(bVar));
            this.X = (iv) m(new d0(bVar));
            this.f220719z = (nr) m(new e0(bVar));
            this.A = (oz) m(new f0(bVar));
            this.f220718y = (n6) m(new h0(bVar));
            this.f220694i = (o5) m(new i0(bVar));
            this.f220717x = (pb0) m(new k0(bVar));
            this.I = (se2.n) m(new l0(bVar));
            if (nc.f334703o) {
                this.P = (ul) m(new m0(bVar));
            } else {
                this.O = (ll) m(new n0(bVar));
            }
            this.S = (kn) m(new o0(bVar, this));
            no noVar = this.T;
            if (noVar == null) {
                noVar = (no) m(new p0(bVar));
            }
            this.T = noVar;
            if (noVar != null) {
                noVar.K0(8);
            }
            this.V = (s3) m(new q0(bVar));
            this.Y = (ka) m(new r0(bVar));
            this.f220697j0 = (j8) m(new s0(bVar));
            this.Z = (v10) m(new t0(bVar));
            this.f220685b0 = (h8) m(new v0(bVar));
            this.f220691g0 = (v9) m(new w0(bVar));
            this.f220684a0 = (j5) m(new x0(bVar));
            this.f220686c0 = (q5) m(new z0(bVar));
            this.f220687d0 = (eh) m(new a1(bVar));
            this.f220693h0 = (ka2.w) m(new b1(bVar));
            this.f220699k0 = (l60) m(new e1(bVar));
            if (bVar.isLandscape()) {
                finderLiveGameWelfareTaskProgressView = (FinderLiveGameWelfareTaskProgressView) bVar.findViewById(R.id.ezi);
            } else {
                sg sgVar = this.f220700l;
                finderLiveGameWelfareTaskProgressView = sgVar != null ? (FinderLiveGameWelfareTaskProgressView) sgVar.f3734d.findViewById(R.id.ezi) : null;
            }
            this.U = (ni) m(new g1(bVar, finderLiveGameWelfareTaskProgressView));
            this.N = (rk) m(new i1(this, bVar));
            rk rkVar = this.N;
            if (rkVar != null) {
                rkVar.K0(8);
            }
            this.Q = (o8) m(new k1(bVar));
            ((aa0.x) bv4.n0.c(aa0.x.class)).getClass();
            this.R = (v5) m(new l1(bVar));
            this.f220689f0 = bVar.findViewById(R.id.fin);
            oz ozVar = this.A;
            if (ozVar != null) {
                ozVar.K0(4);
            }
            if (this.f220715v == null) {
                this.f220715v = (v40) m(new m1(bVar));
                v40 v40Var = this.f220715v;
                if (v40Var != null) {
                    v40Var.K0(8);
                }
            }
            if (this.W == null && (viewStub2 = (ViewStub) bVar.findViewById(R.id.ff8)) != null) {
                this.W = (x00) m(new n1(viewStub2, bVar));
                x00 x00Var = this.W;
                if (x00Var != null) {
                    x00Var.K0(8);
                }
            }
            if (this.f220701l0 == null && (viewStub = (ViewStub) bVar.findViewById(R.id.fjb)) != null) {
                a50 a50Var = (a50) m(new o1(viewStub, bVar));
                this.f220701l0 = a50Var;
                if (a50Var != null) {
                    a50Var.K0(8);
                }
            }
            this.f220695i0 = (sa) m(new p1(bVar));
            j();
            com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(bVar, false, 1, null);
            k70 k70Var = this.f220696j;
            if (k70Var != null) {
                k70Var.K0(8);
            }
            za0 za0Var = this.f220698k;
            if (za0Var != null) {
                za0Var.K0(8);
            }
            sg sgVar2 = this.f220700l;
            if (sgVar2 != null) {
                sgVar2.K0(8);
            }
            ul2.t tVar = this.f220704n;
            if (tVar != null) {
                tVar.K0(8);
            }
            a60 a60Var = this.f220708p;
            if (a60Var != null) {
                a60Var.K0(8);
            }
            vf vfVar = this.f220706o;
            if (vfVar != null) {
                vfVar.K0(8);
            }
            d5 d5Var2 = this.f220710q;
            if (d5Var2 != null) {
                d5Var2.K0(8);
            }
            yw ywVar = this.f220711r;
            if (ywVar != null) {
                ywVar.K0(8);
            }
            bu buVar = this.f220712s;
            if (buVar != null) {
                buVar.K0(8);
            }
            cz czVar = this.f220713t;
            if (czVar != null) {
                czVar.K0(8);
            }
            av avVar = this.f220714u;
            if (avVar != null) {
                avVar.K0(8);
            }
            nr nrVar = this.f220719z;
            if (nrVar != null) {
                nrVar.K0(8);
            }
            n6 n6Var = this.f220718y;
            if (n6Var != null) {
                n6Var.K0(8);
            }
            v40 v40Var2 = this.f220715v;
            if (v40Var2 != null) {
                v40Var2.K0(8);
            }
            a80 a80Var = this.f220716w;
            if (a80Var != null) {
                a80Var.K0(8);
            }
            o5 o5Var = this.f220694i;
            if (o5Var != null) {
                o5Var.K0(8);
            }
            re2.f fVar = this.H;
            if (fVar != null) {
                fVar.K0(8);
            }
            se2.n nVar = this.I;
            if (nVar != null) {
                nVar.K0(8);
            }
            cp2.e eVar = this.f220683J;
            if (eVar != null) {
                eVar.K0(8);
            }
            cp2.k0 k0Var = this.K;
            if (k0Var != null) {
                k0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = this.L;
            if (w0Var != null) {
                w0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.y0 y0Var = this.M;
            if (y0Var != null) {
                y0Var.K0(8);
            }
            ni niVar = this.U;
            if (niVar != null) {
                niVar.K0(8);
            }
            s3 s3Var = this.V;
            if (s3Var != null) {
                s3Var.K0(8);
            }
            x00 x00Var2 = this.W;
            if (x00Var2 != null) {
                x00Var2.K0(8);
            }
            ka kaVar = this.Y;
            if (kaVar != null) {
                kaVar.K0(8);
            }
            j8 j8Var = this.f220697j0;
            if (j8Var != null) {
                j8Var.K0(8);
            }
            o8 o8Var = this.Q;
            if (o8Var != null) {
                o8Var.K0(8);
            }
            v5 v5Var = this.R;
            if (v5Var != null) {
                v5Var.K0(8);
            }
            ll llVar = this.O;
            if (llVar != null) {
                llVar.K0(8);
            }
            ul ulVar = this.P;
            if (ulVar != null) {
                ulVar.K0(8);
            }
            kn knVar = this.S;
            if (knVar != null) {
                knVar.K0(8);
            }
            no noVar2 = this.T;
            if (noVar2 != null) {
                noVar2.K0(8);
            }
            v10 v10Var = this.Z;
            if (v10Var != null) {
                v10Var.K0(8);
            }
            h8 h8Var = this.f220685b0;
            if (h8Var != null) {
                h8Var.K0(8);
            }
            v9 v9Var = this.f220691g0;
            if (v9Var != null) {
                v9Var.K0(8);
            }
            av avVar2 = this.f220714u;
            if (avVar2 != null) {
                avVar2.B1();
            }
            iv ivVar = this.X;
            if (ivVar != null) {
                ivVar.K0(8);
            }
            j5 j5Var = this.f220684a0;
            if (j5Var != null) {
                j5Var.K0(8);
            }
            q5 q5Var = this.f220686c0;
            if (q5Var != null) {
                q5Var.K0(8);
            }
            eh ehVar = this.f220687d0;
            if (ehVar != null) {
                ehVar.K0(8);
            }
            ka2.w wVar = this.f220693h0;
            if (wVar != null) {
                wVar.K0(8);
            }
            sa saVar = this.f220695i0;
            if (saVar != null) {
                saVar.K0(8);
            }
            a50 a50Var2 = this.f220701l0;
            if (a50Var2 != null) {
                a50Var2.K0(8);
            }
            if (this.E == null) {
                hv hvVar = (hv) m(new r1(bVar));
                this.E = hvVar;
                if (hvVar != null) {
                    hvVar.K0(8);
                }
            }
            if (this.F == null) {
                this.F = (ev) m(new t1((ViewGroup) bVar.findViewById(R.id.ffu), bVar));
                ev evVar = this.F;
                if (evVar != null) {
                    evVar.K0(8);
                }
            }
            if (this.G == null) {
                ev evVar2 = (ev) m(new v1((ViewGroup) bVar.findViewById(R.id.eqx), bVar));
                this.G = evVar2;
                if (evVar2 != null) {
                    evVar2.K0(8);
                }
            }
            td2.b bVar2 = this.f389178c;
            if (bVar2 != null) {
                bVar2.showProgressWithBlurBg(((zd2.v0) c(zd2.v0.class)).f444185n);
            }
        }
        baseRouter.setExternalCallback(new f2(this, baseRouter));
    }

    public final void h() {
        td2.b bVar = this.f389178c;
        if (bVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f220690g, "checkMiniWindow:" + bVar + ".checkMiniWin", null);
            if (bVar.getCheckMiniWin()) {
                return;
            }
            n();
            this.f220709p0.d();
            bVar.setCheckMiniWin(true);
        }
    }

    public final void i(boolean z16) throws Throwable {
        View rootView;
        if (!z16) {
            td2.b bVar = this.f389178c;
            u7.makeText((bVar == null || (rootView = bVar.getRootView()) == null) ? null : rootView.getContext(), this.f389177b.getResources().getString(R.string.ecc), 0).show();
        }
        if (((zd2.v0) c(zd2.v0.class)).C3() == 1) {
            String str = "chooseAudienceMode CDN fromMiniWin:" + z16 + ", liveRoomModel:" + ((zd2.x0) c(zd2.x0.class)).f444319s;
            String str2 = this.f220690g;
            com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
            vh0.i iVar = ((zd2.x0) c(zd2.x0.class)).f444319s;
            if (iVar != null) {
                ei0.v0 v0Var = this.f389180e;
                if (v0Var != null) {
                    sh0.h.j(v0Var, iVar, false, false, 6, null);
                }
                ei0.v0 v0Var2 = this.f389180e;
                ni0.s sVar = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
                if (sVar != null) {
                    sVar.c1(iVar.f381704b);
                }
                h90 h90Var = this.f220692h;
                if (h90Var != null) {
                    h90Var.E1(false);
                }
                d9 d9Var = d9.f96622a;
                String str3 = "RV_VISITOR_" + ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0);
                w8 w8Var = y8.f97209a;
                d9.e(d9Var, str3, y8.f97218j.f97187b, null, false, false, false, 60, null);
                h90 h90Var2 = this.f220692h;
                if (h90Var2 != null) {
                    k4 k4Var = k4.f304092a;
                    TXLivePlayConfig tXLivePlayConfigG0 = k4Var.g0(str2);
                    tb2.e eVar = this.f389186a;
                    td2.b bVar2 = this.f389178c;
                    h90.D1(h90Var2, 0, tXLivePlayConfigG0, k4Var.U0(eVar, bVar2 != null ? bVar2.isLandscape() : false, this.f220705n0), false, false, new k(z16, this), null, 89, null);
                }
                h90 h90Var3 = this.f220692h;
                if (h90Var3 != null) {
                    h90Var3.K0(0);
                }
                ei0.v0 v0Var3 = this.f389180e;
                di0.b bVar3 = v0Var3 instanceof di0.b ? (di0.b) v0Var3 : null;
                if (bVar3 != null) {
                    long j16 = ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0);
                    h90 h90Var4 = this.f220692h;
                    xh0.w wVarY1 = h90Var4 != null ? h90Var4.y1() : null;
                    h90 h90Var5 = this.f220692h;
                    bVar3.W0(j16, wVarY1, h90Var5 != null ? h90Var5.z1() : null);
                }
            }
        }
    }

    public final void j() {
        td2.b bVar = this.f389178c;
        if (bVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f220690g, "user:" + ((zd2.v0) c(zd2.v0.class)).f444185n + ",bind shop:" + ((c6) c(c6.class)).A3(), null);
            if (this.V == null || !((c6) c(c6.class)).A3()) {
                return;
            }
            a80 a80Var = (a80) m(new a2(bVar));
            this.f220716w = a80Var;
            if (a80Var != null) {
                a80Var.y0();
            }
        }
    }

    public final void k() {
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(this.f389177b));
        ((zd2.v0) c(zd2.v0.class)).S6(s1VarB != null ? s1VarB.field_liveSwitchFlag : 0L);
        w6.f335063a.i();
        z3.f325255n.a(((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0));
        StringBuilder sb6 = new StringBuilder("joinLive anchorStatusFlag:");
        sb6.append(((zd2.v0) c(zd2.v0.class)).f444195p);
        sb6.append(" switchFlag:");
        sb6.append(s1VarB != null ? Long.valueOf(s1VarB.field_liveSwitchFlag) : null);
        sb6.append(" giftFuncEnabel:");
        sb6.append(((zd2.v0) c(zd2.v0.class)).f444145f3);
        sb6.append(" linkMicFuncEnabel:");
        sb6.append(((zd2.d4) c(zd2.d4.class)).H);
        com.tencent.mm.sdk.platformtools.m2.j(this.f220690g, sb6.toString(), null);
        ld2.g2.f297647a.f("secondary_joinLive", ((zd2.v0) c(zd2.v0.class)).f444195p);
        dd ddVarJ = nc.f334681a.j(this.f389178c);
        if (ddVarJ != null) {
            ((qb2.e4) ddVarJ).C(this.f389177b, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0), 1, new b2(this));
        }
    }

    public final void l() {
        String strValueOf;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        h4 h4Var = yc2.h0.f433913i;
        if (h4Var.Y) {
            yc2.w1 w1Var = yc2.w1.f434651e;
            strValueOf = String.valueOf(4);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.Y = false;
        } else {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            if (ex1.a.f224473p) {
                yc2.w1 w1Var2 = yc2.w1.f434651e;
                strValueOf = String.valueOf(5);
            } else {
                yc2.w1 w1Var3 = yc2.w1.f434651e;
                strValueOf = String.valueOf(3);
            }
        }
        String str = strValueOf;
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434004g, str, null, 4, null);
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i m(di5.a aVar) {
        try {
            return (com.tencent.mm.plugin.finder.live.plugin.i) aVar.invoke();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f220690g, "safetyInflate exception", th6);
            k4.f304092a.E("onSelected exception msg: " + th6.getMessage());
            throw null;
        }
    }

    public final void n() {
        ei0.v0 v0Var;
        boolean z16;
        vh0.p pVar;
        vh0.p pVar2;
        vh0.p pVar3;
        vh0.p pVar4;
        td2.b bVar = this.f389178c;
        if (bVar != null) {
            StringBuilder sb6 = new StringBuilder("stopLiveVideo,float mode:");
            ei0.v0 v0Var2 = this.f389180e;
            sb6.append((v0Var2 == null || (pVar4 = v0Var2.D) == null) ? null : Boolean.valueOf(pVar4.f()));
            sb6.append(", normal mode:");
            ei0.v0 v0Var3 = this.f389180e;
            sb6.append((v0Var3 == null || (pVar3 = v0Var3.D) == null) ? null : Boolean.valueOf(pVar3.i()));
            sb6.append(",manual closed:");
            sb6.append(bVar.isManualClosed());
            sb6.append(", needMiniWindow:");
            sb6.append(((zd2.v0) c(zd2.v0.class)).E1);
            sb6.append(", start:");
            sb6.append(bVar.isLiveStarted());
            sb6.append(",finish:");
            td2.b bVar2 = this.f389178c;
            sb6.append(bVar2 != null ? Boolean.valueOf(bVar2.isLiveFinished()) : null);
            String string = sb6.toString();
            String str = this.f220690g;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            if (bVar.isManualClosed() || !bVar.isLiveStarted() || bVar.isLiveFinished()) {
                ei0.v0 v0Var4 = this.f389180e;
                if (((v0Var4 == null || (pVar = v0Var4.D) == null || !pVar.i()) ? false : true) && ((z16 = (v0Var = this.f389180e) instanceof di0.b))) {
                    di0.b bVar3 = z16 ? (di0.b) v0Var : null;
                    if (bVar3 != null) {
                        bVar3.Y0();
                        return;
                    }
                    return;
                }
                return;
            }
            ei0.v0 v0Var5 = this.f389180e;
            if (((v0Var5 == null || (pVar2 = v0Var5.D) == null || !pVar2.i()) ? false : true) && bVar.needMiniWindow() && !ah0.v.y(((zd2.v0) c(zd2.v0.class)).W1, 2048)) {
                Bundle bundle = new Bundle();
                td2.b bVar4 = this.f389178c;
                bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", bVar4 != null ? bVar4.needRemoveActivity() : false);
                td2.b bVar5 = this.f389178c;
                bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", bVar5 != null && bVar5.isSwipeBack() ? 1 : 3);
                bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
                g70.f fVar = (g70.f) ((h70.j) bv4.n0.c(h70.j.class));
                AppCompatActivity appCompatActivity = this.f389177b;
                if (fVar.ya(appCompatActivity)) {
                    td2.b bVar6 = this.f389178c;
                    if (bVar6 != null) {
                        bVar6.setMiniWinPermission(false);
                    }
                    td2.b bVar7 = this.f389178c;
                    if (bVar7 != null) {
                        bVar7.statusChange(aj0.b.B, bundle);
                    }
                    l();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e(str, "showVideoTalking, permission denied", null);
                td2.b bVar8 = this.f389178c;
                if (bVar8 != null) {
                    bVar8.setMiniWinPermission(true);
                }
                td2.b bVar9 = this.f389178c;
                if (bVar9 != null) {
                    aj0.c.e(bVar9, aj0.b.D, null, 2, null);
                }
                h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
                String string2 = appCompatActivity.getString(R.string.gff);
                c2 c2Var = new c2(this);
                String strA = po4.a.a();
                ((g70.f) iVar).getClass();
                RequestFloatWindowPermissionDialog.I6(appCompatActivity, 21, string2, c2Var, false, false, strA);
            }
        }
    }
}
