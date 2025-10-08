package com.tencent.mm.plugin.ball.service;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j4 implements zh1.b0 {

    /* renamed from: d */
    public static List f87751d = new Vector();

    /* renamed from: e */
    public static int f87752e = 0;

    /* renamed from: f */
    public static int f87753f;

    /* renamed from: g */
    public static int f87754g;

    /* renamed from: h */
    public static boolean f87755h;

    /* renamed from: i */
    public static int f87756i;

    /* renamed from: m */
    public static int f87757m;

    /* renamed from: n */
    public static int f87758n;

    /* renamed from: o */
    public static boolean f87759o;

    /* renamed from: p */
    public static int f87760p;

    /* renamed from: q */
    public static j4 f87761q;

    /* renamed from: r */
    public static final ConcurrentHashMap f87762r;

    /* renamed from: s */
    public static final ConcurrentHashMap f87763s;

    /* renamed from: t */
    public static Boolean f87764t;

    /* renamed from: u */
    public static Boolean f87765u;

    /* renamed from: v */
    public static String f87766v;

    static {
        int i16 = ji1.c0.f280170v;
        f87753f = i16;
        f87754g = 0;
        f87755h = false;
        f87756i = 0;
        f87757m = i16;
        f87758n = -1;
        f87759o = false;
        f87760p = 1;
        f87762r = new ConcurrentHashMap();
        f87763s = new ConcurrentHashMap();
        f87764t = null;
        f87765u = null;
        f87766v = null;
    }

    public j4() {
        String strS;
        BallInfo ballInfoC;
        BallInfo ballInfo = null;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallStorage", "initFloatBallStorage account not ready", null);
            return;
        }
        synchronized (this) {
            try {
                String[] strArrB = com.tencent.mm.sdk.platformtools.r4.H(d()).b();
                int length = strArrB != null ? strArrB.length : 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "printExistedKeyValues, size:%s", Integer.valueOf(length));
                for (int i16 = 0; i16 < length; i16++) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "printExistedKeyValues, key:%s", strArrB[i16]);
                }
                f87752e = com.tencent.mm.sdk.platformtools.r4.H(d()).n("pos_x", 0);
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(d());
                int i17 = ji1.c0.f280170v;
                f87753f = r4VarH.n("pos_y", i17);
                com.tencent.mm.sdk.platformtools.r4.H(d()).n("anim_pos_x", f87752e);
                com.tencent.mm.sdk.platformtools.r4.H(d()).n("anim_pos_y", f87753f);
                if (com.tencent.mm.sdk.platformtools.r4.H(d()).contains("dock_left")) {
                    f87755h = com.tencent.mm.sdk.platformtools.r4.H(d()).i("dock_left", false);
                } else {
                    f87755h = f87752e < is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a) / 2;
                }
                f87754g = com.tencent.mm.sdk.platformtools.r4.H(d()).n("collapse_state", 0);
                com.tencent.mm.sdk.platformtools.r4.H(d()).n("ball_width", 0);
                com.tencent.mm.sdk.platformtools.r4.H(d()).n("ball_height", 0);
                f87756i = com.tencent.mm.sdk.platformtools.r4.H(d()).n("content_pos_x", 0);
                f87757m = com.tencent.mm.sdk.platformtools.r4.H(d()).n("content_pos_y", i17);
                f87760p = com.tencent.mm.sdk.platformtools.r4.H(d()).n("content_collapse_state", 0);
                f87759o = com.tencent.mm.sdk.platformtools.r4.H(d()).i("content_dock_left", false);
                f87758n = com.tencent.mm.sdk.platformtools.r4.H(d()).n("content_percent_y", -1);
                strS = com.tencent.mm.sdk.platformtools.r4.H(d()).s("balls");
            } catch (Throwable th6) {
                f87752e = 0;
                f87753f = ji1.c0.f280170v;
                f87755h = false;
                f87751d = new Vector();
                f87754g = 0;
                f87756i = f87752e;
                f87757m = f87753f;
                f87759o = true;
                f87760p = 1;
                f87758n = -1;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallStorage", th6, "load fail, error:%s", th6);
            }
            if (x8.K0(strS)) {
                f87751d = new Vector();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "load, ballPosition:[%s, %s], ballInfoList is empty", Integer.valueOf(f87752e), Integer.valueOf(f87753f));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "load, savedBalls:%s, isTeenMode: %s, collapseState: %d, sBallDockLeft: %s, sContentBallDockLeft: %s", strS, Boolean.valueOf(((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).isTeenMode()), Integer.valueOf(f87754g), Boolean.valueOf(f87755h), Boolean.valueOf(f87759o));
                try {
                    f87751d = new Vector();
                    JSONArray jSONArray = new JSONArray(strS);
                    if (jSONArray.length() > 0) {
                        for (int i18 = 0; i18 < jSONArray.length(); i18++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i18);
                            if (jSONObjectOptJSONObject != null && (ballInfoC = BallInfo.c(jSONObjectOptJSONObject)) != null) {
                                if (ballInfoC.I) {
                                    Bundle bundle = ballInfoC.G;
                                    if (!(bundle == null ? false : bundle.getBoolean("key_state_float_ball_need_persist")) || !s.E0().U()) {
                                        j(ballInfoC);
                                    } else if (!ballInfoC.f87633J) {
                                        ballInfoC.f87642o.f87657d = false;
                                        f87751d.add(ballInfoC);
                                    }
                                } else if (!ji1.w.q(ballInfoC)) {
                                    ballInfoC.f87633J = false;
                                    ballInfoC.H = 0;
                                    f87751d.add(ballInfoC);
                                } else if (!ballInfoC.f87633J) {
                                    f87751d.add(ballInfoC);
                                }
                                if (ballInfoC.f87634d == 20) {
                                    ballInfo = ballInfoC;
                                }
                            }
                        }
                    }
                    boolean zIsEmpty = f87751d.isEmpty();
                    if (ballInfo != null && ballInfo.f87634d == 20) {
                        ((rd5.t0) rd5.t0.f344539d).a(new k4(this, ballInfo, zIsEmpty));
                    }
                    b();
                    String strC = "float_ball_permission";
                    if (rg0.j1.a()) {
                        strC = c("float_ball_permission");
                    }
                    com.tencent.mm.sdk.platformtools.r4.H(strC).clear();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "load, ballPosition:[%s, %s], ballInfoList:%s", Integer.valueOf(f87752e), Integer.valueOf(f87753f), f87751d);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallStorage", e16, "load fail, exception:%s", e16);
                }
            }
        }
        if (bv4.n0.c(mx2.i.class) != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).o8(f87751d);
        }
    }

    public static j4 f() {
        if (f87761q == null) {
            synchronized (j4.class) {
                if (f87761q == null) {
                    f87761q = new j4();
                }
            }
        }
        return f87761q;
    }

    @Override // zh1.b0
    public void D(List list, BallInfo ballInfo) {
        f87751d = list;
        synchronized (this) {
            JSONArray jSONArray = new JSONArray();
            try {
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallStorage", e16, "saveBallInfoList fail, exception:%s", e16);
            }
            if (ji1.w.a(f87751d)) {
                int i16 = 0;
                for (int i17 = 0; i17 < f87751d.size(); i17++) {
                    BallInfo ballInfo2 = (BallInfo) f87751d.get(i17);
                    JSONObject jSONObjectA = BallInfo.a(ballInfo2);
                    if (jSONObjectA != null) {
                        int i18 = i16 + 1;
                        jSONArray.put(i16, jSONObjectA);
                        k(ballInfo2, jSONObjectA);
                        i16 = i18;
                    }
                }
                String string = jSONArray.toString();
                com.tencent.mm.sdk.platformtools.r4.H(d()).A("balls", string);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "saveBallInfoList, savedBalls:%s", string);
                com.tencent.mm.sdk.platformtools.r4.H(d()).x("ActiveCount", ji1.w.l(f87751d));
            } else {
                String string2 = jSONArray.toString();
                com.tencent.mm.sdk.platformtools.r4.H(d()).A("balls", string2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "saveBallInfoList, savedBalls:%s", string2);
                com.tencent.mm.sdk.platformtools.r4.H(d()).x("ActiveCount", ji1.w.l(f87751d));
            }
        }
    }

    public final void a(boolean z16) {
        if (i()) {
            return;
        }
        if (f87765u == null) {
            Boolean boolValueOf = Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H(h()).i("content_menu_all_not_show", false));
            f87765u = boolValueOf;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "checkBallMenuDataInit, sContentMenuNewAllNotShow: %s", boolValueOf);
        }
        if (f87764t == null || z16) {
            Boolean boolValueOf2 = Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H(h()).i("content_menu_clicked", false));
            f87764t = boolValueOf2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "checkBallMenuDataInit, sContentMenuClicked: %s", boolValueOf2);
        }
    }

    public final void b() {
        boolean z16;
        String[] strArrB = com.tencent.mm.sdk.platformtools.r4.H(d()).b();
        int length = strArrB != null ? strArrB.length : 0;
        for (int i16 = 0; i16 < length; i16++) {
            String key = strArrB[i16];
            if (!x8.D0(key, "pos_x") && !x8.D0(key, "pos_y") && !x8.D0(key, "balls") && !x8.D0(key, "ActiveCount") && !x8.D0(key, "dock_left") && !x8.D0(key, "req_perm_cnt") && !x8.D0(key, "content_pos_x") && !x8.D0(key, "content_pos_y") && !x8.D0(key, "content_dock_left") && !x8.D0(key, "content_collapse_state") && !x8.D0(key, "content_percent_y") && !x8.D0(key, "content_menu_clicked") && !x8.D0(key, "content_menu_all_not_show") && ((key == null || !key.startsWith("content_menu_can_show_count_")) && (key == null || !key.startsWith("content_edu_")))) {
                Iterator it = f87751d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (x8.D0(key, ((BallInfo) it.next()).e())) {
                            z16 = true;
                            break;
                        }
                    } else {
                        z16 = false;
                        break;
                    }
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "fixExistedKeyValues, key:%s", key);
                    com.tencent.mm.sdk.platformtools.r4.H(d()).remove(key);
                    g gVar = g.f87734a;
                    kotlin.jvm.internal.o.g(key, "key");
                    String strA = gVar.a(key);
                    if (w6.k(strA)) {
                        w6.h(strA);
                    }
                }
            }
        }
    }

    public final String c(String str) {
        if (!rg0.j1.a()) {
            return str;
        }
        return rg0.j1.b().j() + "#" + str;
    }

    public final String d() {
        return !rg0.j1.a() ? "float_ball_storage" : c("float_ball_storage");
    }

    public final String e(wt.c0 c0Var) {
        return "content_menu_can_show_count_" + c0Var.f416960d;
    }

    public final int g(wt.c0 c0Var) {
        ConcurrentHashMap concurrentHashMap = f87763s;
        Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(c0Var.f416960d));
        if (num != null) {
            return num.intValue();
        }
        int i16 = com.tencent.mm.sdk.platformtools.r4.H(h()).getInt(e(c0Var), 1);
        concurrentHashMap.put(Integer.valueOf(c0Var.f416960d), Integer.valueOf(i16));
        return i16;
    }

    public final String h() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return d();
        }
        if (x8.K0(f87766v)) {
            f87766v = new rj.v(rg0.m.i()).toString();
        }
        return f87766v + "#float_ball_storage";
    }

    public final boolean i() {
        Boolean bool = f87765u;
        return bool != null && bool.booleanValue();
    }

    public synchronized void j(BallInfo ballInfo) {
        if (ballInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", ">>>>>> removeBallInfo, dataKey:%s <<<<<<", ballInfo.e());
            com.tencent.mm.sdk.platformtools.r4.H(d()).remove(ballInfo.e());
        }
    }

    public synchronized void k(BallInfo ballInfo, JSONObject jSONObject) {
        if (ballInfo != null) {
            if (jSONObject != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", ">>>>>> saveBallInfo, dataKey:%s <<<<<<", ballInfo.e());
                com.tencent.mm.sdk.platformtools.r4.H(d()).A(ballInfo.e(), jSONObject.toString());
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", ">>>>>> saveBallInfo, clear value, dataKey:%s <<<<<<", ballInfo.e());
                com.tencent.mm.sdk.platformtools.r4.H(d()).A(ballInfo.e(), "");
            }
        }
    }

    public final void l(String str) {
        com.tencent.mm.ipcinvoker.extension.l.a(str, IPCVoid.f64407d, l4.class, new j4$$a());
    }
}
