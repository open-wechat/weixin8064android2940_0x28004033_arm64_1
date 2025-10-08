package xj2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.lk;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.qa;
import wq4.hj0;
import wq4.jp1;
import wq4.p62;
import wq4.uz1;
import wq4.yk2;
import yc2.f3;

/* loaded from: classes3.dex */
public final class k1 {

    /* renamed from: s */
    public static volatile k1 f424160s;

    /* renamed from: b */
    public ak2.c f424163b;

    /* renamed from: c */
    public tb2.e f424164c;

    /* renamed from: e */
    public ek2.b0 f424166e;

    /* renamed from: f */
    public ek2.t f424167f;

    /* renamed from: m */
    public boolean f424174m;

    /* renamed from: n */
    public boolean f424175n;

    /* renamed from: o */
    public ek2.a0 f424176o;

    /* renamed from: p */
    public b f424177p;

    /* renamed from: q */
    public l f424178q;

    /* renamed from: r */
    public static final u0 f424159r = new u0(null);

    /* renamed from: t */
    public static final oh5.g f424161t = oh5.h.a(t0.f424235d);

    /* renamed from: a */
    public final List f424162a = new ArrayList();

    /* renamed from: d */
    public final ak2.a f424165d = new ak2.a();

    /* renamed from: g */
    public final oh5.g f424168g = oh5.h.a(new w0(this));

    /* renamed from: h */
    public final oh5.g f424169h = oh5.h.a(new j1(this));

    /* renamed from: i */
    public final oh5.g f424170i = oh5.h.a(new h1(this));

    /* renamed from: j */
    public final oh5.g f424171j = oh5.h.a(new d1(this));

    /* renamed from: k */
    public final HashSet f424172k = new HashSet();

    /* renamed from: l */
    public final HashSet f424173l = new HashSet();

    public static final boolean a(k1 k1Var) {
        k1Var.getClass();
        com.tencent.mm.app.x.INSTANCE.getClass();
        String str = (String) ph5.n0.g0(new ArrayList(com.tencent.mm.app.x.f51234v));
        ek2.b0 b0Var = k1Var.f424166e;
        Context uIContext = b0Var != null ? b0Var.getUIContext() : null;
        Activity activity = uIContext instanceof Activity ? (Activity) uIContext : null;
        return kotlin.jvm.internal.o.b(activity != null ? activity.getClass().getName() : null, str);
    }

    public static final void b(k1 k1Var, int i16) {
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        boolean z16 = false;
        int i17 = jVar != null ? jVar.f212129r : 0;
        dk2.j jVar2 = (dk2.j) k1Var.e(dk2.j.class);
        int iI3 = jVar2 != null ? dk2.j.I3(jVar2, 0, 1, null) : 0;
        StringBuilder sb6 = new StringBuilder("onVideoPlayEndLogic source:");
        sb6.append(i16);
        sb6.append(" total:");
        sb6.append(i17);
        sb6.append(",offset:");
        dk2.j jVar3 = (dk2.j) k1Var.e(dk2.j.class);
        sb6.append(jVar3 != null ? Integer.valueOf(jVar3.f212128q) : null);
        sb6.append(",previewTimeLimit:");
        sb6.append(iI3);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        if (i17 < iI3) {
            dk2.j jVar4 = (dk2.j) k1Var.e(dk2.j.class);
            if (jVar4 != null) {
                jVar4.R3(2);
            }
            ek2.b0 b0Var = k1Var.f424166e;
            if (b0Var != null) {
                b0Var.j(i16);
            }
            ek2.t tVar = k1Var.f424167f;
            if (tVar != null) {
                tVar.j(i16);
                return;
            }
            return;
        }
        dk2.j jVar5 = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar5 != null) {
            jVar5.R3(3);
        }
        ek2.b0 b0Var2 = k1Var.f424166e;
        if (b0Var2 != null) {
            b0Var2.b(i16);
        }
        zd2.g0 g0Var = (zd2.g0) k1Var.e(zd2.g0.class);
        if (g0Var != null && g0Var.G3()) {
            z16 = true;
        }
        if (z16) {
            ek2.t tVar2 = k1Var.f424167f;
            if (tVar2 != null) {
                tVar2.b(i16);
                return;
            }
            return;
        }
        ek2.t tVar3 = k1Var.f424167f;
        if (tVar3 != null) {
            tVar3.j(i16);
        }
    }

    public static final void c(k1 k1Var, int i16) {
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            jVar.R3(1);
        }
        dk2.j jVar2 = (dk2.j) k1Var.e(dk2.j.class);
        k1Var.m(i16, jVar2 != null ? jVar2.B3() : 0L);
        ek2.t tVar = k1Var.f424167f;
        if (tVar != null) {
            tVar.i(i16);
        }
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.i(i16);
        }
    }

    public static final void d(k1 k1Var, Intent intent) {
        ek2.t tVar = k1Var.f424167f;
        if (tVar != null) {
            zd2.v0 v0Var = (zd2.v0) k1Var.e(zd2.v0.class);
            Point pointA = v0Var != null ? vi0.g0.f381988a.a(v0Var.f444162i2, v0Var.f444167j2) : new Point(lk.e(a3.f181960a, R.dimen.a10), lk.e(a3.f181960a, R.dimen.a0z));
            dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
            long jB3 = jVar != null ? jVar.B3() : 0L;
            dk2.j jVar2 = (dk2.j) k1Var.e(dk2.j.class);
            boolean zG3 = jVar2 != null ? jVar2.G3() : false;
            int intExtra = intent.getIntExtra("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 0);
            u0 u0Var = f424159r;
            u0Var.a().k((l2) ((oh5.n) tVar.f221934o).getValue());
            qi0.n nVarE = tVar.e();
            ek2.a0 a0Var = u0Var.a().f424176o;
            nVarE.f(pointA, jB3, zG3, intExtra, 12, new qi0.s(a0Var != null && a0Var.f221889a.isPlaying(), 0, false, false, false, null, null, false, 254, null));
        }
    }

    public static void t(k1 k1Var, int i16, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, int i17, Object obj) {
        JSONObject jSONObject4 = (i17 & 2) != 0 ? null : jSONObject;
        JSONObject jSONObject5 = (i17 & 4) != 0 ? null : jSONObject2;
        JSONObject jSONObject6 = (i17 & 8) != 0 ? null : jSONObject3;
        if ((i17 & 16) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        ek2.t tVar = k1Var.f424167f;
        if (tVar != null) {
            tVar.q(i16, jSONObject4, jSONObject5, jSONObject6, z17);
        }
    }

    public final androidx.lifecycle.c1 e(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e eVar = this.f424164c;
        if (eVar != null) {
            return eVar.a(bu5);
        }
        return null;
    }

    public final LiveRoomControllerStore f() {
        xd2.m mVarA;
        ak2.c cVar = this.f424163b;
        if (cVar == null || (mVarA = cVar.a()) == null) {
            return null;
        }
        return mVarA.f422692f;
    }

    public final boolean g(long j16, Intent intent, yk2 yk2Var, boolean z16) throws JSONException {
        qd2.a aVar;
        tb2.e eVar;
        jp1 jp1Var;
        xd2.m mVar;
        uz1 uz1Var;
        kotlin.jvm.internal.o.g(intent, "intent");
        if (z16) {
            ek2.t tVar = this.f424167f;
            if (tVar != null) {
                tVar.o();
            }
            ak2.c cVar = this.f424163b;
            if (cVar == null) {
                return true;
            }
            cVar.c(new oh5.l(Long.valueOf(j16), Boolean.TRUE));
            return true;
        }
        if (yk2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveReplayService", "initData fail!", null);
            return false;
        }
        l(3, j16, true);
        ak2.c cVar2 = new ak2.c();
        cVar2.f4086a = yk2Var;
        cVar2.b(yk2Var.getInteger(4));
        ArrayList arrayList = new ArrayList();
        LinkedList list = yk2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObjects(...)");
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = qd2.a.f335566a;
            if (!zHasNext) {
                break;
            }
            FinderObject finderObject = (FinderObject) it.next();
            if (finderObject == null) {
                mVar = null;
            } else {
                mVar = new xd2.m(finderObject);
                aVar.v(mVar, finderObject, 2);
            }
            if (mVar != null) {
                jp1 liveInfo = finderObject.getLiveInfo();
                if (liveInfo != null && (uz1Var = (uz1) liveInfo.getCustom(44)) != null) {
                    ((dk2.j) mVar.f422691e.a(dk2.j.class)).O3(uz1Var.getInteger(2), Boolean.TRUE);
                }
                arrayList.add(mVar);
            }
        }
        cVar2.f4088c = arrayList;
        if (intent.hasExtra("KEY_PAGE_TYPE")) {
            String stringExtra = intent.getStringExtra("KEY_PAGE_TYPE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderReplayLiveData", "set pageType from " + cVar2.f4090e + " to " + stringExtra, null);
            cVar2.f4090e = stringExtra;
        }
        if (intent.hasExtra("KEY_PAGE_SUB_TYPE")) {
            int intExtra = intent.getIntExtra("KEY_PAGE_SUB_TYPE", 0);
            com.tencent.mm.sdk.platformtools.m2.j("FinderReplayLiveData", "set pageSubType from " + cVar2.f4091f + " to " + intExtra, null);
            cVar2.f4091f = intExtra;
        }
        cVar2.c(null);
        Iterator it5 = cVar2.f4088c.iterator();
        while (it5.hasNext()) {
            uz1 uz1Var2 = (uz1) ((zd2.x0) ((xd2.m) it5.next()).f422691e.a(zd2.x0.class)).f444317q.getCustom(44);
            if (uz1Var2 != null) {
                uz1Var2.set(1, 0L);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "set replayData:" + cVar2.hashCode() + ',' + i(), null);
        this.f424163b = cVar2;
        xd2.m mVarA = cVar2.a();
        if (mVarA == null || (eVar = mVarA.f422691e) == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) {
            return true;
        }
        StringBuilder sb6 = new StringBuilder("initData liveInfo:");
        sb6.append(aVar.y(jp1Var));
        sb6.append(",replayInfo:");
        uz1 uz1Var3 = (uz1) jp1Var.getCustom(44);
        sb6.append(uz1Var3 != null ? aVar.m(uz1Var3) : null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r9 = this;
            ek2.t r0 = r9.f424167f
            if (r0 != 0) goto Le
            oh5.g r0 = r9.f424168g
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            ek2.t r0 = (ek2.t) r0
        Le:
            md2.k4 r1 = md2.k4.f304092a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "set replayMiniWindowView:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "FinderLiveReplayService"
            r1.N2(r3, r2)
            r9.f424167f = r0
            if (r0 == 0) goto Lab
            java.lang.Class<dk2.j> r1 = dk2.j.class
            androidx.lifecycle.c1 r1 = r9.e(r1)
            dk2.j r1 = (dk2.j) r1
            r2 = 0
            if (r1 == 0) goto L37
            java.lang.String r1 = r1.A3()
            goto L38
        L37:
            r1 = r2
        L38:
            java.lang.Class<zd2.v0> r3 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r9.e(r3)
            zd2.v0 r3 = (zd2.v0) r3
            if (r3 == 0) goto L47
            java.lang.String r3 = r3.h4()
            goto L48
        L47:
            r3 = r2
        L48:
            com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView r4 = r0.m()
            r4.getClass()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L5c
            int r7 = r1.length()
            if (r7 != 0) goto L5a
            goto L5c
        L5a:
            r7 = r5
            goto L5d
        L5c:
            r7 = r6
        L5d:
            if (r7 != 0) goto L83
            java.lang.String r7 = r4.anchorUsername
            boolean r7 = kotlin.jvm.internal.o.b(r7, r1)
            if (r7 == 0) goto L83
            if (r3 == 0) goto L72
            int r7 = r3.length()
            if (r7 != 0) goto L70
            goto L72
        L70:
            r7 = r5
            goto L73
        L72:
            r7 = r6
        L73:
            if (r7 != 0) goto L83
            java.lang.String r7 = r4.coverUrl
            boolean r7 = kotlin.jvm.internal.o.b(r7, r3)
            if (r7 == 0) goto L83
            boolean r4 = r4.f109675s
            if (r4 != 0) goto L83
            r4 = r6
            goto L84
        L83:
            r4 = r5
        L84:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "setupMiniView haveSetup:"
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "FinderLiveReplayMiniView"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r2)
            if (r4 != 0) goto Lab
            com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView r2 = r0.m()
            r2.k(r1, r3, r5, r6)
            qi0.n r1 = r0.e()
            com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView r0 = r0.m()
            r1.i(r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.k1.h():void");
    }

    public final String i() {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        if (this.f424164c == null) {
            StringBuilder sb6 = new StringBuilder("data is null,liveId:");
            dk2.j jVar = (dk2.j) e(dk2.j.class);
            sb6.append(jVar != null ? Long.valueOf(jVar.B3()) : null);
            sb6.append("-playerWidget:");
            ek2.a0 a0Var = this.f424176o;
            sb6.append(a0Var != null ? a0Var.hashCode() : 0);
            sb6.append("-player:");
            ek2.a0 a0Var2 = this.f424176o;
            finderLiveThumbPlayerProxy = a0Var2 != null ? a0Var2.f221889a : null;
            sb6.append(finderLiveThumbPlayerProxy != null ? finderLiveThumbPlayerProxy.hashCode() : 0);
            sb6.append("-layout:");
            ek2.b0 b0Var = this.f424166e;
            sb6.append(b0Var != null ? b0Var.hashCode() : 0);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder("service liveId:");
        dk2.j jVar2 = (dk2.j) e(dk2.j.class);
        sb7.append(jVar2 != null ? Long.valueOf(jVar2.B3()) : null);
        sb7.append("-playerWidget:");
        ek2.a0 a0Var3 = this.f424176o;
        sb7.append(a0Var3 != null ? a0Var3.hashCode() : 0);
        sb7.append("-player:");
        ek2.a0 a0Var4 = this.f424176o;
        finderLiveThumbPlayerProxy = a0Var4 != null ? a0Var4.f221889a : null;
        sb7.append(finderLiveThumbPlayerProxy != null ? finderLiveThumbPlayerProxy.hashCode() : 0);
        sb7.append("-layout:");
        ek2.b0 b0Var2 = this.f424166e;
        sb7.append(b0Var2 != null ? b0Var2.hashCode() : 0);
        return sb7.toString();
    }

    public final oh5.l j(long j16, ek2.a0 a0Var) {
        if (j16 != 0) {
            dk2.j jVar = (dk2.j) e(dk2.j.class);
            if (j16 == (jVar != null ? jVar.B3() : 0L)) {
                a0Var = this.f424176o;
            }
        }
        if (a0Var != null) {
            return new oh5.l(a0Var, Boolean.TRUE);
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ek2.a0 a0Var2 = new ek2.a0(context, j16);
        i1 i1Var = (i1) ((oh5.n) this.f424169h).getValue();
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = a0Var2.f221889a;
        finderLiveThumbPlayerProxy.setVideoViewCallback(i1Var);
        finderLiveThumbPlayerProxy.setLifecycle((g1) ((oh5.n) this.f424170i).getValue());
        x0 x0Var = new x0(this);
        finderLiveThumbPlayerProxy.setSeiInfoCallback(a0Var2.f221891c);
        a0Var2.f221890b = x0Var;
        return new oh5.l(a0Var2, Boolean.FALSE);
    }

    public final void k(m2 proxy) {
        kotlin.jvm.internal.o.g(proxy, "proxy");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "registerSeiProcessViewCallbackProxy:" + proxy.hashCode(), null);
        this.f424173l.add(proxy);
        proxy.f(this.f424174m, this.f424175n);
    }

    public final void l(int i16, long j16, boolean z16) throws JSONException {
        String str;
        jp1 jp1Var;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        sb5.k eventDetectorAdapter;
        LiveRoomControllerStore liveRoomControllerStoreF;
        boolean z17;
        jp1 jp1Var2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "release source:" + i16 + ", force;" + z16 + ", remote liveId:" + j16 + ", " + i(), null);
        if (!z16) {
            zd2.x0 x0Var = (zd2.x0) e(zd2.x0.class);
            if ((x0Var == null || (jp1Var2 = x0Var.f444317q) == null || j16 != jp1Var2.getLong(0)) ? false : true) {
                z17 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveReplayService", "release remote liveId:" + j16 + ',' + i(), null);
                z17 = false;
            }
            if (!z17) {
                return;
            }
        }
        ek2.b0 b0Var = this.f424166e;
        if (b0Var != null && (b0Var instanceof com.tencent.mm.plugin.finder.live.view.k0) && (liveRoomControllerStoreF = f()) != null) {
            d72.y yVar = d72.y.f208552a;
            Object obj = this.f424166e;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            yVar.i(liveRoomControllerStoreF, new d72.x(liveRoomControllerStoreF, (com.tencent.mm.plugin.finder.live.view.k0) obj));
        }
        LiveRoomControllerStore liveRoomControllerStoreF2 = f();
        if (liveRoomControllerStoreF2 != null) {
            d72.y.f208552a.i(liveRoomControllerStoreF2, new d72.k(liveRoomControllerStoreF2));
        }
        dk2.j jVar = (dk2.j) e(dk2.j.class);
        if (jVar == null) {
            str = "FinderLiveReplayService";
        } else if (jVar.f212120f) {
            jVar.J3(2);
            str = "FinderLiveReplayService";
        } else {
            dk2.j jVar2 = (dk2.j) jVar.business(dk2.j.class);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            str = "FinderLiveReplayService";
            long j17 = jVar2.f212121g;
            long j18 = (j17 <= 0 || j17 >= jElapsedRealtime) ? 0L : jElapsedRealtime - j17;
            if (j16 != 0 || j18 > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("object_id", ah0.v.t(((zd2.x0) jVar.business(zd2.x0.class)).f444313m));
                jSONObject.put("duration", j18 <= 0 ? Integer.valueOf(((dk2.j) jVar.business(dk2.j.class)).f212128q * 1000) : Long.valueOf(j18));
                yc2.x0.f434680a.a(jSONObject);
                qa qaVar = (qa) bv4.n0.c(qa.class);
                f3[] f3VarArr = f3.f433863d;
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ((yc2.h0) qaVar).sd("live_record_duration", string);
            }
            if (j16 != 0 && j18 > 0) {
                int i17 = (int) j18;
                pa paVar = (pa) bv4.n0.c(pa.class);
                hj0 hj0Var = new hj0();
                hj0Var.set(1, np2.c.f(null));
                hj0Var.set(0, Long.valueOf(((zd2.x0) jVar.business(zd2.x0.class)).f444313m));
                hj0Var.set(2, ((zd2.x0) jVar.business(zd2.x0.class)).f444322v);
                p62 p62Var = new p62();
                p62Var.set(0, Integer.valueOf(i17));
                hj0Var.set(8, p62Var);
                ((dz0.d2) paVar).yc(null, 6, hj0Var);
            }
        }
        if (z16 && this.f424165d.f4085b) {
            dk2.e eVar = (dk2.e) d05.u.f207372a.e(f5.class).a(dk2.e.class);
            dk2.j jVar3 = (dk2.j) e(dk2.j.class);
            long jB3 = jVar3 != null ? jVar3.B3() : 0L;
            dk2.j jVar4 = (dk2.j) e(dk2.j.class);
            eVar.A3(jB3, jVar4 != null ? jVar4.f212128q : 0);
        }
        if (z16) {
            l lVar = this.f424178q;
            if (lVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayAudioManager", "releaseAudioFocus audioFocusSession:" + lVar.f424180a, null);
                ho4.j0 j0Var = lVar.f424180a;
                if (j0Var != null) {
                    ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
                }
                lVar.f424180a = null;
            }
            this.f424178q = null;
        }
        q(null);
        tb2.e eVar2 = this.f424164c;
        if (eVar2 != null) {
            eVar2.b();
        }
        n(null);
        ek2.a0 a0Var = this.f424176o;
        if (a0Var != null && (finderLiveThumbPlayerProxy = a0Var.f221889a) != null && (eventDetectorAdapter = finderLiveThumbPlayerProxy.getEventDetectorAdapter()) != null) {
            ((sb5.d) eventDetectorAdapter).b(null);
        }
        ek2.a0 a0Var2 = this.f424176o;
        if (a0Var2 != null) {
            a0Var2.f();
        }
        this.f424176o = null;
        ek2.t tVar = this.f424167f;
        if (tVar != null) {
            StringBuilder sb6 = new StringBuilder("release:");
            tb2.e eVar3 = tVar.f221928f;
            sb6.append((eVar3 == null || (jp1Var = ((zd2.x0) eVar3.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayMiniView", sb6.toString(), null);
            tVar.o();
            tVar.e().g();
            tVar.p(null);
        }
        k4.f304092a.N2(str, "set replayMiniWindowView:" + ((Object) null));
        this.f424167f = null;
        this.f424173l.clear();
        LiveRoomControllerStore liveRoomControllerStoreF3 = f();
        if (liveRoomControllerStoreF3 != null) {
            d72.y.f208552a.i(liveRoomControllerStoreF3, new d72.k(liveRoomControllerStoreF3));
        }
        ((ArrayList) this.f424162a).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(int r13, long r14) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.k1.m(int, long):void");
    }

    public final void n(tb2.e eVar) {
        StringBuilder sb6 = new StringBuilder("set curLiveContext:");
        sb6.append(eVar != null ? eVar.hashCode() : 0);
        sb6.append(',');
        sb6.append(i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        this.f424164c = eVar;
    }

    public final void o(tb2.e buContext, ak2.a config) {
        String str;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(config, "config");
        n(buContext);
        ak2.a aVar = this.f424165d;
        aVar.getClass();
        aVar.f4084a = config.f4084a;
        aVar.f4085b = config.f4085b;
        if (aVar.f4085b) {
            ak2.g gVar = (ak2.g) ((dk2.e) d05.u.f207372a.e(f5.class).a(dk2.e.class)).f212109e.get(Long.valueOf(((dk2.j) buContext.a(dk2.j.class)).B3()));
            Integer numValueOf = gVar != null ? Integer.valueOf(gVar.f4097a) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                str = "change offset:" + ((dk2.j) buContext.a(dk2.j.class)).f212128q + " to " + iIntValue;
                ((dk2.j) buContext.a(dk2.j.class)).N3(iIntValue);
            } else {
                str = null;
            }
        } else {
            str = "";
        }
        if (aVar.f4084a) {
            h();
        }
        ek2.t tVar = this.f424167f;
        if (tVar != null) {
            tVar.p(this.f424164c);
        }
        h62.y yVar = (h62.y) e(h62.y.class);
        if (yVar != null) {
            c1 c1Var = (c1) ((oh5.n) this.f424171j).getValue();
            String strA3 = yVar.A3();
            StringBuilder sb6 = new StringBuilder("set SeiProcessViewCallback:");
            sb6.append(c1Var != null ? c1Var.hashCode() : 0);
            com.tencent.mm.sdk.platformtools.m2.j(strA3, sb6.toString(), null);
            yVar.f259322h = c1Var;
        }
        StringBuilder sb7 = new StringBuilder("setData:");
        tb2.e eVar = this.f424164c;
        sb7.append(eVar != null ? Long.valueOf(((dk2.j) eVar.a(dk2.j.class)).B3()) : null);
        sb7.append(" logicConfig:");
        sb7.append(aVar);
        sb7.append(' ');
        sb7.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb7.toString(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(ek2.b0 r8, xb5.o r9) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.k1.p(ek2.b0, xb5.o):void");
    }

    public final void q(ek2.b0 b0Var) {
        k4.f304092a.N2("FinderLiveReplayService", "set replayFullScreenView:" + b0Var);
        this.f424166e = b0Var;
    }

    public final void r(Intent intent) {
        final f1 f1Var = new f1(this, intent);
        if (((dz0.d2) ((pa) bv4.n0.c(pa.class))).mc()) {
            x3.i(new Runnable(f1Var) { // from class: xj2.b1

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f424103d;

                {
                    kotlin.jvm.internal.o.g(f1Var, "function");
                    this.f424103d = f1Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f424103d.invoke();
                }
            }, 200L);
        } else {
            f1Var.invoke();
        }
    }

    public final void s(m2 proxy) {
        kotlin.jvm.internal.o.g(proxy, "proxy");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "unregisterSeiProcessViewCallbackProxy:" + proxy.hashCode(), null);
        this.f424173l.remove(proxy);
    }
}
