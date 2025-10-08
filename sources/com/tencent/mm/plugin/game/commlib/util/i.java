package com.tencent.mm.plugin.game.commlib.util;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class i {

    /* renamed from: a */
    public static volatile q3 f131004a;

    /* renamed from: b */
    public static final Object f131005b = new Object();

    /* renamed from: c */
    public static final Set f131006c = new HashSet();

    /* renamed from: d */
    public static final r4 f131007d = r4.H("activityExistNum");

    public static void a(Object obj) {
        g.f130999b.c();
        String[] strArrSplit = obj.getClass().getName().split("\\.");
        if (strArrSplit.length > 0) {
            m2.j("MicroMsg.GameCommLibUtil", "gamelog.activity, %s, onCreate", strArrSplit[strArrSplit.length - 1]);
        }
        r4 r4Var = f131007d;
        r4Var.putInt("existNum", r4Var.getInt("existNum", 0) + 1);
        Bundle bundle = new Bundle();
        bundle.putInt("action_id", 1);
        bundle.putString("action_param", obj.getClass().getName());
        d0.d(z9.f182649a, bundle, h.class, null);
    }

    public static Bundle b() {
        Bundle bundle = new Bundle();
        e eVar = g.f130999b;
        eVar.a();
        eVar.getClass();
        bundle.putString("session_id", (String) g.f131000c.b(eVar, e.f130997a[0]));
        eVar.a();
        bundle.putLong("client_timestamp", eVar.b());
        return bundle;
    }

    public static q3 c() {
        if (f131004a == null) {
            synchronized (f131005b) {
                if (f131004a == null) {
                    f131004a = new q3("GameCommLib#WorkThread");
                    f65.i.c("GameCommLib#WorkThread", new ss4.g("GameCommLib#WorkThread"));
                }
            }
        }
        return f131004a;
    }

    public static boolean d(Context context, String str) {
        return ((HashSet) f131006c).contains(str);
    }

    public static String e() {
        e eVar = g.f130999b;
        eVar.getClass();
        String str = ((System.currentTimeMillis() - eVar.b()) > 300000L ? 1 : ((System.currentTimeMillis() - eVar.b()) == 300000L ? 0 : -1)) > 0 && f131007d.getInt("existNum", 0) == 0 ? "" : (String) g.f131000c.b(eVar, e.f130997a[0]);
        m2.j("MicroMsg.GameCommLibUtil", "gamelog.report, reportDownload, querySessionId sessionId = %s", str);
        return str;
    }

    public static void f(Object obj) {
        g.f130999b.c();
        String[] strArrSplit = obj.getClass().getName().split("\\.");
        if (strArrSplit.length > 0) {
            m2.j("MicroMsg.GameCommLibUtil", "gamelog.activity, %s, onDestroy", strArrSplit[strArrSplit.length - 1]);
        }
        f131007d.putInt("existNum", r1.getInt("existNum", 0) - 1);
        Bundle bundle = new Bundle();
        bundle.putInt("action_id", 2);
        bundle.putString("action_param", obj.getClass().getName());
        d0.d(z9.f182649a, bundle, h.class, null);
    }
}
