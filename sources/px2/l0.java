package px2;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.appbrand.service.p5;
import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

@cv4.b(dependencies = {mx2.j.class})
/* loaded from: classes6.dex */
public final class l0 extends bv4.w implements mx2.i, ht4.o0 {

    /* renamed from: e */
    public static HandOff f331753e;

    /* renamed from: f */
    public static HandOff f331754f;

    /* renamed from: i */
    public static final l f331757i;

    /* renamed from: m */
    public static GetOnLineInfoInfoResult f331758m;

    /* renamed from: n */
    public static boolean f331759n;

    /* renamed from: o */
    public static boolean f331760o;

    /* renamed from: p */
    public static final j2 f331761p;

    /* renamed from: q */
    public static final k f331762q;

    /* renamed from: d */
    public static final l0 f331752d = new l0();

    /* renamed from: g */
    public static final ConcurrentHashMap f331755g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final t0.b f331756h = new t0.b();

    static {
        Looper looperA = rg0.j1.e().a();
        kotlin.jvm.internal.o.f(looperA, "getLooper(...)");
        f331757i = new l(looperA);
        GetOnLineInfoInfoResult getOnLineInfoInfoResult = new GetOnLineInfoInfoResult();
        qx2.g.f340871a.a(getOnLineInfoInfoResult);
        f331758m = getOnLineInfoInfoResult;
        f331759n = true;
        Looper looperA2 = rg0.j1.e().a();
        kotlin.jvm.internal.o.f(looperA2, "getLooper(...)");
        f331761p = new j2(looperA2);
        Looper looperA3 = rg0.j1.e().a();
        kotlin.jvm.internal.o.f(looperA3, "getLooper(...)");
        f331762q = new k(looperA3);
    }

    public static final boolean aa(l0 l0Var) {
        l0Var.getClass();
        Iterator it = ((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).da()).iterator();
        while (it.hasNext()) {
            int i16 = ((p5) it.next()).f83563c;
            if (i16 == 38 || i16 == 37 || i16 == 43 || i16 == 39 || i16 == 15 || i16 == 14) {
                return true;
            }
        }
        return false;
    }

    public static final boolean da(l0 l0Var, HandOff handOff) {
        l0Var.getClass();
        if ((handOff instanceof HandOffURL) && handOff.getHandOffType() == 2) {
            if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(((HandOffURL) handOff).getUrl())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.handoff.model.HandOff ga(com.tencent.mm.plugin.ball.model.BallInfo r17) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: px2.l0.ga(com.tencent.mm.plugin.ball.model.BallInfo):com.tencent.mm.plugin.handoff.model.HandOff");
    }

    @Override // mx2.i
    public boolean B1(BallInfo ballInfo, boolean z16) {
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        return false;
    }

    @Override // mx2.i
    public void B9(HandOff handOff) {
        f331753e = handOff != null ? handOff.copy() : null;
    }

    @Override // mx2.i
    public void D9(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new x(handOff));
    }

    @Override // mx2.i
    public void F5(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new i0(handOff));
    }

    @Override // mx2.i
    public void Ga(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new c0(handOff));
    }

    @Override // mx2.i
    public void J6(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new z(handOff));
    }

    @Override // mx2.i
    public void O7(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        sa(new s(key));
    }

    @Override // mx2.i
    public boolean P9(String id6, long j16) {
        kotlin.jvm.internal.o.g(id6, "id");
        oh5.l lVar = (oh5.l) f331756h.getOrDefault(id6, null);
        if (lVar == null) {
            m2.s("HandOffService", "error in file uploading, handoff with id [" + id6 + "] lost!", null);
            return false;
        }
        HandOff handOff = (HandOff) lVar.f319907d;
        j2 j2Var = f331761p;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(handOff, "handOff");
        j2Var.h(7, ph5.b0.c(handOff));
        return true;
    }

    @Override // mx2.i
    public void Pd(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new b0(handOff));
    }

    @Override // mx2.i
    public HandOff Rf(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        HandOff handOff = (HandOff) f331755g.get(key);
        if (handOff != null) {
            return handOff.copy();
        }
        return null;
    }

    @Override // mx2.i
    public void Ue(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        sa(new n(multiTaskInfo));
    }

    @Override // mx2.i
    public void X5() {
        l lVar = f331757i;
        lVar.removeMessages(1);
        lVar.sendEmptyMessageDelayed(1, 10000L);
    }

    @Override // mx2.i
    public void af(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        t0.b bVar = f331756h;
        oh5.l lVar = (oh5.l) bVar.getOrDefault(id6, null);
        if (lVar != null) {
            ((com.tencent.mm.pluginsdk.model.app.d) lVar.f319908e).field_status = 105L;
            bVar.remove(id6);
        } else {
            m2.e("HandOffService", "error in cancel file upload, handoff with md5 [" + id6 + "] lost!", null);
        }
    }

    @Override // mx2.i
    public void ba(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        sa(new j0(multiTaskInfo));
    }

    @Override // mx2.i
    public void be(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new d0(handOff));
    }

    @Override // mx2.i
    public void cc(List multiTaskInfoList) {
        kotlin.jvm.internal.o.g(multiTaskInfoList, "multiTaskInfoList");
        sa(new g0(multiTaskInfoList));
    }

    @Override // mx2.i
    public boolean e8(String id6, com.tencent.mm.pluginsdk.model.app.d info) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(info, "info");
        Iterator it = f331755g.entrySet().iterator();
        while (it.hasNext()) {
            HandOff handOff = (HandOff) ((Map.Entry) it.next()).getValue();
            if ((handOff instanceof HandOffFile) && kotlin.jvm.internal.o.b(handOff.getId(), id6)) {
                f331756h.put(id6, new oh5.l(handOff, info));
                return true;
            }
        }
        return false;
    }

    @Override // mx2.i
    public void ea(String message) {
        kotlin.jvm.internal.o.g(message, "message");
        sa(new e0(message));
    }

    @Override // mx2.i
    public void ed(BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        HandOff handOffGa = ga(ballInfo);
        if (handOffGa != null) {
            f331752d.fa(handOffGa);
        }
    }

    public void fa(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new m(handOff, this));
    }

    @Override // mx2.i
    public void gh(String id6, String arg) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(arg, "arg");
        t0.b bVar = f331756h;
        oh5.l lVar = (oh5.l) bVar.getOrDefault(id6, null);
        j2 j2Var = f331761p;
        if (lVar != null) {
            HandOff handOff = (HandOff) lVar.f319907d;
            j2Var.getClass();
            kotlin.jvm.internal.o.g(handOff, "handOff");
            j2Var.h(8, ph5.b0.c(handOff));
            bVar.remove(id6);
            return;
        }
        Pattern patternCompile = Pattern.compile("opcode=\"\\d+\"");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(arg).replaceAll("opcode=\"8\"");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("seq=\"\\d+\"");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("seq=\"<![CSEQ]>\"");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        j2Var.getClass();
        j2Var.f331732e.add(strReplaceAll2);
        j2Var.f();
        m2.s("HandOffService", "error in file upload fail, handoff with id [" + id6 + "] lost!", null);
    }

    @Override // mx2.i
    public void hf(String id6, String cdnURL, String aesKey) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(cdnURL, "cdnURL");
        kotlin.jvm.internal.o.g(aesKey, "aesKey");
        t0.b bVar = f331756h;
        oh5.l lVar = (oh5.l) bVar.getOrDefault(id6, null);
        if (lVar == null) {
            m2.e("HandOffService", "error in file upload success, handoff with id [" + id6 + "] lost!", null);
            return;
        }
        Object obj = lVar.f319907d;
        HandOffFile handOffFile = (HandOffFile) obj;
        handOffFile.setCdnURL(cdnURL);
        handOffFile.setAesKey(aesKey);
        HandOff handOff = (HandOff) obj;
        j2 j2Var = f331761p;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(handOff, "handOff");
        j2Var.h(3, ph5.b0.c(handOff));
        bVar.remove(id6);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    @Override // mx2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ih(com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "onlineInfo"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "notifyUserStatusChange: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HandOffService"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult r0 = px2.l0.f331758m
            boolean r0 = kotlin.jvm.internal.o.b(r0, r7)
            if (r0 != 0) goto L4b
            px2.l0.f331758m = r7
            qx2.g r0 = qx2.g.f340871a
            int r0 = r7.f72930d
            com.tencent.mm.sdk.platformtools.r4 r3 = qx2.g.f340872b
            java.lang.String r4 = "icon_type"
            r3.x(r4, r0)
            java.lang.String r0 = "client_version"
            int r4 = r7.f72931e
            r3.x(r0, r4)
            java.lang.String r0 = "is_wx_online"
            boolean r4 = r7.f72932f
            r3.C(r0, r4)
            java.lang.String r0 = "CAN_XWECHAT_SEND_OPEN_REQUEST"
            boolean r4 = r7.f72933g
            r3.C(r0, r4)
            java.lang.String r0 = "CAN_SEND_OPEN_REQUEST"
            boolean r7 = r7.f72934h
            r3.C(r0, r7)
        L4b:
            boolean r7 = px2.l0.f331760o
            if (r7 == 0) goto Lc2
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r0 = "com.tencent.QQBrowser.action.sdk.document.receiver"
            r7.<init>(r0)
            java.lang.String r0 = "com.tencent.mtt"
            r7.setPackage(r0)
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lac
            r0.<init>()     // Catch: java.lang.Exception -> Lac
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lac
            r3.<init>()     // Catch: java.lang.Exception -> Lac
            java.lang.String r4 = "id"
            r5 = 3
            r3.put(r4, r5)     // Catch: java.lang.Exception -> Lac
            com.tencent.mm.plugin.handoff.model.HandOff r4 = px2.l0.f331754f     // Catch: java.lang.Exception -> Lac
            boolean r5 = r4 instanceof com.tencent.mm.plugin.handoff.model.HandOffFile     // Catch: java.lang.Exception -> Lac
            if (r5 == 0) goto L74
            com.tencent.mm.plugin.handoff.model.HandOffFile r4 = (com.tencent.mm.plugin.handoff.model.HandOffFile) r4     // Catch: java.lang.Exception -> Lac
            goto L75
        L74:
            r4 = r2
        L75:
            if (r4 == 0) goto L7b
            java.lang.String r2 = r4.getFullPath()     // Catch: java.lang.Exception -> Lac
        L7b:
            java.lang.String r2 = com.tencent.mm.vfs.w6.o(r2)     // Catch: java.lang.Exception -> Lac
            boolean r4 = r6.of()     // Catch: java.lang.Exception -> Lac
            if (r4 == 0) goto L94
            nx2.d r4 = com.tencent.mm.plugin.handoff.model.HandOffFile.Companion     // Catch: java.lang.Exception -> Lac
            r4.getClass()     // Catch: java.lang.Exception -> Lac
            nx2.a r4 = com.tencent.mm.plugin.handoff.model.AbsHandOffFile.Companion     // Catch: java.lang.Exception -> Lac
            boolean r2 = r4.a(r2)     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L94
            r2 = 1
            goto L95
        L94:
            r2 = 0
        L95:
            java.lang.String r4 = "isShow"
            r3.put(r4, r2)     // Catch: java.lang.Exception -> Lac
            r0.put(r3)     // Catch: java.lang.Exception -> Lac
            java.lang.String r2 = "menuItems"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lac
            r7.putExtra(r2, r0)     // Catch: java.lang.Exception -> Lac
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> Lac
            r0.sendBroadcast(r7)     // Catch: java.lang.Exception -> Lac
            goto Lc2
        Lac:
            r7 = move-exception
            java.lang.Class r0 = r7.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r7 = r7.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r7}
            java.lang.String r0 = "UpdateQbMenuIfNeed() Exception:%s %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r7)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: px2.l0.ih(com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult):void");
    }

    @Override // mx2.i
    public HandOff j1() {
        return f331753e;
    }

    @Override // mx2.i
    public void j8(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new y(handOff));
    }

    @Override // mx2.i
    public HandOff ka(String id6) {
        Object next;
        kotlin.jvm.internal.o.g(id6, "id");
        Collection collectionValues = f331755g.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((HandOff) next).getId(), id6)) {
                break;
            }
        }
        return (HandOff) next;
    }

    public void ma(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new u(handOff));
    }

    @Override // mx2.i
    public void n6(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(a0.f331703d);
    }

    @Override // mx2.i
    public void o8(List ballInfoList) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
    }

    @Override // mx2.i
    public boolean of() {
        return ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).ga();
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x009b  */
    @Override // ht4.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNotifyChange(java.lang.String r8, ht4.u0 r9) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.Class<zz.w> r0 = zz.w.class
            bv4.m r0 = bv4.n0.c(r0)
            zz.w r0 = (zz.w) r0
            long r1 = java.lang.Long.parseLong(r8)
            yz.u r0 = (yz.u) r0
            r0.getClass()
            java.lang.Class<vz1.g4> r8 = vz1.g4.class
            bv4.m r8 = bv4.n0.c(r8)
            vz1.g4 r8 = (vz1.g4) r8
            com.tencent.mm.plugin.fav.o r8 = (com.tencent.mm.plugin.fav.o) r8
            vz1.r3 r8 = r8.Ta()
            vz1.d2 r8 = r8.v(r1)
            if (r8 == 0) goto Lc8
            int r0 = r8.field_type
            r1 = 8
            if (r0 != r1) goto Lc8
            int r9 = r9.f264843b
            r0 = 3
            if (r9 != r0) goto Lc8
            wq4.tl0 r9 = r8.field_favProto
            java.util.LinkedList r9 = r9.f410838f
            java.lang.String r0 = "dataList"
            kotlin.jvm.internal.o.f(r9, r0)
            java.lang.Object r9 = ph5.n0.X(r9)
            wq4.zk0 r9 = (wq4.zk0) r9
            if (r9 == 0) goto Lc8
            java.lang.String r0 = r9.f416107s
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5a
            int r0 = r0.length()
            if (r0 != 0) goto L58
            goto L5a
        L58:
            r0 = r1
            goto L5b
        L5a:
            r0 = r2
        L5b:
            if (r0 != 0) goto Lc8
            java.lang.String r0 = r9.M
            java.util.concurrent.ConcurrentHashMap r3 = px2.l0.f331755g
            java.util.Collection r3 = r3.values()
            java.lang.String r4 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L70:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L9f
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.tencent.mm.plugin.handoff.model.HandOff r5 = (com.tencent.mm.plugin.handoff.model.HandOff) r5
            boolean r6 = r5 instanceof com.tencent.mm.plugin.handoff.model.HandOffFile
            if (r6 == 0) goto L9b
            com.tencent.mm.plugin.handoff.model.HandOffFile r5 = (com.tencent.mm.plugin.handoff.model.HandOffFile) r5
            java.lang.String r6 = r5.getMd5()
            boolean r6 = kotlin.jvm.internal.o.b(r6, r0)
            if (r6 == 0) goto L9b
            java.lang.String r5 = r5.getSvrId()
            java.lang.String r6 = "-1"
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 == 0) goto L9b
            r5 = r2
            goto L9c
        L9b:
            r5 = r1
        L9c:
            if (r5 == 0) goto L70
            goto La0
        L9f:
            r4 = 0
        La0:
            com.tencent.mm.plugin.handoff.model.HandOff r4 = (com.tencent.mm.plugin.handoff.model.HandOff) r4
            if (r4 == 0) goto Lc8
            com.tencent.mm.plugin.handoff.model.HandOffFile r4 = (com.tencent.mm.plugin.handoff.model.HandOffFile) r4
            java.lang.String r0 = r9.f416107s
            java.lang.String r1 = "getCdnDataUrl(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r4.setCdnURL(r0)
            java.lang.String r9 = r9.f416111u
            java.lang.String r0 = "getCdnDataKey(...)"
            kotlin.jvm.internal.o.f(r9, r0)
            r4.setAesKey(r9)
            int r8 = r8.field_id
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r4.setSvrId(r8)
            px2.l0 r8 = px2.l0.f331752d
            r8.ma(r4)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: px2.l0.onNotifyChange(java.lang.String, ht4.u0):void");
    }

    @Override // mx2.i
    public void qb(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        sa(new k0(handOff));
    }

    @Override // mx2.i
    public void s9(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        sa(new f0(key));
    }

    public final void sa(final di5.a aVar) {
        Thread threadCurrentThread = Thread.currentThread();
        l lVar = f331757i;
        if (kotlin.jvm.internal.o.b(threadCurrentThread, lVar.getLooper().getThread())) {
            aVar.invoke();
        } else {
            lVar.post(new Runnable(aVar) { // from class: px2.h0

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f331723d;

                {
                    kotlin.jvm.internal.o.g(aVar, "function");
                    this.f331723d = aVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f331723d.invoke();
                }
            });
        }
    }

    @Override // mx2.i
    public void x6(String id6, String appId, int i16, String mediaId) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        t0.b bVar = f331756h;
        oh5.l lVar = (oh5.l) bVar.getOrDefault(id6, null);
        if (lVar == null) {
            m2.e("HandOffService", "error in file upload success, handoff with md5 [" + id6 + "] lost!", null);
            return;
        }
        Object obj = lVar.f319907d;
        HandOffFile handOffFile = (HandOffFile) obj;
        handOffFile.setAppId(appId);
        handOffFile.setSdkVersion(i16);
        handOffFile.setMediaId(mediaId);
        HandOff handOff = (HandOff) obj;
        j2 j2Var = f331761p;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(handOff, "handOff");
        j2Var.h(3, ph5.b0.c(handOff));
        bVar.remove(id6);
    }

    @Override // mx2.i
    public void x7() {
        sa(r.f331774d);
    }
}
