package vz2;

import android.content.Intent;
import b45.u5;
import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import p53.s1;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a */
    public static int f387512a;

    /* renamed from: b */
    public static final HashMap f387513b = new HashMap();

    /* renamed from: c */
    public static int f387514c = 0;

    /* renamed from: d */
    public static final HashMap f387515d = new HashMap();

    /* renamed from: e */
    public static int f387516e = 0;

    /* renamed from: f */
    public static final HashMap f387517f = new HashMap();

    /* renamed from: g */
    public static int f387518g = 0;

    /* renamed from: h */
    public static final HashMap f387519h = new HashMap();

    /* renamed from: i */
    public static int f387520i = 0;

    /* renamed from: j */
    public static final HashMap f387521j = new HashMap();

    /* renamed from: k */
    public static int f387522k = 0;

    /* renamed from: l */
    public static final HashMap f387523l = new HashMap();

    /* renamed from: m */
    public static int f387524m = 0;

    /* renamed from: n */
    public static final HashMap f387525n = new HashMap();

    /* renamed from: o */
    public static int f387526o = 0;

    /* renamed from: p */
    public static final HashMap f387527p = new HashMap();

    /* renamed from: q */
    public static int f387528q = 0;

    /* renamed from: r */
    public static final HashMap f387529r = new HashMap();

    /* renamed from: s */
    public static int f387530s = 0;

    /* renamed from: t */
    public static final HashMap f387531t = new HashMap();

    /* renamed from: u */
    public static int f387532u = 0;

    /* renamed from: v */
    public static final HashMap f387533v = new HashMap();

    /* renamed from: w */
    public static int f387534w = 0;

    /* renamed from: x */
    public static final HashMap f387535x = new HashMap();

    /* renamed from: y */
    public static int f387536y = 0;

    /* renamed from: z */
    public static final HashMap f387537z = new HashMap();
    public static int A = 0;
    public static final HashMap B = new HashMap();
    public static int C = 0;
    public static final HashMap D = new HashMap();
    public static int E = 0;
    public static final HashMap F = new HashMap();
    public static int G = 0;
    public static final HashMap H = new HashMap();
    public static int I = 0;

    /* renamed from: J */
    public static final HashMap f387511J = new HashMap();
    public static int K = 0;
    public static final HashMap L = new HashMap();
    public static int M = 0;
    public static final HashMap N = new HashMap();

    public static int a(p pVar) {
        int i16 = f387512a + 1;
        f387512a = i16;
        f387513b.put(Integer.valueOf(i16), pVar);
        return f387512a;
    }

    public static void b(int i16, boolean z16) {
        HashMap map = f387521j;
        p pVar = (p) map.get(Integer.valueOf(i16));
        if (pVar == null) {
            return;
        }
        pVar.p(z16);
        map.remove(Integer.valueOf(i16));
    }

    public static void c(int i16, boolean z16) {
        HashMap map = f387523l;
        p pVar = (p) map.get(Integer.valueOf(i16));
        if (pVar == null) {
            return;
        }
        pVar.q(z16);
        map.remove(Integer.valueOf(i16));
    }

    public static void d(int i16, int i17, int i18, Intent intent) {
        HashMap map = f387513b;
        p pVar = (p) map.get(Integer.valueOf(i16));
        if (pVar == null) {
            return;
        }
        if (i18 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            if (!x8.K0(stringExtra) && !x8.K0(stringExtra2)) {
                ((u5) s1.a()).ma(stringExtra2, stringExtra);
            }
            ((PluginMessengerFoundation) n0.c(PluginMessengerFoundation.class)).da().g(stringExtra);
        }
        pVar.v(i17, i18, intent);
        map.remove(Integer.valueOf(i16));
    }

    public static void e(int i16, int i17, int i18, Intent intent) {
        HashMap map = F;
        p pVar = (p) map.get(Integer.valueOf(i16));
        if (pVar == null) {
            return;
        }
        pVar.w(i17, i18, intent);
        map.remove(Integer.valueOf(i16));
    }
}
