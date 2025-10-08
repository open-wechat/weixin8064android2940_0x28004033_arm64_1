package fe2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.ai;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.be0;
import com.tencent.mm.plugin.finder.live.plugin.bi;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.c8;
import com.tencent.mm.plugin.finder.live.plugin.cb;
import com.tencent.mm.plugin.finder.live.plugin.ci;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import com.tencent.mm.plugin.finder.live.plugin.dc;
import com.tencent.mm.plugin.finder.live.plugin.ef0;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.ei;
import com.tencent.mm.plugin.finder.live.plugin.eu;
import com.tencent.mm.plugin.finder.live.plugin.ev;
import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.fh;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.plugin.finder.live.plugin.g80;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.he0;
import com.tencent.mm.plugin.finder.live.plugin.hh0;
import com.tencent.mm.plugin.finder.live.plugin.hv;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.jg;
import com.tencent.mm.plugin.finder.live.plugin.k70;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.plugin.kh;
import com.tencent.mm.plugin.finder.live.plugin.kn;
import com.tencent.mm.plugin.finder.live.plugin.l60;
import com.tencent.mm.plugin.finder.live.plugin.lc;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import com.tencent.mm.plugin.finder.live.plugin.lj0;
import com.tencent.mm.plugin.finder.live.plugin.m10;
import com.tencent.mm.plugin.finder.live.plugin.ma;
import com.tencent.mm.plugin.finder.live.plugin.mg0;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.live.plugin.mx;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.ne0;
import com.tencent.mm.plugin.finder.live.plugin.ni;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.pd;
import com.tencent.mm.plugin.finder.live.plugin.q80;
import com.tencent.mm.plugin.finder.live.plugin.rg0;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.si0;
import com.tencent.mm.plugin.finder.live.plugin.tf0;
import com.tencent.mm.plugin.finder.live.plugin.tx;
import com.tencent.mm.plugin.finder.live.plugin.uf0;
import com.tencent.mm.plugin.finder.live.plugin.ug0;
import com.tencent.mm.plugin.finder.live.plugin.ul;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.v9;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.vf0;
import com.tencent.mm.plugin.finder.live.plugin.wc;
import com.tencent.mm.plugin.finder.live.plugin.wh;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.plugin.xh;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import com.tencent.mm.plugin.finder.live.plugin.ya;
import com.tencent.mm.plugin.finder.live.plugin.yg;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.trtc.TRTCCloudDef;
import dz0.pa;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.kc;
import org.json.JSONException;
import pp2.b8;
import qb2.aa;
import qb2.nc;
import wq4.al2;
import wq4.ay1;
import wq4.ay2;
import wq4.dk1;
import wq4.i52;
import wq4.jp1;
import wq4.jx3;
import wq4.lg1;
import wq4.mz3;
import wq4.ps;
import wq4.rz3;
import wq4.tz3;
import wq4.u52;
import wq4.uz3;
import wq4.zx2;
import x52.nl;
import y62.at;
import y62.xu;
import zd2.x6;

/* loaded from: classes3.dex */
public final class l5 extends w62.f implements sh0.i, bc2.a {

    /* renamed from: u1 */
    public static final i f228148u1 = new i(null);
    public n62.h A;
    public g80 A0;
    public uc2.r B;
    public lf0 B0;
    public lj0 C;
    public ul2.t C0;
    public mk0 D;
    public boolean D0;
    public com.tencent.mm.plugin.finder.live.plugin.j5 E;
    public final oh5.g E0;
    public com.tencent.mm.plugin.finder.live.plugin.q5 F;
    public ka2.w F0;
    public n6 G;
    public lc G0;
    public v40 H;
    public ka H0;
    public a80 I;
    public hh0 I0;

    /* renamed from: J */
    public final oh5.g f228149J;
    public boolean J0;
    public m15.e K;
    public final oh5.g K0;
    public y60 L;
    public q80 L0;
    public ei M;
    public sa M0;
    public bi N;
    public wh N0;
    public ai O;
    public cz O0;
    public fh P;
    public ef0 P0;
    public ne0 Q;
    public si0 Q0;
    public rk R;
    public mx R0;
    public ul S;
    public uf0 S0;
    public no T;
    public wc T0;
    public pb0 U;
    public eh U0;
    public ma V;
    public v10 V0;
    public eu W;
    public yg W0;
    public xb0 X;
    public kh X0;
    public hv Y;
    public v9 Y0;
    public ev Z;
    public int Z0;

    /* renamed from: a0 */
    public ev f228150a0;

    /* renamed from: a1 */
    public int f228151a1;

    /* renamed from: b0 */
    public be0 f228152b0;

    /* renamed from: b1 */
    public Boolean f228153b1;

    /* renamed from: c0 */
    public re2.f f228154c0;

    /* renamed from: c1 */
    public boolean f228155c1;

    /* renamed from: d0 */
    public se2.z f228156d0;

    /* renamed from: d1 */
    public lg1 f228157d1;

    /* renamed from: e0 */
    public cp2.e f228158e0;

    /* renamed from: e1 */
    public int f228159e1;

    /* renamed from: f */
    public final String f228160f;

    /* renamed from: f0 */
    public cp2.k0 f228161f0;

    /* renamed from: f1 */
    public boolean f228162f1;

    /* renamed from: g */
    public h90 f228163g;

    /* renamed from: g0 */
    public com.tencent.mm.plugin.finder.live.plugin.w0 f228164g0;

    /* renamed from: g1 */
    public final com.tencent.mm.sdk.platformtools.e4 f228165g1;

    /* renamed from: h */
    public oh0 f228166h;

    /* renamed from: h0 */
    public com.tencent.mm.plugin.finder.live.plugin.y0 f228167h0;

    /* renamed from: h1 */
    public boolean f228168h1;

    /* renamed from: i */
    public com.tencent.mm.plugin.finder.live.plugin.n0 f228169i;

    /* renamed from: i0 */
    public com.tencent.mm.plugin.finder.live.plugin.a1 f228170i0;

    /* renamed from: i1 */
    public int f228171i1;

    /* renamed from: j */
    public com.tencent.mm.plugin.finder.live.plugin.t0 f228172j;

    /* renamed from: j0 */
    public ni f228173j0;

    /* renamed from: j1 */
    public d62.q f228174j1;

    /* renamed from: k */
    public tx f228175k;

    /* renamed from: k0 */
    public fg0 f228176k0;

    /* renamed from: k1 */
    public d62.h f228177k1;

    /* renamed from: l */
    public fy f228178l;

    /* renamed from: l0 */
    public kb2.b0 f228179l0;

    /* renamed from: l1 */
    public final oh5.g f228180l1;

    /* renamed from: m */
    public dc f228181m;

    /* renamed from: m0 */
    public kb2.s f228182m0;

    /* renamed from: m1 */
    public final oh5.g f228183m1;

    /* renamed from: n */
    public k70 f228184n;

    /* renamed from: n0 */
    public l60 f228185n0;

    /* renamed from: n1 */
    public final oh5.g f228186n1;

    /* renamed from: o */
    public za0 f228187o;

    /* renamed from: o0 */
    public m10 f228188o0;

    /* renamed from: o1 */
    public boolean f228189o1;

    /* renamed from: p */
    public sg f228190p;

    /* renamed from: p0 */
    public x00 f228191p0;

    /* renamed from: p1 */
    public boolean f228192p1;

    /* renamed from: q */
    public c8 f228193q;

    /* renamed from: q0 */
    public vf0 f228194q0;

    /* renamed from: q1 */
    public long f228195q1;

    /* renamed from: r */
    public vf f228196r;

    /* renamed from: r0 */
    public kn f228197r0;

    /* renamed from: r1 */
    public final tq1.a f228198r1;

    /* renamed from: s */
    public int f228199s;

    /* renamed from: s0 */
    public ld0 f228200s0;

    /* renamed from: s1 */
    public kotlinx.coroutines.q2 f228201s1;

    /* renamed from: t */
    public oz f228202t;

    /* renamed from: t0 */
    public ci f228203t0;

    /* renamed from: t1 */
    public ArrayList f228204t1;

    /* renamed from: u */
    public pd f228205u;

    /* renamed from: u0 */
    public LinearLayout f228206u0;

    /* renamed from: v */
    public ya f228207v;

    /* renamed from: v0 */
    public ConstraintLayout f228208v0;

    /* renamed from: w */
    public nr f228209w;

    /* renamed from: w0 */
    public yw f228210w0;

    /* renamed from: x */
    public he0 f228211x;

    /* renamed from: x0 */
    public bu f228212x0;

    /* renamed from: y */
    public mg0 f228213y;

    /* renamed from: y0 */
    public iv f228214y0;

    /* renamed from: z */
    public av f228215z;

    /* renamed from: z0 */
    public ug0 f228216z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f228160f = "FinderLiveVisitorStartUIC@" + hashCode();
        String str = "Finder.LOOP_LiveVisitorPluginLayout@" + hashCode();
        this.f228149J = oh5.h.a(y.f228386d);
        this.E0 = oh5.h.a(new r(this));
        this.K0 = oh5.h.a(new p3(this));
        this.f228165g1 = new com.tencent.mm.sdk.platformtools.e4("LiveCommonInfoPlugin::Timer", (com.tencent.mm.sdk.platformtools.d4) new x5(this, str, this.f389186a), true);
        this.f228180l1 = oh5.h.a(new c0(this));
        this.f228183m1 = oh5.h.a(new d0(this));
        this.f228186n1 = oh5.h.a(new f0(this));
        this.f228198r1 = x.f228378a;
    }

    public static /* synthetic */ void T(l5 l5Var, int i16, boolean z16, di5.l lVar, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        l5Var.S(i16, z16, lVar);
    }

    public static final void k(l5 l5Var) {
        vo2.d dVar;
        td2.c cVar = l5Var.f389183c;
        if (cVar == null || (dVar = (vo2.d) cVar.business(vo2.d.class)) == null) {
            return;
        }
        dVar.D3(new t(l5Var));
    }

    public static final void l(l5 l5Var) {
        uf0 uf0Var;
        p5 prepareUIC;
        p5 prepareUIC2;
        StringBuilder sb6 = new StringBuilder("checkShowGameRankGuide showVisitorGuide:");
        td2.c cVar = l5Var.f389183c;
        sb6.append((cVar == null || (prepareUIC2 = cVar.getPrepareUIC()) == null) ? null : Boolean.valueOf(prepareUIC2.f228276h));
        sb6.append(", hasCheckGameRankGuide:");
        sb6.append(l5Var.f228162f1);
        String string = sb6.toString();
        String str = l5Var.f228160f;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        td2.c cVar2 = l5Var.f389183c;
        if (!((cVar2 == null || (prepareUIC = cVar2.getPrepareUIC()) == null || prepareUIC.f228276h) ? false : true) || l5Var.f228162f1) {
            return;
        }
        l5Var.f228162f1 = true;
        zd2.v0 v0Var = (zd2.v0) l5Var.c(zd2.v0.class);
        StringBuilder sb7 = new StringBuilder("canShowGameRankGuide ");
        ay2 ay2Var = v0Var.f444119a3;
        sb7.append(ay2Var != null ? Integer.valueOf(ay2Var.getInteger(1)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f444143f, sb7.toString(), null);
        ay2 ay2Var2 = v0Var.f444119a3;
        boolean z16 = ((ay2Var2 != null ? ay2Var2.getInteger(1) : 0) == 1) || ((Boolean) ((q32.a) ((oh5.n) nl.f420463h4).getValue()).p()).booleanValue();
        zx2 zx2VarU3 = ((zd2.v0) l5Var.c(zd2.v0.class)).U3();
        Integer numValueOf = zx2VarU3 != null ? Integer.valueOf(zx2VarU3.getInteger(2)) : null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkShowGameRankGuide, canShow:" + z16 + ", isEnable:" + numValueOf, null);
        if (z16 && numValueOf != null && numValueOf.intValue() == 0) {
            if (l5Var.S0 == null) {
                td2.c cVar3 = l5Var.f389183c;
                al2 al2Var = l5Var.f389185e;
                if (cVar3 != null) {
                    Context context = cVar3.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.evz);
                    View viewInflate = activity.getLayoutInflater().inflate(R.layout.b0v, (ViewGroup) frameLayout, false);
                    kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) viewInflate;
                    if (frameLayout != null) {
                        frameLayout.addView(viewGroup);
                    }
                    uf0Var = new uf0(viewGroup, cVar3, activity, al2Var);
                } else {
                    uf0Var = null;
                }
                l5Var.S0 = uf0Var;
            }
            uf0 uf0Var2 = l5Var.S0;
            if (uf0Var2 != null) {
                ay2 ay2Var3 = (ay2) k12.b.f285577e.u1().e().getCustom(11);
                String strL = x8.l(ay2Var3 != null ? ay2Var3.toByteArray() : null);
                if (!x8.K0(strL)) {
                    ay2 ay2Var4 = new ay2();
                    try {
                        ay2Var4.parseFrom(x8.h(strL));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        ay2Var4 = null;
                    }
                    uf0Var2.f108544v = ay2Var4;
                    if (ay2Var4 != null) {
                        String TAG = uf0Var2.f108538p + "_get";
                        kotlin.jvm.internal.o.g(TAG, "TAG");
                        LinkedList<zx2> list = ay2Var4.getList(0);
                        if (list != null) {
                            for (zx2 zx2Var : list) {
                                if (zx2Var != null) {
                                    com.tencent.mm.sdk.platformtools.m2.j(TAG, "GameRankSwitch appid:" + zx2Var.getString(0) + ", name:" + zx2Var.getString(1) + ", enable:" + zx2Var.getInteger(2), null);
                                }
                            }
                        }
                    }
                }
                LiveBottomSheetPanel liveBottomSheetPanel = uf0Var2.f108540r;
                if (liveBottomSheetPanel != null) {
                    liveBottomSheetPanel.post(new tf0(uf0Var2));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0395  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m(fe2.l5 r39, int r40, int r41, java.lang.String r42, wq4.aj1 r43, wq4.of1 r44) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.m(fe2.l5, int, int, java.lang.String, wq4.aj1, wq4.of1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x003b  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v64 */
    /* JADX WARN: Type inference failed for: r10v67 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v70 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(fe2.l5 r9, oh5.l r10, boolean r11, int r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.o(fe2.l5, oh5.l, boolean, int, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void z(fe2.l5 r36, boolean r37, boolean r38, boolean r39, int r40, java.lang.Object r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.z(fe2.l5, boolean, boolean, boolean, int, java.lang.Object):void");
    }

    public final void A() {
        if (((zd2.v0) c(zd2.v0.class)).C3() != 0 && !((zd2.d4) c(zd2.d4.class)).q4()) {
            h90 h90Var = this.f228163g;
            if (h90Var != null) {
                h90Var.E1(false);
                return;
            }
            return;
        }
        ni0.s sVarC = C();
        if (sVarC != null) {
            sVarC.Y0();
        }
        oh0 oh0Var = this.f228166h;
        if (oh0Var != null) {
            oh0Var.s1();
        }
    }

    public final cb B() {
        return (cb) ((oh5.n) this.E0).getValue();
    }

    public final ni0.s C() {
        xd2.m mVar = this.f389184d;
        if (mVar != null) {
            return ni0.b.T1.c(mVar.f422690d.f64540e);
        }
        return null;
    }

    public final rg0 D() {
        return (rg0) ((oh5.n) this.K0).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(int r9) {
        /*
            r8 = this;
            td2.c r0 = r8.f389183c
            if (r0 == 0) goto L88
            java.lang.Class<zd2.r5> r1 = zd2.r5.class
            androidx.lifecycle.c1 r0 = r0.business(r1)
            zd2.r5 r0 = (zd2.r5) r0
            if (r0 == 0) goto L88
            sh0.v r1 = sh0.v.f356151e
            if (r9 <= 0) goto L29
            int r1 = r0.f444058f
            r2 = -1
            if (r1 != r2) goto L1a
            r0.f444058f = r9
            goto L1e
        L1a:
            if (r1 <= r9) goto L1e
            r0.f444058f = r9
        L1e:
            int r1 = r0.f444059g
            if (r1 != r2) goto L25
            r0.f444059g = r9
            goto L29
        L25:
            if (r1 >= r9) goto L29
            r0.f444059g = r9
        L29:
            java.util.Map r1 = r0.f444061i
            kotlin.jvm.internal.o.d(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            wq4.xt5 r3 = new wq4.xt5
            r3.<init>()
            r4 = 16
            long r4 = (long) r4
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r5 = 0
            r3.set(r5, r4)
            long r6 = (long) r9
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            r4 = 1
            r3.set(r4, r9)
            monitor-enter(r1)
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L85
            monitor-exit(r1)
            ni0.s r9 = r8.C()
            if (r9 == 0) goto L5d
            boolean r9 = r9.V()
            if (r9 != r4) goto L5d
            goto L5e
        L5d:
            r4 = r5
        L5e:
            if (r4 == 0) goto L63
            java.lang.String r9 = "trtc"
            goto L82
        L63:
            ni0.s r9 = r8.C()
            r1 = 0
            if (r9 == 0) goto L7d
            sh0.u r9 = r9.G1
            if (r9 == 0) goto L7d
            vh0.g r9 = r9.f356127b
            if (r9 == 0) goto L77
            wq4.ps r9 = r9.f(r5)
            goto L78
        L77:
            r9 = r1
        L78:
            if (r9 == 0) goto L7d
            java.lang.String r9 = r9.f407595g
            goto L7e
        L7d:
            r9 = r1
        L7e:
            if (r9 != 0) goto L82
            java.lang.String r9 = ""
        L82:
            r0.f444060h = r9
            goto L88
        L85:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.E(int):void");
    }

    public final void F() throws JSONException {
        a80 a80Var = this.I;
        if (a80Var != null) {
            a80Var.K0(8);
        }
        v40 v40Var = this.H;
        if (v40Var != null) {
            v40Var.K0(8);
        }
        av avVar = this.f228215z;
        if (avVar != null) {
            avVar.K0(8);
        }
        nr nrVar = this.f228209w;
        if (nrVar != null) {
            nrVar.K0(8);
        }
        pb0 pb0Var = this.U;
        if (pb0Var != null) {
            pb0Var.K0(8);
        }
        vf0 vf0Var = this.f228194q0;
        if (vf0Var != null) {
            vf0Var.K0(8);
        }
        se2.z zVar = this.f228156d0;
        if (zVar != null) {
            zVar.K0(8);
        }
        no noVar = this.T;
        if (noVar != null) {
            noVar.K0(8);
        }
        ld0 ld0Var = this.f228200s0;
        if (ld0Var != null) {
            ld0Var.K0(8);
        }
        ci ciVar = this.f228203t0;
        if (ciVar != null) {
            ciVar.K0(8);
        }
        fg0 fg0Var = this.f228176k0;
        if (fg0Var != null) {
            fg0Var.K0(8);
        }
        lc lcVar = this.G0;
        if (lcVar != null) {
            lcVar.K0(8);
        }
        sa saVar = this.M0;
        if (saVar != null) {
            saVar.K0(8);
        }
        cz czVar = this.O0;
        if (czVar != null) {
            czVar.K0(8);
        }
    }

    public final void G() {
        rg0 rg0VarD;
        cb cbVarB;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        xu xuVar;
        d72.c0 c0Var;
        td2.c cVar = this.f389183c;
        if (cVar != null && (data = cVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null && (xuVar = (xu) liveRoomControllerStore.controller(xu.class)) != null && (c0Var = xuVar.f432194m) != null) {
            c0Var.c(8);
        }
        oh0 oh0Var = this.f228166h;
        if (oh0Var != null) {
            oh0Var.K0(8);
        }
        k70 k70Var = this.f228184n;
        if (k70Var != null) {
            k70Var.K0(8);
        }
        za0 za0Var = this.f228187o;
        if (za0Var != null) {
            za0Var.K0(4);
        }
        sg sgVar = this.f228190p;
        if (sgVar != null) {
            sgVar.K0(8);
        }
        pb0 pb0Var = this.U;
        if (pb0Var != null) {
            pb0Var.K0(8);
        }
        he0 he0Var = this.f228211x;
        if (he0Var != null) {
            he0Var.K0(8);
        }
        mg0 mg0Var = this.f228213y;
        if (mg0Var != null) {
            mg0Var.K0(8);
        }
        av avVar = this.f228215z;
        if (avVar != null) {
            avVar.K0(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.j5 j5Var = this.E;
        if (j5Var != null) {
            j5Var.K0(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.q5 q5Var = this.F;
        if (q5Var != null) {
            q5Var.K0(8);
        }
        y60 y60Var = this.L;
        if (y60Var != null) {
            y60Var.K0(8);
        }
        ei eiVar = this.M;
        if (eiVar != null) {
            eiVar.K0(8);
        }
        bi biVar = this.N;
        if (biVar != null) {
            biVar.K0(8);
        }
        bi biVar2 = this.N;
        if (biVar2 != null) {
            Iterator it = biVar2.f109292u.iterator();
            while (it.hasNext()) {
                ((xh) it.next()).K0(8);
            }
        }
        ai aiVar = this.O;
        if (aiVar != null) {
            aiVar.K0(8);
        }
        ai aiVar2 = this.O;
        if (aiVar2 != null) {
            Iterator it5 = aiVar2.f109292u.iterator();
            while (it5.hasNext()) {
                ((xh) it5.next()).K0(8);
            }
        }
        ne0 ne0Var = this.Q;
        if (ne0Var != null) {
            ne0Var.K0(8);
        }
        xb0 xb0Var = this.X;
        if (xb0Var != null) {
            xb0Var.K0(8);
        }
        hv hvVar = this.Y;
        if (hvVar != null) {
            hvVar.K0(8);
        }
        ev evVar = this.Z;
        if (evVar != null) {
            evVar.K0(8);
        }
        ev evVar2 = this.f228150a0;
        if (evVar2 != null) {
            evVar2.K0(8);
        }
        re2.f fVar = this.f228154c0;
        if (fVar != null) {
            fVar.K0(8);
        }
        cp2.e eVar = this.f228158e0;
        if (eVar != null) {
            eVar.K0(8);
        }
        cp2.k0 k0Var = this.f228161f0;
        if (k0Var != null) {
            k0Var.K0(8);
        }
        ul2.t tVar = this.C0;
        if (tVar != null) {
            tVar.K0(8);
        }
        se2.z zVar = this.f228156d0;
        if (zVar != null) {
            zVar.K0(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = this.f228164g0;
        if (w0Var != null) {
            w0Var.K0(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.y0 y0Var = this.f228167h0;
        if (y0Var != null) {
            y0Var.K0(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.a1 a1Var = this.f228170i0;
        if (a1Var != null) {
            a1Var.K0(8);
        }
        ni niVar = this.f228173j0;
        if (niVar != null) {
            niVar.K0(8);
        }
        kb2.b0 b0Var = this.f228179l0;
        if (b0Var != null) {
            b0Var.K0(8);
        }
        kb2.s sVar = this.f228182m0;
        if (sVar != null) {
            sVar.K0(8);
        }
        m10 m10Var = this.f228188o0;
        if (m10Var != null) {
            m10Var.K0(8);
        }
        x00 x00Var = this.f228191p0;
        if (x00Var != null) {
            x00Var.K0(8);
        }
        fg0 fg0Var = this.f228176k0;
        if (fg0Var != null) {
            fg0Var.K0(8);
        }
        ka kaVar = this.H0;
        if (kaVar != null) {
            kaVar.K0(4);
        }
        hh0 hh0Var = this.I0;
        if (hh0Var != null) {
            hh0Var.K0(4);
        }
        ul ulVar = this.S;
        if (ulVar != null) {
            ulVar.K0(8);
        }
        ld0 ld0Var = this.f228200s0;
        if (ld0Var != null) {
            ld0Var.K0(8);
        }
        v40 v40Var = this.H;
        if (v40Var != null) {
            v40Var.K0(8);
        }
        ci ciVar = this.f228203t0;
        if (ciVar != null) {
            ciVar.K0(8);
        }
        yw ywVar = this.f228210w0;
        if (ywVar != null) {
            ywVar.K0(8);
        }
        bu buVar = this.f228212x0;
        if (buVar != null) {
            buVar.K0(8);
        }
        iv ivVar = this.f228214y0;
        if (ivVar != null) {
            ivVar.K0(8);
        }
        if (this.D0 && (cbVarB = B()) != null) {
            cbVarB.K0(8);
        }
        lc lcVar = this.G0;
        if (lcVar != null) {
            lcVar.K0(8);
        }
        if (this.J0 && (rg0VarD = D()) != null) {
            rg0VarD.K0(8);
        }
        q80 q80Var = this.L0;
        if (q80Var != null) {
            q80Var.K0(8);
        }
        sa saVar = this.M0;
        if (saVar != null) {
            saVar.K0(8);
        }
        wh whVar = this.N0;
        if (whVar != null) {
            whVar.K0(8);
        }
        cz czVar = this.O0;
        if (czVar != null) {
            czVar.K0(8);
        }
        eh ehVar = this.U0;
        if (ehVar != null) {
            ehVar.K0(8);
        }
        v9 v9Var = this.Y0;
        if (v9Var != null) {
            v9Var.K0(8);
        }
    }

    public final void H() {
        td2.c cVar;
        String frameSetName;
        jp1 jp1Var;
        jx3 jx3Var = ((zd2.x0) c(zd2.x0.class)).f444310g;
        int integer = (jx3Var == null || (jp1Var = (jp1) jx3Var.getCustom(1)) == null) ? 0 : jp1Var.getInteger(13);
        jx3 jx3Var2 = ((zd2.x0) c(zd2.x0.class)).f444310g;
        boolean z16 = (jx3Var2 != null ? (jp1) jx3Var2.getCustom(1) : null) == null;
        boolean z17 = (integer & 8) > 0 || z16;
        dk1 dk1Var = ((zd2.v0) c(zd2.v0.class)).G2;
        boolean z18 = (dk1Var != null ? dk1Var.getInteger(0) : 0) > 0;
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "finderExtFlag:" + integer + " isLiveInfoNull:" + z16 + " gameInfoSupport:" + z18 + " plugin:" + this.M, null);
        if ((z17 || z18) && (cVar = this.f389183c) != null && this.M == null) {
            vb2.e eVar = new vb2.e();
            if (eVar.f380833b) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFrameSetSurfaceMgr", "isInitialized", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFrameSetSurfaceMgr", "initConfig", null);
                eVar.f380833b = true;
                ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).da(eVar.f380832a);
            }
            ei eiVar = (ei) V(new y0(cVar));
            this.M = eiVar;
            if (eiVar != null) {
                eiVar.K0(8);
            }
            ei eiVar2 = this.M;
            if (eiVar2 != null && (frameSetName = eiVar2.f106522p.getFrameSetName()) != null) {
                ((z90.r) ((aa0.t) bv4.n0.c(aa0.t.class))).getClass();
                p34.a.f324097a.b(frameSetName);
            }
            ei eiVar3 = this.M;
            if (eiVar3 != null) {
                eiVar3.f106526t = eVar;
            }
            if (this.N == null) {
                bi biVar = (bi) V(new z0(cVar));
                this.N = biVar;
                if (biVar != null) {
                    biVar.K0(8);
                }
            }
            bi biVar2 = this.N;
            if (biVar2 != null) {
                biVar2.f109295x = eVar;
            }
            if (this.O == null) {
                ai aiVar = (ai) V(new a1(cVar));
                this.O = aiVar;
                if (aiVar != null) {
                    aiVar.K0(8);
                }
            }
            ai aiVar2 = this.O;
            if (aiVar2 != null) {
                aiVar2.f109295x = eVar;
            }
            if (this.P == null) {
                this.P = (fh) V(new b1(cVar));
            }
        }
    }

    public final boolean I() {
        vh0.p pVar;
        ni0.s sVarC = C();
        return (sVarC == null || (pVar = sVarC.D) == null || !pVar.f()) ? false : true;
    }

    public final boolean J() {
        vh0.p pVar;
        ni0.s sVarC = C();
        return (sVarC == null || (pVar = sVarC.D) == null || !pVar.i()) ? false : true;
    }

    public final void K(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "jumpPayEvaluate jumpInfo: " + jumpInfo + " isNormalMode: " + J(), null);
        if (J()) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            AppCompatActivity context = this.f389182b;
            kotlin.jvm.internal.o.g(context, "context");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(jumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
    }

    public final void L(boolean z16, String str) {
        Object next;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        List list = ((zd2.d4) c(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422721c, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        }
        xd2.p pVar = (xd2.p) next;
        if (pVar != null) {
            String str2 = pVar.f422719a;
            if (str2 == null) {
                str2 = "";
            }
            arrayList2.add(new oh5.l(str2, Boolean.valueOf(z16)));
            List list2 = ((zd2.d4) c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
            synchronized (list2) {
                arrayList = new ArrayList();
                for (Object obj : list2) {
                    xd2.p pVar2 = (xd2.p) obj;
                    if (kotlin.jvm.internal.o.b(pVar2.f422738t, Boolean.TRUE) && pVar2.f422727i == pVar.f422727i) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                String str3 = ((xd2.p) it5.next()).f422719a;
                if (str3 == null) {
                    str3 = "";
                }
                arrayList2.add(new oh5.l(str3, Boolean.valueOf(z16)));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "mutePkAnchorAllUser mute: " + z16 + " userName: " + str + " list: " + arrayList2, null);
        ni0.s sVarC = C();
        if (sVarC != null) {
            sVarC.d0(arrayList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(boolean r22, java.lang.Integer r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.M(boolean, java.lang.Integer):void");
    }

    public final void N(Integer num) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "onAcceptLinkMicOthers curLinkState:" + ((zd2.d4) c(zd2.d4.class)).C + " curLiveUser:" + ((zd2.d4) c(zd2.d4.class)).f443706s + " audienceLinkMicUserList:" + ((zd2.d4) c(zd2.d4.class)).f443714w + " audienceMode:" + ((zd2.v0) c(zd2.v0.class)).C3(), null);
        ld0 ld0Var = this.f228200s0;
        if (ld0Var != null) {
            ld0Var.B1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1321:0x0bed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O(int r47, android.os.Bundle r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.O(int, android.os.Bundle):void");
    }

    public final void P(View view, boolean z16, int i16, int i17) {
        MultiStreamRecyclerView multiStreamRecyclerView;
        int childCount;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        at atVar;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        td2.c cVar = this.f389183c;
        int i18 = (cVar == null || (data = cVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (atVar = (at) liveRoomControllerStore.controller(at.class)) == null) ? 0 : atVar.f430257r;
        if (z16 && i18 != 0) {
            iArr[1] = i18;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "onPreviewViewLocationChange isFromTransitionAnimate: " + z16 + " videoAnimateY:" + i18 + " newY: " + iArr[1] + ' ', null);
        fy fyVar = this.f228178l;
        if (fyVar != null && (childCount = (multiStreamRecyclerView = fyVar.v1().f220430b).getChildCount()) >= 0) {
            int i19 = 0;
            while (true) {
                com.tencent.mm.sdk.platformtools.m2.j("MultiStreamWidget", "multistream updateLayoutParams pos: " + i19, null);
                View childAt = multiStreamRecyclerView.getChildAt(i19);
                FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout = childAt instanceof FinderLiveMultiStreamViewLayout ? (FinderLiveMultiStreamViewLayout) childAt : null;
                if (finderLiveMultiStreamViewLayout != null) {
                    int i26 = FinderLiveMultiStreamViewLayout.f105862m;
                    finderLiveMultiStreamViewLayout.f(false);
                }
                if (i19 == childCount) {
                    break;
                } else {
                    i19++;
                }
            }
        }
        xb0 xb0Var = this.X;
        if (xb0Var != null) {
            xb0Var.u1(iArr[0], iArr[1], view.getHeight());
        }
        tx txVar = this.f228175k;
        if (txVar != null) {
            txVar.s1(iArr[0], iArr[1], view.getHeight());
        }
        ev evVar = this.Z;
        if (evVar != null) {
            evVar.s1(iArr[1]);
        }
        ev evVar2 = this.f228150a0;
        if (evVar2 != null) {
            evVar2.s1(iArr[1]);
        }
        q80 q80Var = this.L0;
        if (q80Var != null) {
            q80Var.A1(iArr[0], iArr[1], view.getHeight());
        }
        ei eiVar = this.M;
        if (eiVar != null) {
            eiVar.u1(iArr[1], view, i16);
        }
        td2.c cVar2 = this.f389183c;
        if (cVar2 != null) {
        }
        bi biVar = this.N;
        if (biVar != null) {
            int i27 = iArr[0];
            int i28 = iArr[1];
            ViewGroup viewGroup = biVar.f3734d;
            Resources resources = viewGroup.getResources();
            if (resources != null) {
                resources.getDisplayMetrics();
            }
            nk.h(viewGroup.getContext());
            ViewGroup viewGroup2 = biVar.C;
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            if (biVar.v0()) {
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.width = view.getWidth();
                layoutParams2.height = view.getHeight();
                layoutParams2.rightMargin = lk.a(viewGroup.getContext(), 16);
                viewGroup2.setLayoutParams(layoutParams2);
                return;
            }
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.width = view.getWidth();
            layoutParams3.height = view.getHeight();
            if (i17 > 0) {
                layoutParams3.topMargin = i17;
            } else {
                layoutParams3.topMargin = i28;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameDynamicPlayerFrameSetPlugin", "topMarginPreviewParent:%d, y:%d", Integer.valueOf(i17), Integer.valueOf(i28));
            layoutParams3.leftMargin = i27;
            layoutParams3.rightMargin = 0;
            layoutParams3.bottomMargin = 0;
            viewGroup2.setLayoutParams(layoutParams3);
            if (layoutParams3.width == 0 || layoutParams3.height == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameDynamicPlayerFrameSetPlugin", "width or height is invalid", null);
            }
            if (layoutParams3.topMargin == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameDynamicPlayerFrameSetPlugin", "topMargin is invalid", null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1015:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x01f6  */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v235 */
    /* JADX WARN: Type inference failed for: r0v236 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(aj0.b r24, android.os.Bundle r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.Q(aj0.b, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.R(java.lang.String):void");
    }

    public final void S(int i16, boolean z16, di5.l lVar) {
        String strK5 = ((zd2.v0) c(zd2.v0.class)).k5();
        if (strK5 == null) {
            strK5 = "";
        }
        String str = strK5;
        String str2 = ((zd2.d4) c(zd2.d4.class)).f443697n;
        av avVar = this.f228215z;
        if (avVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(avVar.f106017p, "onCloseLinkMicSelf micType=" + i16, null);
            avVar.w1(false);
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = z16 ? 3 : 0;
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "start postCloseLinkMsgWithRetry isNeedRetry: " + z16 + " retryCount: " + f0Var.f292775d + " sdkUserId: " + str + " sessionId: " + str2, null);
        td2.c cVar = this.f389183c;
        if (cVar != null) {
            ld2.u.f(cVar, null, null, new c5(f0Var, this, i16, str, str2, z16, lVar, null), 3, null);
        }
    }

    public final void U(boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW", z16);
        td2.c cVar = this.f389183c;
        if (cVar != null) {
            cVar.statusChange(aj0.b.f3784n, bundle);
        }
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i V(di5.a aVar) {
        try {
            return (com.tencent.mm.plugin.finder.live.plugin.i) aVar.invoke();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f228160f, "safetyInflate exception", th6);
            md2.k4.f304092a.E("onSelected exception msg: " + th6.getMessage());
            throw null;
        }
    }

    public final void W() throws Resources.NotFoundException {
        td2.c cVar;
        boolean z16 = ((zd2.v0) c(zd2.v0.class)).O4;
        AppCompatActivity appCompatActivity = this.f389182b;
        if (z16) {
            td2.c cVar2 = this.f389183c;
            if (cVar2 != null) {
                String str = ((zd2.v0) c(zd2.v0.class)).f444185n;
                String string = appCompatActivity.getResources().getString(R.string.e3m);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                cVar2.showBlurBgWithTimeCount(str, string);
                return;
            }
            return;
        }
        if (((ae2.j) c(ae2.j.class)).E3() || (cVar = this.f389183c) == null) {
            return;
        }
        String str2 = ((zd2.v0) c(zd2.v0.class)).f444185n;
        String string2 = ((zd2.v0) c(zd2.v0.class)).N4;
        if (string2 == null) {
            string2 = appCompatActivity.getResources().getString(R.string.d4j);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
        }
        cVar.showBlurBgWithTimeCount(str2, string2);
    }

    public final void X(String realNameUrl) {
        kotlin.jvm.internal.o.g(realNameUrl, "realNameUrl");
        td2.c cVar = this.f389183c;
        if (cVar != null) {
            new jg(new FinderLiveCommentPostRealNamePanel(this.f389182b), cVar).s1(new g5(this));
        }
    }

    public final void Y() {
        Object next;
        l92.a aVar;
        l92.h hVar;
        l92.h hVar2;
        LinkedList linkedList;
        Object next2;
        List list = ((zd2.d4) c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (x8.D0(((xd2.p) next).f422719a, ((zd2.v0) c(zd2.v0.class)).k5())) {
                    break;
                }
            }
        }
        xd2.p pVar = (xd2.p) next;
        l92.c cVar = (l92.c) ((zd2.d4) c(zd2.d4.class)).B.getValue();
        if (cVar == null || (linkedList = cVar.f296817a) == null) {
            aVar = null;
        } else {
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(((l92.a) next2).b(), ((zd2.v0) c(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
            aVar = (l92.a) next2;
        }
        StringBuilder sb6 = new StringBuilder("startLiveVideo, us: ");
        sb6.append((aVar == null || (hVar2 = aVar.f296807b) == null) ? null : Integer.valueOf(hVar2.f296839i));
        sb6.append(" float mode:");
        sb6.append(I());
        sb6.append(", normal mode:");
        sb6.append(J());
        sb6.append(", selfMicUser:");
        sb6.append(pVar);
        sb6.append(" liveData.business(LiveCommonSlice::class.java).audienceLinkMicUserList:");
        sb6.append(((zd2.d4) c(zd2.d4.class)).f443714w);
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, sb6.toString(), null);
        if (!J() || pVar == null) {
            return;
        }
        i5 i5Var = new i5(this);
        if (((zd2.p2) c(zd2.p2.class)).M3()) {
            if (ah0.v.y((aVar == null || (hVar = aVar.f296807b) == null) ? 0 : hVar.f296839i, 2)) {
                return;
            }
            i5Var.invoke();
        } else if (pVar.f422723e == 2) {
            i5Var.invoke();
        }
    }

    public final void Z() {
        if (((zd2.v0) c(zd2.v0.class)).Q4()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f228165g1;
        e4Var.d();
        e4Var.c(1000L, 1000L);
        sg sgVar = this.f228190p;
        if (sgVar != null) {
            sgVar.Q = 1;
        }
    }

    public final void a0() throws JSONException {
        ni0.s sVarC;
        vh0.p pVar;
        Activity activity;
        Intent intent;
        td2.c cVar = this.f389183c;
        if (cVar != null) {
            AppCompatActivity appCompatActivity = this.f389182b;
            AppCompatActivity appCompatActivity2 = appCompatActivity instanceof Activity ? appCompatActivity : null;
            boolean booleanExtra = (appCompatActivity2 == null || (intent = appCompatActivity2.getIntent()) == null) ? false : intent.getBooleanExtra("KEY_PARAMS_FROM_SPLIT_SCREEN", false);
            StringBuilder sb6 = new StringBuilder("stopLiveVideo,float mode:");
            sb6.append(I());
            sb6.append(", normal mode:");
            sb6.append(J());
            sb6.append(",manual closed:");
            sb6.append(cVar.isManualClosed());
            sb6.append(", start:");
            sb6.append(cVar.isLiveStarted());
            sb6.append(",finish:");
            sb6.append(cVar.isLiveFinished());
            sb6.append(", needMiniWindow:");
            sb6.append(((zd2.v0) c(zd2.v0.class)).E1);
            sb6.append(" isFromSplitScreen: ");
            sb6.append(booleanExtra);
            sb6.append(" isUseByFluentDirector: ");
            sb6.append(this.f228168h1);
            sb6.append(" isBackGroundClose: ");
            sb6.append((((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(this.f389182b) || com.tencent.mm.app.x.INSTANCE.f51246n) ? false : true);
            String string = sb6.toString();
            String str = this.f228160f;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            boolean z16 = (cVar.isManualClosed() || this.f228168h1 || cVar.isLiveFinished()) ? false : true;
            if (!z16 || !cVar.isLiveStarted()) {
                if (J() && (((zd2.v0) c(zd2.v0.class)).C3() == 0 || ((zd2.d4) c(zd2.d4.class)).q4())) {
                    ni0.s sVarC2 = C();
                    if (sVarC2 != null) {
                        sVarC2.Y0();
                        return;
                    }
                    return;
                }
                if (!z16 || cVar.isLiveStarted() || (sVarC = C()) == null || (pVar = sVarC.D) == null) {
                    return;
                }
                pVar.f381730d = vh0.m.f381723h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveStatus", "liveStatusModeChange changeToWaitFloatMode", null);
                return;
            }
            if (!J() || !cVar.needMiniWindow() || ah0.v.y(((zd2.v0) c(zd2.v0.class)).W1, 2048) || booleanExtra || nc.f334681a.z()) {
                if ((((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(this.f389182b) || com.tencent.mm.app.x.INSTANCE.f51246n) ? false : true) {
                    td2.c cVar2 = this.f389183c;
                    if (cVar2 != null) {
                        cVar2.setMiniWinPermission(false);
                    }
                    Bundle bundle = new Bundle();
                    td2.c cVar3 = this.f389183c;
                    if (cVar3 != null) {
                        cVar3.statusChange(aj0.b.G, bundle);
                        return;
                    }
                    return;
                }
                return;
            }
            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(appCompatActivity)) {
                M(false, 0);
                return;
            }
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LIVE_WINDOW_PERMISSION_TOAST_INT_SYNC, 0);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWindowPermissionUtil", "hadRefuseWindowPermission flag: " + iR, null);
            boolean z17 = iR == 1;
            com.tencent.mm.sdk.platformtools.m2.e(str, "showVideoTalking, permission denied, hadRefuse: " + z17, null);
            if (z17) {
                td2.c cVar4 = this.f389183c;
                if (cVar4 != null) {
                    cVar4.setMiniWinPermission(false);
                }
                Bundle bundle2 = new Bundle();
                td2.c cVar5 = this.f389183c;
                if (cVar5 != null) {
                    cVar5.statusChange(aj0.b.G, bundle2);
                    return;
                }
                return;
            }
            td2.c cVar6 = this.f389183c;
            if (cVar6 != null) {
                cVar6.setMiniWinPermission(true);
            }
            td2.c cVar7 = this.f389183c;
            if (cVar7 != null) {
                aj0.c.e(cVar7, aj0.b.D, null, 2, null);
            }
            y72.m.f432745a.d();
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
            }
            if (activity == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "ShowWarningAlert without topActivity", null);
                td2.c cVar8 = this.f389183c;
                if (cVar8 != null) {
                    cVar8.setMiniWinPermission(false);
                }
                Bundle bundle3 = new Bundle();
                td2.c cVar9 = this.f389183c;
                if (cVar9 != null) {
                    cVar9.statusChange(aj0.b.G, bundle3);
                    return;
                }
                return;
            }
            boolean zIsFinishing = activity.isFinishing();
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            if (!zIsFinishing || !((com.tencent.mm.plugin.finder.service.l3) ((b8) bv4.n0.c(b8.class))).ga(activity)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "ShowWarningAlert topActivity:" + activity, null);
                kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.p1.f293215b, null, new w(activity, this, new o3(this), null), 2, null);
                return;
            }
            Set enterFinderActivity = ((com.tencent.mm.plugin.finder.service.l3) ((b8) bv4.n0.c(b8.class))).f118686s;
            kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
            Object obj = null;
            for (Object obj2 : enterFinderActivity) {
                Activity activity2 = (Activity) obj2;
                if (((com.tencent.mm.plugin.finder.service.l3) ((b8) bv4.n0.c(b8.class))).ga(activity2) && !kotlin.jvm.internal.o.b(activity2, activity)) {
                    obj = obj2;
                }
            }
            Activity activity3 = (Activity) obj;
            com.tencent.mm.sdk.platformtools.m2.j(str, "ShowWarningAlert lastFinderActivity:" + activity3 + ", topActivity:" + activity, null);
            if (activity3 != null) {
                activity = activity3;
            }
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.p1.f293215b, null, new w(activity, this, new n3(this), null), 2, null);
        }
    }

    @Override // sh0.i
    public void b(int i16, mz3 mz3Var) {
        td2.c cVar;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        r82.o2 o2Var;
        if (i16 != 35 || mz3Var == null || (cVar = this.f389183c) == null || (data = cVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (o2Var = (r82.o2) liveRoomControllerStore.controller(r82.o2.class)) == null) {
            return;
        }
        o2Var.p4(mz3Var);
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) throws JSONException {
        O(i16, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0070  */
    @Override // w62.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(td2.c r27, wq4.al2 r28) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.i(td2.c, wq4.al2):void");
    }

    public final void n(Bundle bundle) {
        d62.q qVar = this.f228174j1;
        if (qVar != null) {
            ah0.v.V(new p(bundle, this, qVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x02f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(android.view.View r32, oh5.l r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 1121
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.p(android.view.View, oh5.l, boolean):void");
    }

    public final vh0.g q(long j16, String str, int i16) {
        Class cls;
        LiveConfig liveConfig;
        byte[] bArr;
        vh0.g gVar = new vh0.g("", j16, 0, null, 0L, 0L, null, 0, 0, 0, null, 0, 0L, 0, null, null, 0L, 0L, 262140, null);
        boolean z16 = false;
        gVar.f381691k.put(0, new vh0.r(str, 0, "", ""));
        gVar.f381683c = i16;
        FinderObject finderObject = ((zd2.v0) this.f389186a.a(zd2.v0.class)).f444180m;
        String nickname = finderObject != null ? finderObject.getNickname() : null;
        if (nickname == null) {
            nickname = "";
        }
        gVar.f381696p = nickname;
        String str2 = this.f228160f;
        try {
            xd2.m mVar = this.f389184d;
            if (mVar == null || (liveConfig = mVar.f422690d) == null || (bArr = liveConfig.M) == null) {
                cls = zd2.x0.class;
            } else {
                if (nc.P) {
                    cls = zd2.x0.class;
                    try {
                        if (((zd2.x0) c(cls)).f444316p.f411177m == null) {
                            z16 = true;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        ah0.z.a(np2.b.f313277b, "parseLiveSdkInfoForPreliveErr", false, null, null, false, false, null, 124, null);
                        com.tencent.mm.sdk.platformtools.m2.e(str2, "setLiveRoomInfoFromLiveSdkInfo " + e.getMessage(), null);
                        ((x6) c(x6.class)).D3(gVar);
                        ((zd2.x0) c(cls)).a4(new vh0.i(new TRTCCloudDef.TRTCParams(), gVar, new vh0.h(this.f389182b.getClass().getName())));
                        return gVar;
                    }
                } else {
                    cls = zd2.x0.class;
                }
                if (!z16) {
                    bArr = null;
                }
                if (bArr != null) {
                    zd2.x0 x0Var = (zd2.x0) c(cls);
                    tz3 tz3Var = new tz3();
                    tz3Var.parseFrom(bArr);
                    x0Var.f444316p = tz3Var;
                }
            }
            com.tencent.mm.protobuf.g gVar2 = ((zd2.x0) c(cls)).f444316p.f411177m;
            if (gVar2 != null) {
                com.tencent.mm.protobuf.f from = new uz3().parseFrom(gVar2.f181696a);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LiveSdkParams");
                rz3 rz3Var = ((uz3) from).f412116f;
                int i17 = rz3Var.f409437q;
                ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
                boolean zGa = mu0.r.ga(5);
                aa.f334160a.c(true, zGa);
                if (!zGa) {
                    i17 = rz3Var.f409439r;
                }
                gVar.f381690j = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld().G0(gVar.f381682b);
                gVar.f381689i = rz3Var.f409439r;
                if (i17 < 100) {
                    gVar.f381687g = vh0.a.f381640d;
                    gVar.f381688h = i17;
                } else {
                    sh0.a[] aVarArr = sh0.a.f356094d;
                    if (i17 == 101) {
                        gVar.f381687g = vh0.a.f381641e;
                    } else if (i17 == 102) {
                        gVar.f381687g = vh0.a.f381642f;
                    }
                }
                LinkedList<ps> linkedList = rz3Var.f409431m;
                if (linkedList != null) {
                    for (ps psVar : linkedList) {
                        HashMap map = gVar.f381691k;
                        Integer numValueOf = Integer.valueOf(psVar.f407594f);
                        String str3 = psVar.f407593e;
                        if (str3 == null) {
                            str3 = "";
                        }
                        int i18 = psVar.f407598m;
                        String str4 = psVar.f407599n;
                        String str5 = psVar.f407601p;
                        if (str5 == null) {
                            str5 = "";
                        }
                        map.put(numValueOf, new vh0.r(str3, i18, str4, str5));
                    }
                }
                gVar.f381695o = rz3Var;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "setLiveRoomInfoFromLiveSdkInfo cdnSwitchSvrCfg:" + i17 + " p2pSwtich " + gVar.f381695o.C + " appId " + gVar.f381695o.K, null);
            }
        } catch (Exception e17) {
            e = e17;
            cls = zd2.x0.class;
        }
        ((x6) c(x6.class)).D3(gVar);
        ((zd2.x0) c(cls)).a4(new vh0.i(new TRTCCloudDef.TRTCParams(), gVar, new vh0.h(this.f389182b.getClass().getName())));
        return gVar;
    }

    public final boolean r(long j16) {
        jp1 liveInfo;
        jp1 jp1Var;
        u52 u52Var;
        ay1 ay1Var;
        jp1 liveInfo2;
        jp1 jp1Var2;
        u52 u52Var2 = null;
        if (((ay1) ((zd2.x0) c(zd2.x0.class)).f444317q.getCustom(28)) == null) {
            jp1 jp1Var3 = ((zd2.x0) c(zd2.x0.class)).f444317q;
            jx3 jx3Var = ((zd2.x0) c(zd2.x0.class)).f444310g;
            if (jx3Var == null || (jp1Var2 = (jp1) jx3Var.getCustom(1)) == null || (ay1Var = (ay1) jp1Var2.getCustom(28)) == null) {
                FinderItem finderItemH = cl2.k.f24702a.h(((zd2.x0) c(zd2.x0.class)).f444313m);
                ay1Var = (finderItemH == null || (liveInfo2 = finderItemH.getLiveInfo()) == null) ? null : (ay1) liveInfo2.getCustom(28);
            }
            jp1Var3.set(28, ay1Var);
        }
        if (((u52) ((zd2.x0) c(zd2.x0.class)).f444317q.getCustom(27)) == null) {
            jp1 jp1Var4 = ((zd2.x0) c(zd2.x0.class)).f444317q;
            jx3 jx3Var2 = ((zd2.x0) c(zd2.x0.class)).f444310g;
            if (jx3Var2 == null || (jp1Var = (jp1) jx3Var2.getCustom(1)) == null || (u52Var = (u52) jp1Var.getCustom(27)) == null) {
                FinderItem finderItemH2 = cl2.k.f24702a.h(((zd2.x0) c(zd2.x0.class)).f444313m);
                if (finderItemH2 != null && (liveInfo = finderItemH2.getLiveInfo()) != null) {
                    u52Var2 = (u52) liveInfo.getCustom(27);
                }
            } else {
                u52Var2 = u52Var;
            }
            jp1Var4.set(27, u52Var2);
        }
        return qd2.a.f335566a.u(((zd2.x0) c(zd2.x0.class)).f444317q, this.f228160f + "_canPreloadLive_" + j16, j16);
    }

    public final void s() {
        vh0.p pVar;
        vh0.p pVar2;
        vh0.p pVar3;
        boolean zY = ah0.v.y(((zd2.v0) c(zd2.v0.class)).f444195p, 256);
        if (zY) {
            ni0.s sVarC = C();
            if (sVarC != null && (pVar3 = sVarC.D) != null) {
                pVar3.l();
            }
        } else {
            ni0.s sVarC2 = C();
            if (sVarC2 != null && (pVar = sVarC2.D) != null) {
                pVar.m();
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", zY);
        ni0.s sVarC3 = C();
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", (sVarC3 == null || (pVar2 = sVarC3.D) == null) ? false : pVar2.f381735i);
        td2.c cVar = this.f389183c;
        if (cVar != null) {
            cVar.statusChange(aj0.b.T3, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() {
        /*
            r3 = this;
            td2.c r0 = r3.f389183c
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isLandscape()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L30
            java.lang.Class<zd2.e0> r0 = zd2.e0.class
            androidx.lifecycle.c1 r0 = r3.c(r0)
            zd2.e0 r0 = (zd2.e0) r0
            boolean r0 = r0.D3()
            if (r0 == 0) goto L28
            android.widget.LinearLayout r0 = r3.f228206u0
            if (r0 != 0) goto L23
            goto L30
        L23:
            r1 = 4
            r0.setVisibility(r1)
            goto L30
        L28:
            android.widget.LinearLayout r0 = r3.f228206u0
            if (r0 != 0) goto L2d
            goto L30
        L2d:
            r0.setVisibility(r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.t():void");
    }

    public final void u() {
        LiveConfig liveConfig;
        LiveConfig liveConfig2;
        xd2.q qVar;
        xd2.q qVar2;
        jp1 liveInfo;
        StringBuilder sb6 = new StringBuilder("checkFinderObject id:");
        FinderObject finderObject = ((zd2.v0) c(zd2.v0.class)).f444180m;
        String str = null;
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append(", nonceId:");
        sb6.append(((zd2.x0) c(zd2.x0.class)).f444321u);
        sb6.append(", data:");
        sb6.append(this.f389184d);
        String string = sb6.toString();
        aq2.b bVar = aq2.b.f8722a;
        String str2 = this.f228160f;
        bVar.d(str2, string);
        long j16 = 0;
        int i16 = 0;
        if (((zd2.v0) c(zd2.v0.class)).f444180m != null) {
            FinderObject finderObject2 = ((zd2.v0) c(zd2.v0.class)).f444180m;
            boolean z16 = true;
            if (!(finderObject2 != null && finderObject2.getId() == 0)) {
                FinderObject finderObject3 = ((zd2.v0) c(zd2.v0.class)).f444180m;
                if (((finderObject3 == null || (liveInfo = finderObject3.getLiveInfo()) == null) ? null : (i52) liveInfo.getCustom(15)) != null) {
                    String strH4 = ((zd2.v0) c(zd2.v0.class)).h4();
                    if (strH4 != null && strH4.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        return;
                    }
                }
            }
        }
        al2 al2Var = new al2();
        nc ncVar = nc.f334681a;
        xd2.n nVar = nc.D;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = nc.D;
        if (nVar2 != null && (qVar = nVar2.f422707c) != null) {
            i16 = qVar.f422755k;
        }
        al2Var.set(5, Integer.valueOf(i16));
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        AppCompatActivity appCompatActivity = this.f389182b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        xd2.m mVar = this.f389184d;
        if (mVar != null && (liveConfig2 = mVar.f422690d) != null) {
            j16 = liveConfig2.f64551s;
        }
        long j17 = j16;
        if (mVar != null && (liveConfig = mVar.f422690d) != null) {
            str = liveConfig.f64556x;
        }
        pa.o5(paVar, mMActivity, j17, str == null ? "" : str, 0, 2, "", true, null, null, 0L, null, false, false, null, al2Var, false, 5, new w5(new SoftReference(this), str2), 16256, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:508:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0979  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(wq4.ns1 r65) {
        /*
            Method dump skipped, instructions count: 3092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.l5.v(wq4.ns1):void");
    }

    public final void w() throws JSONException {
        StringBuilder sb6 = new StringBuilder("checkMiniWindow:");
        td2.c cVar = this.f389183c;
        sb6.append(cVar != null ? Boolean.valueOf(cVar.getCheckMiniWin()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, sb6.toString(), null);
        td2.c cVar2 = this.f389183c;
        if ((cVar2 == null || cVar2.getCheckMiniWin()) ? false : true) {
            a0();
            this.f228165g1.d();
        }
    }

    public final void x() {
        ArrayList arrayList;
        Object next;
        ni0.s sVarC = C();
        boolean z16 = true;
        if ((sVarC == null || sVarC.V()) ? false : true) {
            return;
        }
        List list = ((zd2.d4) c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((xd2.p) it.next()).f422719a);
        }
        ArrayList arrayList3 = this.f228204t1;
        if (arrayList3 != null && arrayList2.size() == arrayList3.size()) {
            Iterator it5 = arrayList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z16 = false;
                    break;
                }
                String str = (String) it5.next();
                Iterator it6 = arrayList3.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (kotlin.jvm.internal.o.b((String) next, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null) {
                    break;
                }
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f228160f, "isMicUserListDiff otherRoomList: " + arrayList2 + " lastMixOtherRoomUserList: " + this.f228204t1, null);
            this.f228204t1 = arrayList2;
            ArrayList<xd2.p> arrayList4 = new ArrayList();
            arrayList4.addAll(((zd2.d4) c(zd2.d4.class)).f443706s);
            synchronized (arrayList4) {
                for (xd2.p pVar : arrayList4) {
                    boolean zY = ah0.v.y(pVar.f422740v, 16);
                    String str2 = pVar.f422721c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    L(zY, str2);
                }
            }
        }
    }

    public final void y(long j16, String str) {
        if (x8.D0(str, ((zd2.x0) c(zd2.x0.class)).f444316p.f411178n)) {
            long jC = kc.c();
            zd2.d4 d4Var = (zd2.d4) c(zd2.d4.class);
            long j17 = jC - j16;
            if (j17 < 0) {
                j17 = 0;
            }
            d4Var.U = j17;
        }
    }
}
