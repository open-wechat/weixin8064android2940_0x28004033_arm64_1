package de2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.assist.z8;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.a50;
import com.tencent.mm.plugin.finder.live.plugin.a60;
import com.tencent.mm.plugin.finder.live.plugin.a8;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.bu;
import com.tencent.mm.plugin.finder.live.plugin.c8;
import com.tencent.mm.plugin.finder.live.plugin.cz;
import com.tencent.mm.plugin.finder.live.plugin.d5;
import com.tencent.mm.plugin.finder.live.plugin.e9;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.h8;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.j5;
import com.tencent.mm.plugin.finder.live.plugin.j8;
import com.tencent.mm.plugin.finder.live.plugin.k70;
import com.tencent.mm.plugin.finder.live.plugin.ka;
import com.tencent.mm.plugin.finder.live.plugin.kn;
import com.tencent.mm.plugin.finder.live.plugin.l60;
import com.tencent.mm.plugin.finder.live.plugin.ll;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.o5;
import com.tencent.mm.plugin.finder.live.plugin.o8;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.q5;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.t4;
import com.tencent.mm.plugin.finder.live.plugin.ul;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import com.tencent.mm.plugin.finder.live.plugin.v40;
import com.tencent.mm.plugin.finder.live.plugin.v5;
import com.tencent.mm.plugin.finder.live.plugin.v80;
import com.tencent.mm.plugin.finder.live.plugin.v9;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.w50;
import com.tencent.mm.plugin.finder.live.plugin.w7;
import com.tencent.mm.plugin.finder.live.plugin.w8;
import com.tencent.mm.plugin.finder.live.plugin.wl0;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.plugin.yw;
import com.tencent.mm.plugin.finder.live.plugin.z7;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.viewmodel.b6;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tavkit.component.TAVExporter;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import md2.n4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.dd;
import qb2.nc;
import qb2.qd;
import qb2.sc;
import tw4.u7;
import wq4.aj1;
import wq4.al2;
import wq4.ev0;
import wq4.fv0;
import wq4.hu1;
import wq4.ku1;
import wq4.o60;
import wq4.sf1;
import wq4.th1;
import wq4.ty1;
import wq4.zk2;
import y62.jf;
import y62.xu;
import yc2.p4;
import zd2.a5;
import zd2.c6;

/* loaded from: classes3.dex */
public final class k4 extends w62.b {
    public re2.f A;
    public se2.n B;
    public cp2.e C;
    public cp2.k0 D;
    public com.tencent.mm.plugin.finder.live.plugin.w0 E;
    public com.tencent.mm.plugin.finder.live.plugin.y0 F;
    public ll G;
    public ul H;
    public kn I;

    /* renamed from: J */
    public no f210424J;
    public z7 K;
    public w50 L;
    public q7 M;
    public com.tencent.mm.plugin.finder.live.plugin.s3 N;
    public iv O;
    public ka2.w P;
    public v80 Q;
    public ka R;
    public j8 S;
    public v9 T;
    public w8 U;
    public e9 V;
    public sa W;
    public v10 X;
    public j5 Y;
    public q5 Z;

    /* renamed from: a0 */
    public h8 f210425a0;

    /* renamed from: b0 */
    public eh f210426b0;

    /* renamed from: c0 */
    public rk f210427c0;

    /* renamed from: d0 */
    public o8 f210428d0;

    /* renamed from: e0 */
    public v5 f210429e0;

    /* renamed from: f */
    public final String f210430f;

    /* renamed from: f0 */
    public l60 f210431f0;

    /* renamed from: g */
    public o5 f210432g;

    /* renamed from: g0 */
    public x00 f210433g0;

    /* renamed from: h */
    public s9 f210434h;

    /* renamed from: h0 */
    public a50 f210435h0;

    /* renamed from: i */
    public k70 f210436i;

    /* renamed from: i0 */
    public oz f210437i0;

    /* renamed from: j */
    public za0 f210438j;

    /* renamed from: j0 */
    public int f210439j0;

    /* renamed from: k */
    public sg f210440k;

    /* renamed from: k0 */
    public final com.tencent.mm.sdk.platformtools.e4 f210441k0;

    /* renamed from: l */
    public c8 f210442l;

    /* renamed from: l0 */
    public int f210443l0;

    /* renamed from: m */
    public ul2.t f210444m;

    /* renamed from: m0 */
    public final o f210445m0;

    /* renamed from: n */
    public vf f210446n;

    /* renamed from: n0 */
    public final s f210447n0;

    /* renamed from: o */
    public a60 f210448o;

    /* renamed from: o0 */
    public JSONObject f210449o0;

    /* renamed from: p */
    public d5 f210450p;

    /* renamed from: q */
    public yw f210451q;

    /* renamed from: r */
    public bu f210452r;

    /* renamed from: s */
    public cz f210453s;

    /* renamed from: t */
    public av f210454t;

    /* renamed from: u */
    public v40 f210455u;

    /* renamed from: v */
    public a80 f210456v;

    /* renamed from: w */
    public pb0 f210457w;

    /* renamed from: x */
    public n6 f210458x;

    /* renamed from: y */
    public t4 f210459y;

    /* renamed from: z */
    public nr f210460z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f210430f = "FinderLiveAnchorStartUIC";
        this.f210441k0 = new com.tencent.mm.sdk.platformtools.e4("LiveCommonInfoPlugin::Timer", (com.tencent.mm.sdk.platformtools.d4) new j4(this), true);
        this.f210443l0 = ((zd2.v0) c(zd2.v0.class)).f444198p2;
        this.f210445m0 = new o(this);
        this.f210447n0 = new s(this);
    }

    public static void H(k4 k4Var, xd2.p pVar, int i16, boolean z16, boolean z17, di5.l lVar, int i17, Object obj) {
        boolean z18 = (i17 & 4) != 0 ? false : z16;
        boolean z19 = (i17 & 8) != 0 ? false : z17;
        di5.l lVar2 = (i17 & 16) != 0 ? null : lVar;
        k4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "start postCloseLinkMsgCheckRetry linkMicUser: " + pVar, null);
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            ld2.u.f(aVar, null, null, new b4(pVar, z19, k4Var, i16, z18, lVar2, null), 3, null);
        }
    }

    public static final View j(k4 k4Var, int i16, View view) {
        k4Var.getClass();
        View viewInflate = ((ViewStub) view.findViewById(i16)).inflate();
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final void k(k4 k4Var) {
        th0.q qVar;
        td2.a aVar = k4Var.f389172c;
        if (aVar == null || aVar.isLiveStarted() || aVar.isLiveFinished()) {
            return;
        }
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_preview_onstop_release_enable, 1) == 1) || (qVar = k4Var.f389174e) == null) {
            return;
        }
        qVar.C0();
    }

    public static /* synthetic */ void o(k4 k4Var, String str, boolean z16, boolean z17, di5.l lVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        k4Var.n(str, z16, z17, lVar);
    }

    public final void A(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "initShoppingPlugins,user:" + ((zd2.v0) c(zd2.v0.class)).f444185n + ",bind shop:" + ((c6) c(c6.class)).A3() + ", init:" + z16, null);
        td2.a aVar = this.f389172c;
        if (aVar == null || !z16) {
            return;
        }
        View viewFindViewById = aVar.findViewById(R.id.flv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f210456v = new a80((ViewGroup) viewFindViewById, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B() {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.k4.B():void");
    }

    public final void C(boolean z16, String str) {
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
                    if (kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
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
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "mutePkAnchorAllUser mute: " + z16 + " userName: " + str + " list: " + arrayList2, null);
        th0.q qVar = this.f389174e;
        if (qVar != null) {
            qVar.d0(arrayList2);
        }
    }

    public final void D(List list) {
        Object next;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        xd2.m data2;
        LiveRoomControllerStore liveRoomControllerStore2;
        vh0.d dVar;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (x8.D0(((zd2.x0) c(zd2.x0.class)).f444316p.f411178n, ((UserVolumeInfo) next).f64559d)) {
                        break;
                    }
                }
            }
        }
        UserVolumeInfo userVolumeInfo = (UserVolumeInfo) next;
        if (userVolumeInfo != null) {
            int i16 = userVolumeInfo.f64560e;
            th0.q qVar = this.f389174e;
            if (i16 > ((qVar == null || (dVar = qVar.S) == null) ? 0 : dVar.f381649a)) {
                c8 c8Var = this.f210442l;
                if (c8Var != null) {
                    ah0.v.V(new a8(c8Var, true));
                }
                ka2.w wVar = this.P;
                if (wVar != null) {
                    wVar.x1().b(true);
                }
                td2.a aVar = this.f389172c;
                if (aVar == null || (data2 = aVar.getData()) == null || (liveRoomControllerStore2 = data2.f422692f) == null) {
                    return;
                }
                h72.m.a(liveRoomControllerStore2, true);
                return;
            }
        }
        c8 c8Var2 = this.f210442l;
        if (c8Var2 != null) {
            ah0.v.V(new a8(c8Var2, false));
        }
        ka2.w wVar2 = this.P;
        if (wVar2 != null) {
            wVar2.x1().b(false);
        }
        td2.a aVar2 = this.f389172c;
        if (aVar2 == null || (data = aVar2.getData()) == null || (liveRoomControllerStore = data.f422692f) == null) {
            return;
        }
        h72.m.a(liveRoomControllerStore, false);
    }

    public final void E() {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        td2.a aVar = this.f389172c;
        if (aVar != null && (data = aVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.g(liveRoomControllerStore));
        }
        ka2.w wVar = this.P;
        if (wVar != null) {
            wVar.C1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:941:0x0723  */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v51, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v54 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(int r26, android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 3225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.k4.F(int, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v72 */
    public final void G(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        JSONObject jSONObject;
        zk2 zk2VarD3;
        td2.a aVarE;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStoreA;
        jf jfVar;
        xd2.m data2;
        LiveRoomControllerStore liveRoomControllerStoreA2;
        vh0.p pVarN;
        vh0.p pVarN2;
        vh0.p pVarN3;
        s9 s9Var;
        vh0.p pVar;
        vf vfVar;
        aj1 aj1Var;
        byte[] byteArray;
        aj1 aj1Var2;
        xd2.m data3;
        LiveRoomControllerStore liveRoomControllerStoreA3;
        xu xuVar;
        d72.c0 c0VarP3;
        byte[] byteArray2;
        byte[] byteArray3;
        xd2.m data4;
        LiveRoomControllerStore liveRoomControllerStoreA4;
        i72.r0 r0Var;
        Object objY;
        FinderContact finderContact;
        FinderContact finderContact2;
        xd2.m data5;
        LiveRoomControllerStore liveRoomControllerStoreA5;
        th1 th1Var;
        i72.r0 r0Var2;
        xd2.m data6;
        LiveRoomControllerStore liveRoomControllerStoreA6;
        xd2.m data7;
        LiveRoomControllerStore liveRoomControllerStoreA7;
        y62.k kVar;
        xd2.m data8;
        LiveRoomControllerStore liveRoomControllerStoreA8;
        i72.u1 u1Var;
        xd2.m data9;
        LiveRoomControllerStore liveRoomControllerStoreA9;
        i72.u1 u1Var2;
        List<xd2.p> listR3;
        xd2.m data10;
        LiveRoomControllerStore liveRoomControllerStoreA10;
        i72.h hVar;
        String string;
        kotlin.jvm.internal.o.g(status, "status");
        th1Var = null;
        th1 th1Var2 = null;
        bitmapO3 = null;
        bitmapO3 = null;
        bitmapO3 = null;
        bitmapO3 = null;
        bitmapO3 = null;
        bitmapO3 = null;
        Bitmap bitmapO3 = null;
        ?? r142 = 0;
         = 0;
         = 0;
        ?? r143 = 0;
        r142 = 0;
        switch (status.ordinal()) {
            case 7:
                boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW") : false;
                r();
                nc ncVar = nc.f334681a;
                ncVar.D();
                ncVar.v(0L, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0));
                th0.q qVarH = h();
                if (qVarH != null) {
                    qVarH.l();
                }
                if (((zd2.v0) c(zd2.v0.class)).Y3() || ((zd2.x0) c(zd2.x0.class)).Q3()) {
                    th0.q qVarH2 = h();
                    if (qVarH2 != null) {
                        Drawable drawable = f().getResources().getDrawable(R.drawable.ajc);
                        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
                        qVarH2.D0(ah0.v.n(drawable));
                    }
                } else {
                    hu1 hu1VarF3 = ((zd2.x0) c(zd2.x0.class)).F3();
                    if ((hu1VarF3 != null && md2.k4.f304092a.T1(hu1VarF3)) == true) {
                        th0.q qVarH3 = h();
                        if (qVarH3 != null) {
                            qVarH3.C0();
                        }
                    } else {
                        th0.q qVarH4 = h();
                        if (qVarH4 != null) {
                            qVarH4.G0();
                        }
                    }
                }
                re2.f fVar = this.A;
                if (fVar != null) {
                    ah0.v.V(new re2.d(fVar));
                }
                cp2.e eVar = this.C;
                if (eVar != null && !eVar.t1()) {
                    ah0.v.V(new cp2.c(eVar));
                }
                iv ivVar = this.O;
                if (ivVar != null) {
                    ivVar.x1();
                }
                if (((zd2.v0) c(zd2.v0.class)).W4()) {
                    com.tencent.mm.sdk.platformtools.e4 e4Var = this.f210441k0;
                    e4Var.d();
                    e4Var.c(1000L, 1000L);
                }
                I();
                md2.k4.f304092a.L0().putInt("live_status_flag", 1);
                td2.a aVarE2 = e();
                if (aVarE2 != null) {
                    aVarE2.checkPauseStateWhenLiveStart();
                }
                qb2.f0 f0Var = nc.f334697i;
                if (f0Var != null) {
                    f0Var.e(true);
                }
                if (!((yc2.h0) bv4.n0.c(yc2.h0.class)).ga().j()) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    qa.L6((qa) mVarC, yc2.i4.f434001e, "", null, 4, null);
                }
                c6 c6Var = (c6) ncVar.i(c6.class);
                if (c6Var != null && (zk2VarD3 = c6Var.D3()) != null) {
                    int integer = zk2VarD3.getInteger(0) == 0 ? 3 : zk2VarD3.getInteger(1);
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.h0.dd((yc2.h0) mVarC2, 8, integer, 0L, 0, 12, null);
                }
                yb2.f fVarT = ncVar.t("activeMicHeartBeat");
                if (fVarT != null) {
                    fVarT.a(20000L);
                }
                int iB3 = ((LiveAnchorSlice) c(LiveAnchorSlice.class)).B3();
                long jA3 = ((LiveAnchorSlice) c(LiveAnchorSlice.class)).A3();
                if (iB3 == 0 || jA3 == 0) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    jSONObject.put("entrance_type", iB3);
                    jSONObject.put("entrance_id", jA3);
                    zd2.z0 z0Var = (zd2.z0) c(zd2.z0.class);
                    Integer numD3 = z0Var.D3();
                    Long lC3 = z0Var.C3();
                    String strB3 = z0Var.B3();
                    if (numD3 != null && lC3 != null && strB3 != null) {
                        long jLongValue = lC3.longValue();
                        jSONObject.put("strategy_id", numD3.intValue());
                        jSONObject.put("guide_live_id", jLongValue);
                        jSONObject.put("guide_finderusername", strB3);
                    }
                }
                if (jSONObject != null) {
                    jSONObject.put("display_mode", ((o60) ((kotlinx.coroutines.flow.g3) ((zd2.x0) c(zd2.x0.class)).B3()).getValue()).getNumber());
                }
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                qa.wf((qa) mVarC3, yc2.a1.f433727e.h(), jSONObject != null ? jSONObject.toString() : null, null, 4, null);
                com.tencent.mm.sdk.platformtools.m2.i(this.f210430f, "START_LIVE byMiniWin:" + z16);
                return;
            case 8:
                td2.a aVar = this.f389172c;
                if (aVar == null) {
                    return;
                }
                aVar.setMiniWinPermission(false);
                return;
            case 9:
                if (!(((zd2.v0) c(zd2.v0.class)).X1 == 0) && md2.k4.f304092a.M(this.f389186a)) {
                    long j16 = ((zd2.x0) c(zd2.x0.class)).D3().getLong(0);
                    byte[] bArrC3 = ((zd2.x0) c(zd2.x0.class)).C3();
                    String strE = np2.c.e(f());
                    long jK3 = ((zd2.x0) c(zd2.x0.class)).K3();
                    sf1 sf1VarF = ((zd2.v0) c(zd2.v0.class)).N3().f();
                    new rb2.d1(j16, bArrC3, strE, jK3, sf1VarF, 0, new jd2.a(j16, bArrC3, strE, jK3, sf1VarF)).j();
                }
                td2.a aVar2 = this.f389172c;
                if (aVar2 != null) {
                    aVar2.setMiniWinPermission(false);
                }
                th0.q qVarH5 = h();
                if (qVarH5 != null) {
                    qVarH5.m0();
                }
                td2.a aVarE3 = e();
                if (aVarE3 != null) {
                    aVarE3.finish();
                    return;
                }
                return;
            case 21:
                Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("PARAM_FINDER_LIVE_FORCE_TASK", true)) : null;
                int i16 = bundle != null ? bundle.getInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 0) : 0;
                if (bundle != null) {
                    bundle.getInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 0);
                }
                th0.q qVarH6 = h();
                if (((qVarH6 == null || (pVarN3 = qVarH6.N()) == null || pVarN3.f()) ? false : true) != false) {
                    hu1 hu1VarF32 = ((zd2.x0) c(zd2.x0.class)).F3();
                    if ((hu1VarF32 != null && md2.k4.f304092a.n2(hu1VarF32)) == true) {
                        th0.q qVarH7 = h();
                        if (((qVarH7 == null || (pVarN2 = qVarH7.N()) == null || !pVarN2.j()) ? false : true) == true) {
                            th0.q qVarH8 = h();
                            if (qVarH8 != null) {
                                bitmapO3 = qVarH8.P();
                            }
                        } else {
                            th0.q qVarH9 = h();
                            if (qVarH9 != null && (pVarN = qVarH9.N()) != null && pVarN.e()) {
                                r143 = 1;
                            }
                            if (r143 != 0) {
                                bitmapO3 = ((zd2.v0) c(zd2.v0.class)).n4();
                            }
                        }
                    } else {
                        hu1 hu1VarF33 = ((zd2.x0) c(zd2.x0.class)).F3();
                        if (hu1VarF33 != null && md2.k4.f304092a.T1(hu1VarF33)) {
                            r142 = 1;
                        }
                        if (r142 != 0 && (aVarE = e()) != null && (data = aVarE.getData()) != null && (liveRoomControllerStoreA = data.a()) != null && (jfVar = (jf) liveRoomControllerStoreA.controller(jf.class)) != null) {
                            bitmapO3 = jfVar.O3();
                        }
                    }
                    Bitmap bitmap = bitmapO3;
                    ((rd5.t0) rd5.t0.f344539d).h(qd.f334839d, "Finder.LiveExceptionMonitor");
                    nc ncVar2 = nc.f334681a;
                    ncVar2.U();
                    ncVar2.P();
                    th0.q qVarH10 = h();
                    if (qVarH10 != null) {
                        qVarH10.E(new uh0.a(f(), boolValueOf != null ? boolValueOf.booleanValue() : true, false, i16, 0, bitmap, false, null, ((zd2.v0) c(zd2.v0.class)).E4(), null, false, TAVExporter.VIDEO_EXPORT_WIDTH, null));
                    }
                    td2.a aVarE4 = e();
                    if (aVarE4 != null && (data2 = aVarE4.getData()) != null && (liveRoomControllerStoreA2 = data2.a()) != null) {
                        d72.y.f208552a.b(liveRoomControllerStoreA2);
                    }
                    if (ah0.v.y(((zd2.v0) c(zd2.v0.class)).u4(), 524288)) {
                        ncVar2.W();
                    }
                    md2.k4.f304092a.R2(d(), 2);
                }
                p4 p4VarG = ((yc2.h0) bv4.n0.c(yc2.h0.class)).ga().g();
                p4VarG.c(p4VarG.a() + 1);
                ((a5) c(a5.class)).B3();
                return;
            case 27:
                th0.q qVar = this.f389174e;
                if (!((qVar == null || (pVar = qVar.D) == null || !pVar.j()) ? false : true) || (s9Var = this.f210434h) == null) {
                    return;
                }
                s9Var.D1();
                return;
            case 42:
                td2.a aVar3 = this.f389172c;
                if (!((aVar3 == null || aVar3.isLandscape()) ? false : true) || (vfVar = this.f210446n) == null) {
                    return;
                }
                vfVar.t0().post(new y3(bundle, this, vfVar));
                return;
            case 55:
                nc.f334681a.v(0L, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0));
                qb2.f0 f0Var2 = nc.f334697i;
                if (f0Var2 != null) {
                    f0Var2.e(true);
                    return;
                }
                return;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "start live failed", null);
                if (!((zd2.v0) c(zd2.v0.class)).Q4()) {
                    a60 a60Var = this.f210448o;
                    if (a60Var != null) {
                        a60Var.K0(8);
                    }
                    s9 s9Var2 = this.f210434h;
                    if (s9Var2 != null) {
                        s9Var2.K0(8);
                    }
                    ka kaVar = this.R;
                    if (kaVar != null) {
                        kaVar.K0(8);
                    }
                    td2.a aVarE5 = e();
                    if (aVarE5 != null) {
                        String strP3 = ((zd2.v0) c(zd2.v0.class)).P3();
                        String string2 = f().getResources().getString(R.string.gdc);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        aVarE5.showTipWithBlurBg(strP3, string2);
                    }
                }
                bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                qa qaVar = (qa) mVarC4;
                yc2.a1 a1Var = yc2.a1.f433727e;
                yc2.o3[] o3VarArr = yc2.o3.f434195d;
                qa.wf(qaVar, 4L, String.valueOf(1), null, 4, null);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Jd(bundle != null ? bundle.getInt("live_user_exit_reason", 0) : 0);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Cd(yc2.t1.f434528f);
                return;
            case 62:
                B();
                return;
            case 63:
                Boolean boolValueOf2 = bundle != null ? Boolean.valueOf(bundle.getBoolean("PARAM_FINDER_LIVE_POST_AFTER_FACE_VERIFY", false)) : null;
                com.tencent.mm.sdk.platformtools.m2.i(this.f210430f, "createLive afterFaceVerify:" + boolValueOf2);
                if (kotlin.jvm.internal.o.b(boolValueOf2, Boolean.TRUE)) {
                    w();
                    return;
                }
                byte[] byteArray4 = bundle != null ? bundle.getByteArray("PARAM_KEY_POST_OBJECT_DESC") : null;
                if (byteArray4 != null) {
                    zd2.x0 x0Var = (zd2.x0) c(zd2.x0.class);
                    FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
                    finderObjectDesc.parseFrom(byteArray4);
                    x0Var.V3(finderObjectDesc);
                    u8 u8Var = u8.f97112a;
                    com.tencent.mm.plugin.finder.assist.w8 w8Var = y8.f97209a;
                    u8.c(u8Var, w8Var.b().a(), null, true, false, 10, null);
                    u8.c(u8Var, w8Var.a().a(), null, false, false, 14, null);
                    z8.f97263b = kc.a();
                    w();
                    return;
                }
                return;
            case 121:
                if (bundle == null || (byteArray = bundle.getByteArray("PARAM_FINDER_LIVE_ERROR_PAGE")) == null) {
                    aj1Var = null;
                } else {
                    aj1Var = new aj1();
                    try {
                        aj1Var.parseFrom(byteArray);
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e(this.f210430f, "statusChange:", th6);
                    }
                }
                String string3 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_FACE_VERIFY_URL") : null;
                String string4 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_USERNAME") : null;
                o5 o5VarY = y();
                if (o5VarY != null) {
                    o5VarY.v1(string3, string4, aj1Var);
                }
                o5 o5VarY2 = y();
                if (o5VarY2 != null) {
                    o5VarY2.K0(0);
                    return;
                }
                return;
            case 122:
            case 140:
                if (bundle == null || (byteArray2 = bundle.getByteArray("PARAM_FINDER_LIVE_ERROR_PAGE")) == null) {
                    aj1Var2 = null;
                } else {
                    aj1Var2 = new aj1();
                    try {
                        aj1Var2.parseFrom(byteArray2);
                    } catch (Throwable th7) {
                        com.tencent.mm.sdk.platformtools.m2.e(this.f210430f, "statusChange:", th7);
                    }
                }
                int i17 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_ERROR_CODE") : 0;
                td2.a aVarE6 = e();
                if (aVarE6 != null && (data3 = aVarE6.getData()) != null && (liveRoomControllerStoreA3 = data3.a()) != null && (xuVar = (xu) liveRoomControllerStoreA3.controller(xu.class)) != null && (c0VarP3 = xuVar.P3()) != null) {
                    c0VarP3.c(8);
                }
                td2.a aVarE7 = e();
                if (aVarE7 != null) {
                    com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(aVarE7, false, 1, null);
                }
                k70 k70Var = this.f210436i;
                if (k70Var != null) {
                    k70Var.K0(8);
                }
                s9 s9Var3 = this.f210434h;
                if (s9Var3 != null) {
                    s9Var3.K0(8);
                }
                za0 za0Var = this.f210438j;
                if (za0Var != null) {
                    za0Var.K0(8);
                }
                sg sgVar = this.f210440k;
                if (sgVar != null) {
                    sgVar.K0(8);
                }
                a60 a60Var2 = this.f210448o;
                if (a60Var2 != null) {
                    a60Var2.K0(8);
                }
                vf vfVar2 = this.f210446n;
                if (vfVar2 != null) {
                    vfVar2.K0(8);
                }
                d5 d5Var = this.f210450p;
                if (d5Var != null) {
                    d5Var.K0(8);
                }
                yw ywVar = this.f210451q;
                if (ywVar != null) {
                    ywVar.K0(8);
                }
                bu buVar = this.f210452r;
                if (buVar != null) {
                    buVar.K0(8);
                }
                cz czVar = this.f210453s;
                if (czVar != null) {
                    czVar.K0(8);
                }
                av avVar = this.f210454t;
                if (avVar != null) {
                    avVar.K0(8);
                }
                pb0 pb0Var = this.f210457w;
                if (pb0Var != null) {
                    pb0Var.K0(8);
                }
                n6 n6Var = this.f210458x;
                if (n6Var != null) {
                    n6Var.K0(8);
                }
                v40 v40Var = this.f210455u;
                if (v40Var != null) {
                    v40Var.K0(8);
                }
                a80 a80Var = this.f210456v;
                if (a80Var != null) {
                    a80Var.K0(8);
                }
                z7 z7Var = this.K;
                if (z7Var != null) {
                    z7Var.K0(8);
                }
                w50 w50Var = this.L;
                if (w50Var != null) {
                    w50Var.K0(8);
                }
                q7 q7Var = this.M;
                if (q7Var != null) {
                    q7Var.K0(8);
                }
                ka2.w wVar = this.P;
                if (wVar != null) {
                    wVar.K0(8);
                }
                t4 t4Var = this.f210459y;
                if (t4Var != null) {
                    t4Var.K0(8);
                }
                ll llVar = this.G;
                if (llVar != null) {
                    llVar.K0(8);
                }
                ul ulVar = this.H;
                if (ulVar != null) {
                    ulVar.K0(8);
                }
                kn knVar = this.I;
                if (knVar != null) {
                    knVar.K0(8);
                }
                no noVar = this.f210424J;
                if (noVar != null) {
                    noVar.K0(8);
                }
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = this.N;
                if (s3Var != null) {
                    s3Var.K0(8);
                }
                x00 x00Var = this.f210433g0;
                if (x00Var != null) {
                    x00Var.K0(8);
                }
                a50 a50Var = this.f210435h0;
                if (a50Var != null) {
                    a50Var.K0(8);
                }
                eh ehVar = this.f210426b0;
                if (ehVar != null) {
                    ehVar.K0(8);
                }
                if (status == aj0.b.K2) {
                    o5 o5VarY3 = y();
                    if (o5VarY3 != null) {
                        o5VarY3.t1(((zd2.v0) c(zd2.v0.class)).P3(), aj1Var2, i17);
                    }
                    if (y() != null) {
                        com.tencent.mm.sdk.platformtools.m2.i(this.f210430f, "live end by force quit!");
                        ((zd2.l2) c(zd2.l2.class)).C3(true);
                        ((zd2.l2) c(zd2.l2.class)).B3(aj1Var2);
                        ((zd2.l2) c(zd2.l2.class)).A3(Integer.valueOf(i17));
                    }
                } else {
                    o5 o5VarY4 = y();
                    if (o5VarY4 != null) {
                        o5VarY4.u1(((zd2.v0) c(zd2.v0.class)).P3(), aj1Var2, i17);
                    }
                }
                o5 o5VarY5 = y();
                if (o5VarY5 != null) {
                    o5VarY5.K0(0);
                }
                th0.q qVarH11 = h();
                if (qVarH11 != null) {
                    qVarH11.w(4);
                }
                dd ddVarG = g();
                if (ddVarG != null) {
                    ((qb2.e4) ddVarG).t(1, new x3(this));
                }
                qb2.d4.d(qb2.d4.f334257a, f(), d(), 0, 4, null);
                sc.f334915a.b();
                nc.f334681a.C();
                return;
            case 130:
                boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR") : false;
                td2.a aVar4 = this.f389172c;
                if (aVar4 != null) {
                    aVar4.onScreenClear(z17);
                    return;
                }
                return;
            case 135:
                if (bundle == null || (byteArray3 = bundle.getByteArray("PARAM_FINDER_LIVE_TOP_COMMENT")) == null) {
                    return;
                }
                ku1 ku1Var = new ku1();
                ku1Var.parseFrom(byteArray3);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ku1Var);
                pb0 pb0Var2 = this.f210457w;
                if (pb0Var2 != null) {
                    pb0Var2.y1(arrayList);
                }
                p4 p4VarG2 = ((yc2.h0) bv4.n0.c(yc2.h0.class)).ga().g();
                p4VarG2.d(p4VarG2.b() + 1);
                return;
            case 160:
                com.tencent.mm.plugin.finder.live.plugin.s3 s3Var2 = this.N;
                if (s3Var2 != null) {
                    s3Var2.f108212y.n();
                    return;
                }
                return;
            case 161:
                l(bundle);
                return;
            case 162:
                m(bundle);
                return;
            case 165:
                boolean z18 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_LINK_MIC_ENABLE") : true;
                if (!z18) {
                    if (((zd2.d4) c(zd2.d4.class)).N3().size() > 0) {
                        List listN3 = ((zd2.d4) c(zd2.d4.class)).N3();
                        kotlin.jvm.internal.o.f(listN3, "<get-anchorPkMicUserList>(...)");
                        synchronized (listN3) {
                            objY = ph5.n0.Y(listN3, 0);
                        }
                        xd2.p pVar2 = (xd2.p) objY;
                        if (pVar2 != null) {
                            th1 th1VarB = pVar2.b();
                            zb2.h.f443354a.d((th1VarB == null || (finderContact2 = (FinderContact) th1VarB.getCustom(0)) == null) ? null : finderContact2.getUsername());
                            th1 th1VarB2 = pVar2.b();
                            o(this, (th1VarB2 == null || (finderContact = (FinderContact) th1VarB2.getCustom(0)) == null) ? null : finderContact.getUsername(), true, true, null, 8, null);
                        }
                    } else {
                        List listR32 = ((zd2.d4) c(zd2.d4.class)).R3();
                        kotlin.jvm.internal.o.f(listR32, "<get-audienceLinkMicUserList>(...)");
                        synchronized (listR32) {
                            Iterator it = listR32.iterator();
                            while (it.hasNext()) {
                                H(this, (xd2.p) it.next(), 1, false, true, null, 20, null);
                            }
                        }
                        ((zd2.d4) c(zd2.d4.class)).R3().clear();
                        td2.a aVarE8 = e();
                        if (aVarE8 != null && (data4 = aVarE8.getData()) != null && (liveRoomControllerStoreA4 = data4.a()) != null && (r0Var = (i72.r0) liveRoomControllerStoreA4.controller(i72.r0.class)) != null) {
                            r0Var.T3();
                        }
                    }
                }
                if (z18) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.i(this.f210430f, "enable is false,linkMicState is " + ((zd2.d4) c(zd2.d4.class)).W3());
                q();
                return;
            case 166:
                com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "anchor setting disable mic", null);
                q();
                return;
            case 172:
                td2.a aVar5 = this.f389172c;
                if (aVar5 == null || (data5 = aVar5.getData()) == null || (liveRoomControllerStoreA5 = data5.a()) == null) {
                    return;
                }
                byte[] byteArray5 = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_BYTES_DATA") : null;
                Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE")) : null;
                byte[] byteArray6 = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE_BUFFER ") : null;
                th1 th1Var3 = new th1();
                if (byteArray5 == null) {
                    th1Var = null;
                } else {
                    try {
                        th1Var3.parseFrom(byteArray5);
                        th1Var = th1Var3;
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                if (th1Var == null || (r0Var2 = (i72.r0) liveRoomControllerStoreA5.controller(i72.r0.class)) == null) {
                    return;
                }
                i72.r0.Q3(r0Var2, th1Var, null, numValueOf != null ? numValueOf.intValue() : 0, byteArray6, new z3(this), 2, null);
                return;
            case e41.t.CTRL_INDEX /* 173 */:
                td2.a aVar6 = this.f389172c;
                if (aVar6 == null || (data6 = aVar6.getData()) == null || (liveRoomControllerStoreA6 = data6.a()) == null) {
                    return;
                }
                byte[] byteArray7 = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_BYTES_DATA") : null;
                th1 th1Var4 = new th1();
                if (byteArray7 != null) {
                    try {
                        th1Var4.parseFrom(byteArray7);
                        th1Var2 = th1Var4;
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    }
                }
                i72.r0 r0Var3 = (i72.r0) liveRoomControllerStoreA6.controller(i72.r0.class);
                if (r0Var3 != null) {
                    r0Var3.P3(th1Var2);
                }
                q7 q7Var2 = this.M;
                if (q7Var2 != null) {
                    q7Var2.J1();
                    return;
                }
                return;
            case 174:
                ((zd2.d4) c(zd2.d4.class)).C = 5;
                ty1 ty1Var = new ty1();
                byte[] byteArray8 = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_RANDOM_MATCH_LINK_MIC_CONTACT_LIST") : null;
                if (byteArray8 == null) {
                    ty1Var = null;
                } else {
                    try {
                        ty1Var.parseFrom(byteArray8);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
                    }
                }
                w50 w50Var2 = this.L;
                if (w50Var2 != null) {
                    w50Var2.v1(wl0.f108901e, ty1Var != null ? ty1Var.getList(1) : null);
                }
                int iI4 = ((zd2.d4) c(zd2.d4.class)).i4() > 0 ? ((zd2.d4) c(zd2.d4.class)).i4() : 20;
                com.tencent.mm.sdk.platformtools.m2.i(this.f210430f, "[LinkMicPk] launch random link mic pk, timeout:" + iI4);
                zb2.h.f443354a.a(((long) iI4) * 1000);
                return;
            case 184:
                v80 v80Var = this.Q;
                if (v80Var != null) {
                    v80Var.s1();
                    return;
                }
                return;
            case 190:
                boolean z19 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_MUTE_MIC", false) : false;
                ((zd2.v0) c(zd2.v0.class)).p6(z19);
                if (z19) {
                    th0.q qVarH12 = h();
                    if (qVarH12 != null) {
                        qVarH12.b0(true);
                    }
                } else {
                    th0.q qVarH13 = h();
                    if (qVarH13 != null) {
                        qVarH13.b0(false);
                    }
                }
                ka2.w wVar2 = this.P;
                if (wVar2 != null) {
                    wVar2.A1(z19);
                }
                td2.a aVarE9 = e();
                if (aVarE9 == null || (data7 = aVarE9.getData()) == null || (liveRoomControllerStoreA7 = data7.a()) == null || (kVar = (y62.k) liveRoomControllerStoreA7.controller(y62.k.class)) == null) {
                    return;
                }
                kVar.P3();
                return;
            case 199:
                td2.a aVar7 = this.f389172c;
                if (aVar7 == null || (data8 = aVar7.getData()) == null || (liveRoomControllerStoreA8 = data8.a()) == null || (u1Var = (i72.u1) liveRoomControllerStoreA8.controller(i72.u1.class)) == null) {
                    return;
                }
                i72.u1.T3(u1Var, null, 1, null);
                return;
            case 200:
                td2.a aVar8 = this.f389172c;
                if (aVar8 == null || (data9 = aVar8.getData()) == null || (liveRoomControllerStoreA9 = data9.a()) == null || (u1Var2 = (i72.u1) liveRoomControllerStoreA9.controller(i72.u1.class)) == null) {
                    return;
                }
                i72.u1.V3(u1Var2, false, null, 2, null);
                return;
            case 206:
                if (((zd2.d4) c(zd2.d4.class)).V3() != null) {
                    G(aj0.b.f3843y3, null);
                    return;
                }
                List list = ((zd2.d4) c(zd2.d4.class)).f443714w;
                if (!(list != null && (list.isEmpty() ^ true)) || (listR3 = ((zd2.d4) c(zd2.d4.class)).R3()) == null) {
                    return;
                }
                synchronized (listR3) {
                    for (xd2.p pVar3 : listR3) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("PARAM_FINDER_LIVE_MIC_ID", pVar3.j());
                        G(aj0.b.f3843y3, bundle2);
                    }
                }
                return;
            case 217:
                td2.a aVar9 = this.f389172c;
                if (aVar9 == null || (data10 = aVar9.getData()) == null || (liveRoomControllerStoreA10 = data10.a()) == null || (hVar = (i72.h) liveRoomControllerStoreA10.controller(i72.h.class)) == null) {
                    return;
                }
                hVar.Q3(bundle, h());
                return;
            case 218:
                th0.q qVar2 = this.f389174e;
                if (qVar2 != null) {
                    qVar2.H0(false);
                    return;
                }
                return;
            case 229:
                boolean z26 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_PK_ANCHOR_IS_MUTE") : false;
                if (bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_MIC_USER_NAME")) == null) {
                    string = "";
                }
                C(z26, string);
                th0.q qVarH14 = h();
                if (qVarH14 != null) {
                    qVarH14.H0(false);
                    return;
                }
                return;
            case x61.a1.CTRL_INDEX /* 230 */:
                q7 q7Var3 = this.M;
                if (q7Var3 != null) {
                    q7Var3.J1();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void I() {
        if (((c6) c(c6.class)).A3()) {
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = this.N;
            if (s3Var != null) {
                s3Var.D1();
            }
            dd ddVarG = g();
            if (ddVarG != null) {
                AppCompatActivity appCompatActivity = this.f389171b;
                kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((qb2.e4) ddVarG).N((MMActivity) appCompatActivity, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) c(zd2.x0.class)).f444313m, np2.c.e(appCompatActivity), ((zd2.x0) c(zd2.x0.class)).f444314n, null, 1, ((zd2.v0) c(zd2.v0.class)).f444126b5, new c4(this));
            }
        }
    }

    public final void J(boolean z16, xd2.p pVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "removeVisitorLinkData filterBySession: " + z16 + " linkMicUser: " + pVar, null);
        d4 d4Var = new d4(z16, pVar);
        List list = ((zd2.d4) c(zd2.d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        ah0.v.F(list, d4Var);
        List list2 = ((zd2.d4) c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
        ah0.v.F(list2, d4Var);
        Map map = ((zd2.d4) c(zd2.d4.class)).f443716x;
        kotlin.jvm.internal.o.f(map, "<get-audienceLinkMicUserTempMap>(...)");
        ah0.v.G(map, d4Var);
        List list3 = ((zd2.d4) c(zd2.d4.class)).A;
        kotlin.jvm.internal.o.f(list3, "<get-linkMicUserInfoList>(...)");
        ah0.v.F(list3, d4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K() {
        /*
            r9 = this;
            java.lang.Class<yc2.h0> r0 = yc2.h0.class
            bv4.m r1 = bv4.n0.c(r0)
            yc2.h0 r1 = (yc2.h0) r1
            r1.getClass()
            yc2.h4 r1 = yc2.h0.f433913i
            boolean r2 = r1.Y
            if (r2 == 0) goto L26
            yc2.w1 r2 = yc2.w1.f434651e
            r2 = 4
            java.lang.String r2 = java.lang.String.valueOf(r2)
            bv4.m r3 = bv4.n0.c(r0)
            yc2.h0 r3 = (yc2.h0) r3
            r3.getClass()
            r3 = 0
            r1.Y = r3
        L24:
            r5 = r2
            goto L6a
        L26:
            bv4.m r2 = bv4.n0.c(r0)
            yc2.h0 r2 = (yc2.h0) r2
            r2.getClass()
            boolean r2 = r1.f433949f
            if (r2 != 0) goto L62
            bv4.m r2 = bv4.n0.c(r0)
            yc2.h0 r2 = (yc2.h0) r2
            r2.getClass()
            boolean r1 = r1.f433951g
            if (r1 == 0) goto L41
            goto L62
        L41:
            java.lang.Class<nz.q> r1 = nz.q.class
            bv4.m r1 = bv4.n0.c(r1)
            nz.q r1 = (nz.q) r1
            mz.m r1 = (mz.m) r1
            r1.getClass()
            boolean r1 = ex1.a.f224473p
            if (r1 == 0) goto L5a
            yc2.w1 r1 = yc2.w1.f434651e
            r1 = 5
            java.lang.String r2 = java.lang.String.valueOf(r1)
            goto L24
        L5a:
            yc2.w1 r1 = yc2.w1.f434651e
            r1 = 3
            java.lang.String r2 = java.lang.String.valueOf(r1)
            goto L24
        L62:
            yc2.e1[] r1 = yc2.e1.f433843d
            r1 = 6
            java.lang.String r2 = java.lang.String.valueOf(r1)
            goto L24
        L6a:
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r1 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r3 = r0
            pp2.qa r3 = (pp2.qa) r3
            yc2.i4 r4 = yc2.i4.f434004g
            r6 = 0
            r7 = 4
            r8 = 0
            pp2.qa.L6(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.k4.K():void");
    }

    public final void L(int i16) throws JSONException {
        int i17 = ((LiveAnchorSlice) c(LiveAnchorSlice.class)).f110594h;
        long j16 = ((LiveAnchorSlice) c(LiveAnchorSlice.class)).f110595i;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 12);
        jSONObject.put("entrance_type", i17);
        jSONObject.put("entrance_id", j16);
        jSONObject.put("result", i16);
        jSONObject.put("display_mode", ((o60) ((kotlinx.coroutines.flow.g3) ((zd2.x0) c(zd2.x0.class)).D).getValue()).f406326d);
        zd2.z0 z0Var = (zd2.z0) c(zd2.z0.class);
        Integer num = z0Var.f444376w;
        Long l16 = z0Var.f444377x;
        String str = z0Var.f444378y;
        if (num != null && l16 != null && str != null) {
            long jLongValue = l16.longValue();
            jSONObject.put("strategy_id", num.intValue());
            jSONObject.put("guide_live_id", jLongValue);
            jSONObject.put("guide_finderusername", str);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 36L, jSONObject.toString(), null, 4, null);
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i M(di5.a aVar) {
        try {
            return (com.tencent.mm.plugin.finder.live.plugin.i) aVar.invoke();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f210430f, "safetyInflate exception", th6);
            md2.k4.f304092a.E("onSelected exception msg: " + th6.getMessage());
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N(boolean r14) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.k4.N(boolean):void");
    }

    public final void O(String str) {
        zb2.h.f443354a.b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean P() {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.k4.P():boolean");
    }

    @Override // w62.b
    public void i(td2.a baseRouter) throws JSONException {
        ViewGroup viewGroup;
        ViewStub viewStub;
        ViewStub viewStub2;
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        super.i(baseRouter);
        nc.f334681a.w();
        td2.a aVar = this.f389172c;
        if (aVar != null) {
            this.f210434h = (s9) M(new s0(aVar));
            this.f210436i = (k70) M(new d1(aVar));
            this.A = (re2.f) M(new o1(aVar));
            this.C = (cp2.e) M(new z1(aVar));
            this.D = (cp2.k0) M(new k2(aVar));
            this.E = (com.tencent.mm.plugin.finder.live.plugin.w0) M(new p2(aVar));
            this.F = (com.tencent.mm.plugin.finder.live.plugin.y0) M(new q2(aVar));
            this.f210438j = (za0) M(new r2(aVar));
            this.f210440k = (sg) M(new s2(aVar));
            ViewGroup viewGroup2 = (ViewGroup) aVar.findViewById(R.id.jp);
            this.f210444m = viewGroup2 != null ? new ul2.t(viewGroup2, aVar) : null;
            this.f210448o = (a60) M(new k0(aVar));
            this.f210446n = (vf) M(new l0(aVar));
            this.f210450p = (d5) M(new m0(aVar));
            this.f210451q = (yw) M(new n0(aVar));
            View viewFindViewById = aVar.findViewById(R.id.szu);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup3 = (ViewGroup) viewFindViewById;
            int i16 = Build.VERSION.SDK_INT;
            AppCompatActivity appCompatActivity = this.f389171b;
            if (i16 > 25) {
                md2.p4 p4Var = md2.p4.f304158a;
                n4 n4Var = n4.f304135e;
                kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
                LayoutInflater layoutInflater = appCompatActivity.getLayoutInflater();
                kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
                viewGroup = (ViewGroup) p4Var.b(R.layout.dxu, viewGroup3, false, n4Var, appCompatActivity, layoutInflater);
            } else {
                View viewInflate = LayoutInflater.from(appCompatActivity).inflate(R.layout.dxu, viewGroup3, false);
                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) viewInflate;
            }
            viewGroup3.addView(viewGroup);
            this.f210452r = (bu) M(new o0(viewGroup, aVar));
            this.f210453s = (cz) M(new p0(aVar, this));
            this.f210454t = (av) M(new q0(aVar));
            this.f210432g = (o5) M(new r0(aVar));
            if (nc.f334703o) {
                this.H = (ul) M(new t0(aVar));
            } else {
                this.G = (ll) M(new u0(aVar));
            }
            this.I = (kn) M(new v0(aVar, this));
            no noVar = this.f210424J;
            if (noVar == null) {
                noVar = (no) M(new w0(aVar));
            }
            this.f210424J = noVar;
            if (noVar != null) {
                noVar.K0(8);
            }
            this.f210457w = (pb0) M(new x0(aVar));
            this.f210458x = (n6) M(new y0(aVar));
            this.f210459y = (t4) M(new z0(aVar));
            this.f210460z = (nr) M(new a1(aVar));
            this.B = (se2.n) M(new b1(aVar));
            this.K = (z7) M(new c1(aVar));
            this.L = (w50) M(new e1(aVar));
            this.M = (q7) M(new f1(aVar));
            this.P = (ka2.w) M(new g1(aVar));
            this.N = (com.tencent.mm.plugin.finder.live.plugin.s3) M(new h1(aVar));
            this.Q = (v80) M(new i1(aVar));
            this.R = (ka) M(new j1(aVar));
            this.S = (j8) M(new k1(aVar));
            this.T = (v9) M(new l1(aVar));
            this.U = (w8) M(new m1(aVar));
            this.V = (e9) M(new n1(aVar));
            this.W = (sa) M(new p1(aVar));
            this.O = (iv) M(new s1(aVar));
            this.f210442l = (c8) M(new t1(aVar));
            this.X = (v10) M(new u1(aVar));
            this.Y = (j5) M(new v1(aVar));
            this.Z = (q5) M(new w1(aVar));
            this.f210425a0 = (h8) M(new x1(aVar));
            this.f210426b0 = (eh) M(new a2(aVar));
            this.f210427c0 = (rk) M(new b2(this, aVar));
            rk rkVar = this.f210427c0;
            if (rkVar != null) {
                rkVar.K0(8);
            }
            this.f210428d0 = (o8) M(new c2(aVar));
            this.f210429e0 = (v5) M(new d2(aVar));
            l60 l60Var = this.f210431f0;
            if (l60Var == null) {
                l60Var = (l60) M(new j2(aVar));
            }
            this.f210431f0 = l60Var;
            this.f210437i0 = (oz) M(new l2(aVar));
            if (this.f210455u == null) {
                this.f210455u = (v40) M(new m2(aVar));
                v40 v40Var = this.f210455u;
                if (v40Var != null) {
                    v40Var.K0(8);
                }
            }
            if (this.f210433g0 == null && (viewStub2 = (ViewStub) aVar.findViewById(R.id.ff8)) != null) {
                this.f210433g0 = (x00) M(new n2(viewStub2, aVar));
                x00 x00Var = this.f210433g0;
                if (x00Var != null) {
                    x00Var.K0(8);
                }
            }
            if (this.f210435h0 == null && (viewStub = (ViewStub) aVar.findViewById(R.id.fjb)) != null) {
                a50 a50Var = (a50) M(new o2(viewStub, aVar));
                this.f210435h0 = a50Var;
                if (a50Var != null) {
                    a50Var.K0(8);
                }
            }
            A(true);
            com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(aVar, false, 1, null);
            s9 s9Var = this.f210434h;
            if (s9Var != null) {
                s9Var.K0(0);
            }
            k70 k70Var = this.f210436i;
            if (k70Var != null) {
                k70Var.K0(8);
            }
            za0 za0Var = this.f210438j;
            if (za0Var != null) {
                za0Var.K0(8);
            }
            sg sgVar = this.f210440k;
            if (sgVar != null) {
                sgVar.K0(8);
            }
            ul2.t tVar = this.f210444m;
            if (tVar != null) {
                tVar.K0(8);
            }
            a60 a60Var = this.f210448o;
            if (a60Var != null) {
                a60Var.K0(8);
            }
            vf vfVar = this.f210446n;
            if (vfVar != null) {
                vfVar.K0(8);
            }
            d5 d5Var = this.f210450p;
            if (d5Var != null) {
                d5Var.K0(8);
            }
            yw ywVar = this.f210451q;
            if (ywVar != null) {
                ywVar.K0(8);
            }
            bu buVar = this.f210452r;
            if (buVar != null) {
                buVar.K0(8);
            }
            cz czVar = this.f210453s;
            if (czVar != null) {
                czVar.K0(8);
            }
            av avVar = this.f210454t;
            if (avVar != null) {
                avVar.K0(8);
            }
            n6 n6Var = this.f210458x;
            if (n6Var != null) {
                n6Var.K0(8);
            }
            v40 v40Var2 = this.f210455u;
            if (v40Var2 != null) {
                v40Var2.K0(8);
            }
            a80 a80Var = this.f210456v;
            if (a80Var != null) {
                a80Var.K0(8);
            }
            o5 o5Var = this.f210432g;
            if (o5Var != null) {
                o5Var.K0(8);
            }
            ll llVar = this.G;
            if (llVar != null) {
                llVar.K0(8);
            }
            ul ulVar = this.H;
            if (ulVar != null) {
                ulVar.K0(8);
            }
            kn knVar = this.I;
            if (knVar != null) {
                knVar.K0(8);
            }
            no noVar2 = this.f210424J;
            if (noVar2 != null) {
                noVar2.K0(8);
            }
            t4 t4Var = this.f210459y;
            if (t4Var != null) {
                t4Var.K0(8);
            }
            nr nrVar = this.f210460z;
            if (nrVar != null) {
                nrVar.K0(8);
            }
            z7 z7Var = this.K;
            if (z7Var != null) {
                z7Var.K0(8);
            }
            w50 w50Var = this.L;
            if (w50Var != null) {
                w50Var.K0(8);
            }
            q7 q7Var = this.M;
            if (q7Var != null) {
                q7Var.K0(8);
            }
            ka2.w wVar = this.P;
            if (wVar != null) {
                wVar.K0(8);
            }
            j8 j8Var = this.S;
            if (j8Var != null) {
                j8Var.K0(8);
            }
            o8 o8Var = this.f210428d0;
            if (o8Var != null) {
                o8Var.K0(8);
            }
            v5 v5Var = this.f210429e0;
            if (v5Var != null) {
                v5Var.K0(8);
            }
            v9 v9Var = this.T;
            if (v9Var != null) {
                v9Var.K0(8);
            }
            w8 w8Var = this.U;
            if (w8Var != null) {
                w8Var.K0(8);
            }
            e9 e9Var = this.V;
            if (e9Var != null) {
                e9Var.K0(8);
            }
            re2.f fVar = this.A;
            if (fVar != null) {
                fVar.K0(8);
            }
            se2.n nVar = this.B;
            if (nVar != null) {
                nVar.K0(8);
            }
            cp2.e eVar = this.C;
            if (eVar != null) {
                eVar.K0(8);
            }
            cp2.k0 k0Var = this.D;
            if (k0Var != null) {
                k0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = this.E;
            if (w0Var != null) {
                w0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.y0 y0Var = this.F;
            if (y0Var != null) {
                y0Var.K0(8);
            }
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = this.N;
            if (s3Var != null) {
                s3Var.K0(8);
            }
            x00 x00Var2 = this.f210433g0;
            if (x00Var2 != null) {
                x00Var2.K0(8);
            }
            a50 a50Var2 = this.f210435h0;
            if (a50Var2 != null) {
                a50Var2.K0(8);
            }
            iv ivVar = this.O;
            if (ivVar != null) {
                ivVar.K0(8);
            }
            j5 j5Var = this.Y;
            if (j5Var != null) {
                j5Var.K0(8);
            }
            q5 q5Var = this.Z;
            if (q5Var != null) {
                q5Var.K0(8);
            }
            sa saVar = this.W;
            if (saVar != null) {
                saVar.K0(8);
            }
            v10 v10Var = this.X;
            if (v10Var != null) {
                v10Var.K0(8);
            }
            h8 h8Var = this.f210425a0;
            if (h8Var != null) {
                h8Var.K0(8);
            }
            eh ehVar = this.f210426b0;
            if (ehVar != null) {
                ehVar.K0(8);
            }
            av avVar2 = this.f210454t;
            if (avVar2 != null) {
                avVar2.B1();
            }
            aVar.showProgressWithBlurBg(((zd2.v0) c(zd2.v0.class)).f444185n);
        }
        baseRouter.setExternalCallback(new d3(this, baseRouter));
    }

    public final void l(Bundle bundle) {
        String string;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.h hVar;
        if (bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_MIC_ID")) == null) {
            string = "";
        }
        td2.a aVar = this.f389172c;
        if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (hVar = (i72.h) liveRoomControllerStore.controller(i72.h.class)) == null) {
            return;
        }
        hVar.P3(string);
    }

    public final void m(Bundle bundle) throws JSONException {
        ArrayList arrayList;
        String string;
        Object next;
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "closeLinkMic: curLinkUser:" + ((zd2.d4) c(zd2.d4.class)).V3() + ", audienceLinkMicUserList:" + ((zd2.d4) c(zd2.d4.class)).f443714w + ", linkMicState:" + ((zd2.d4) c(zd2.d4.class)).C, null);
        if (((zd2.d4) c(zd2.d4.class)).C == 5) {
            zb2.h.f443354a.f();
            p(new g(this));
            return;
        }
        String string2 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_MIC_ID") : null;
        int i16 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_MIC_CLOSE_SCENE") : 1;
        List list = ((zd2.d4) c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.d(list);
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (x8.D0(((xd2.p) obj).f422724f, string2)) {
                    arrayList.add(obj);
                }
            }
        }
        xd2.p pVar = (xd2.p) ph5.n0.X(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "closeLinkMic: micId:" + string2 + " closeScene: " + i16 + " micUser:" + pVar, null);
        if (pVar != null) {
            H(this, pVar, i16, false, false, new h(this, pVar), 12, null);
            return;
        }
        boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SELF_EXIT_PK", false) : false;
        if (bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_MIC_USER_NAME")) == null) {
            string = "";
        }
        List list2 = ((zd2.d4) c(zd2.d4.class)).f443699p;
        kotlin.jvm.internal.o.f(list2, "<get-recomApplylinkMicUserList>(...)");
        synchronized (list2) {
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422721c, string)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        }
        xd2.p pVar2 = (xd2.p) next;
        boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_NEED_TOAST_MIC", false) : false;
        if (!z16 && pVar2 == null && ((zd2.d4) c(zd2.d4.class)).V3() == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "closeLinkMic: no one to close!", null);
            ((zd2.d4) c(zd2.d4.class)).C = 0;
            z7 z7Var = this.K;
            if (z7Var != null) {
                ah0.v.V(new w7(z7Var));
                return;
            }
            return;
        }
        zb2.h.f443354a.d(string);
        n(string, z16, z17, new i(this));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.i4 i4Var = yc2.i4.G;
        JSONObject jSONObject = new JSONObject();
        yc2.h1 h1Var = yc2.h1.f433922e;
        jSONObject.putOpt("type", 8);
        jSONObject.putOpt("result", 1);
        qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
    }

    public final void n(String str, boolean z16, boolean z17, di5.l lVar) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        td2.a aVar = this.f389172c;
        if (aVar == null || (data = aVar.getData()) == null || (liveRoomControllerStore = data.f422692f) == null || (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        r0Var.R3(str, z16, z17, new j(this));
    }

    public final void p(di5.l lVar) {
        dd ddVarG = g();
        if (ddVarG != null) {
            ((qb2.e4) ddVarG).f0(((zd2.x0) this.f389186a.a(zd2.x0.class)).f444314n, ((zd2.x0) this.f389186a.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) this.f389186a.a(zd2.x0.class)).f444313m, ((zd2.x0) this.f389186a.a(zd2.x0.class)).f444321u, np2.c.e(this.f389171b), 2, ((zd2.d4) this.f389186a.a(zd2.d4.class)).Q, new k(this, lVar));
        }
    }

    public final void q() {
        if (((zd2.d4) c(zd2.d4.class)).C == 5) {
            zb2.h.f443354a.f();
            p(new l(this));
        } else {
            w50 w50Var = this.L;
            if (w50Var != null) {
                w50Var.u1();
            }
        }
    }

    public final void r() {
        xd2.q qVar;
        xd2.q qVar2;
        StringBuilder sb6 = new StringBuilder("checkFinderObject id:");
        FinderObject finderObject = ((zd2.v0) c(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append(", nonceId:");
        sb6.append(((zd2.x0) c(zd2.x0.class)).f444321u);
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, sb6.toString(), null);
        int i16 = 0;
        if (((zd2.v0) c(zd2.v0.class)).f444180m != null) {
            FinderObject finderObject2 = ((zd2.v0) c(zd2.v0.class)).f444180m;
            if (!(finderObject2 != null && finderObject2.getId() == 0)) {
                return;
            }
        }
        if (x8.K0(((zd2.x0) c(zd2.x0.class)).f444321u)) {
            return;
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
        AppCompatActivity appCompatActivity = this.f389171b;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        pa.o5((pa) mVarC, (MMActivity) appCompatActivity, ((zd2.x0) c(zd2.x0.class)).f444313m, ((zd2.x0) c(zd2.x0.class)).f444321u, 0, 2, "", true, null, null, 0L, null, false, false, null, al2Var, false, 0, new n(this), 114560, null);
    }

    public final void s(String str) {
        td2.a aVar;
        if (((zd2.x0) c(zd2.x0.class)).N3() && (aVar = this.f389172c) != null) {
            ld2.u.f(aVar, null, null, new p(this, str, null), 3, null);
        }
    }

    public final boolean t() {
        boolean zP;
        vh0.p pVar;
        StringBuilder sb6 = new StringBuilder("checkMiniWindow:");
        td2.a aVar = this.f389172c;
        sb6.append(aVar != null ? Boolean.valueOf(aVar.getCheckMiniWin()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, sb6.toString(), null);
        td2.a aVar2 = this.f389172c;
        if ((aVar2 == null || aVar2.getCheckMiniWin()) ? false : true) {
            zP = P();
            this.f210441k0.d();
            td2.a aVar3 = this.f389172c;
            if (aVar3 != null) {
                aVar3.setCheckMiniWin(true);
            }
        } else {
            zP = false;
        }
        if (zP) {
            return true;
        }
        th0.q qVar = this.f389174e;
        return qVar != null && (pVar = qVar.D) != null && pVar.f();
    }

    public final void u() {
        qb2.h4 h4Var = ((zd2.d4) c(zd2.d4.class)).Y;
        if (h4Var != null && h4Var.g() && ((zd2.d4) c(zd2.d4.class)).f443706s.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "checkReleaseBattle release", null);
            ((zd2.p2) c(zd2.p2.class)).R3();
            sa saVar = this.W;
            if (saVar != null) {
                saVar.A1();
            }
        }
    }

    public final void v(int i16) {
        String str = ((zd2.d4) c(zd2.d4.class)).T.f405537f;
        if (str == null || str.length() == 0) {
            return;
        }
        if (i16 == 1 && i16 == 3) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f210430f, "start setFocusMicSetting focusUserId: ", null);
        dd ddVarG = g();
        if (ddVarG != null) {
            ((qb2.e4) ddVarG).l0(((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) c(zd2.x0.class)).f444313m, ((zd2.d4) c(zd2.d4.class)).T.f405535d, "", ((zd2.d4) c(zd2.d4.class)).T.f405538g, ((zd2.d4) c(zd2.d4.class)).T.f405539h, ((zd2.d4) c(zd2.d4.class)).T.f405540i, new e4(this, ""));
        }
    }

    public final void w() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        n82.c cVarCheckActiveAndGet;
        tb2.e eVar = nc.E;
        if (eVar == null || (k0Var = nc.f334687d) == null || (cVarCheckActiveAndGet = k0Var.checkActiveAndGet()) == null) {
            return;
        }
        kotlinx.coroutines.l.d(cVarCheckActiveAndGet, null, null, new y(eVar, this, null), 3, null);
    }

    public final void x(boolean z16, fv0 fv0Var) throws JSONException, Resources.NotFoundException {
        AppCompatActivity activity = this.f389171b;
        if (z16) {
            if (ph5.z.E(new Integer[]{1, 5}, Integer.valueOf(fv0Var.getInteger(0)))) {
                ((zd2.v0) this.f389186a.a(zd2.v0.class)).f444219s5 = true;
            }
            kotlin.jvm.internal.o.g(activity, "activity");
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).P3();
            return;
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.finder.live.viewmodel.w7) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).K3();
        td2.a aVar = this.f389172c;
        if (aVar != null) {
            aj0.c.e(aVar, aj0.b.f3766i, null, 2, null);
        }
    }

    public o5 y() {
        return this.f210432g;
    }

    public final void z(int i16, int i17, String str, ev0 ev0Var, aj1 aj1Var) throws JSONException, Resources.NotFoundException {
        fv0 fv0Var;
        String str2 = this.f210430f;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "handleLiveErr errCode:" + i17 + " errMsg:" + str, null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        yc2.o3[] o3VarArr = yc2.o3.f434195d;
        qa.wf(qaVar, 4L, String.valueOf(1), null, 4, null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h0.f433913i.N = i17;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Cd(yc2.t1.f434528f);
        if (md2.k4.f304092a.p1(i16, i17, ev0Var != null ? (aj1) ev0Var.getCustom(3) : null, this.f389171b, new h0(this))) {
            return;
        }
        AppCompatActivity activity = this.f389171b;
        if (i17 == -200196) {
            if (ev0Var == null || (fv0Var = (fv0) ev0Var.getCustom(6)) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "warn_page = " + ah0.b0.g(fv0Var), null);
            kotlin.jvm.internal.o.g(activity, "activity");
            x(((b6) d05.z.f207384a.a(activity).a(b6.class)).B3(fv0Var, new i0(this, fv0Var)), fv0Var);
            if (fv0Var.getInteger(0) == 3) {
                L(3);
                return;
            }
            return;
        }
        if (i17 == -100038) {
            td2.a aVar = this.f389172c;
            if (aVar != null) {
                aj0.c.e(aVar, aj0.b.H, null, 2, null);
                return;
            }
            return;
        }
        switch (i17) {
            case -200018:
            case -200017:
                break;
            default:
                switch (i17) {
                    case -200013:
                        break;
                    case -200012:
                    case -200011:
                        u7.makeText(activity, activity.getResources().getString(R.string.dcd), 0).show();
                        td2.a aVar2 = this.f389172c;
                        if (aVar2 != null) {
                            aj0.c.e(aVar2, aj0.b.H, null, 2, null);
                            break;
                        }
                        break;
                    case -200010:
                        u7.makeText(activity, activity.getResources().getString(R.string.d4k), 0).show();
                        td2.a aVar3 = this.f389172c;
                        if (aVar3 != null) {
                            aj0.c.e(aVar3, aj0.b.f3766i, null, 2, null);
                            break;
                        }
                        break;
                    case -200009:
                        u7.makeText(activity, activity.getResources().getString(R.string.clb), 0).show();
                        td2.a aVar4 = this.f389172c;
                        if (aVar4 != null) {
                            aj0.c.e(aVar4, aj0.b.f3766i, null, 2, null);
                            break;
                        }
                        break;
                    default:
                        u7.makeText(activity, activity.getResources().getString(R.string.cla), 0).show();
                        td2.a aVar5 = this.f389172c;
                        if (aVar5 != null) {
                            aj0.c.e(aVar5, aj0.b.f3766i, null, 2, null);
                            break;
                        }
                        break;
                }
                return;
        }
        Bundle bundle = new Bundle();
        if (aj1Var != null) {
            bundle.putByteArray("PARAM_FINDER_LIVE_ERROR_PAGE", aj1Var.toByteArray());
            bundle.putInt("PARAM_FINDER_LIVE_ERROR_CODE", i17);
        }
        td2.a aVar6 = this.f389172c;
        if (aVar6 != null) {
            aVar6.statusChange(aj0.b.K2, bundle);
        }
    }
}
