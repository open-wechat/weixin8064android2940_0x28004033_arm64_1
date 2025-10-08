package ex1;

import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a */
    public static PBool f224458a;

    /* renamed from: b */
    public static PBool f224459b;

    /* renamed from: c */
    public static PBool f224460c;

    /* renamed from: d */
    public static PBool f224461d;

    /* renamed from: e */
    public static PBool f224462e;

    /* renamed from: f */
    public static PBool f224463f;

    /* renamed from: g */
    public static PInt f224464g;

    /* renamed from: h */
    public static final ConcurrentHashMap f224465h = new ConcurrentHashMap();

    /* renamed from: i */
    public static String f224466i = null;

    /* renamed from: j */
    public static final List f224467j = new ArrayList();

    /* renamed from: k */
    public static boolean f224468k = false;

    /* renamed from: l */
    public static boolean f224469l = false;

    /* renamed from: m */
    public static int f224470m = 0;

    /* renamed from: n */
    public static String f224471n = "";

    /* renamed from: o */
    public static String f224472o = "";

    /* renamed from: p */
    public static boolean f224473p = false;

    public static boolean a() {
        if (f224463f == null) {
            String strC = sy1.c.b().c(d0.clicfg_hellhound_usingasyncevent, "1", false);
            PBool pBool = new PBool();
            f224463f = pBool;
            pBool.value = x8.O(strC, 0) > 0;
        }
        if (!f224463f.value) {
            m2.j("HABBYGE-MALI.HellhoundConfig", "HellhoundConfig, fetchAsyncEventSwitch: [false]", null);
        }
        return f224463f.value;
    }

    public static boolean b() {
        if (f224462e == null) {
            String strC = sy1.c.b().c(d0.clicfg_hellhound_finder_switch, "1", false);
            PBool pBool = new PBool();
            f224462e = pBool;
            pBool.value = x8.O(strC, 0) > 0;
        }
        if (!f224462e.value) {
            m2.j("HABBYGE-MALI.HellhoundConfig", "HellhoundConfig, fetchFinderSwitch: [false]", null);
        }
        return f224462e.value;
    }

    public static boolean c() {
        if (f224459b == null) {
            String strC = sy1.c.b().c(d0.clicfg_hellhound_frontback_switch, "1", false);
            PBool pBool = new PBool();
            f224459b = pBool;
            pBool.value = x8.O(strC, 0) > 0;
        }
        if (!f224459b.value) {
            m2.j("HABBYGE-MALI.HellhoundConfig", "HellhoundConfig, frontbackSwitch: [false]", null);
        }
        return f224459b.value;
    }

    public static boolean d() {
        if (f224458a == null) {
            String strC = sy1.c.b().c(d0.clicfg_hellhound_switch, "1", false);
            PBool pBool = new PBool();
            f224458a = pBool;
            pBool.value = x8.O(strC, 0) > 0;
        }
        if (!f224458a.value) {
            m2.j("HABBYGE-MALI.HellhoundConfig", "HellhoundConfig, hellhoundSwitch: [false]", null);
        }
        return f224458a.value;
    }

    public static boolean e() {
        if (f224460c == null) {
            String strC = sy1.c.b().c(d0.clicfg_hellhound_frontback_switch, "1", false);
            PBool pBool = new PBool();
            f224460c = pBool;
            pBool.value = x8.O(strC, 0) > 0;
        }
        if (!f224460c.value) {
            m2.j("HABBYGE-MALI.HellhoundConfig", "HellhoundConfig, sessionSwitch: [false]", null);
        }
        return f224460c.value;
    }

    public static void f(String str) {
        m2.j("HABBYGE-MALI.HellhoundConfig", "FinderLiveCommentScene set " + str, null);
        if (str == null) {
            str = "";
        }
        f224471n = str;
    }
}
