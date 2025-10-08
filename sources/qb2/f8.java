package qb2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.df1;
import wq4.jp1;
import wq4.lr1;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class f8 {

    /* renamed from: a */
    public static final f8 f334356a = new f8();

    public static final void h(k4 k4Var, Intent intent, Context context) {
        int i16 = k4Var.f334545k;
        if (i16 == 1 || i16 == 0) {
            intent.setClass(context, md2.k4.f304092a.q0(context));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive$jump", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Landroid/content/Intent;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive$jump", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Landroid/content/Intent;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (i16 == 2) {
            intent.setClass(context, md2.k4.f304092a.p0(context));
            intent.addFlags(872415232);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive$jump", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Landroid/content/Intent;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive$jump", "(Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Landroid/content/Intent;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "config.secondaryDeviceFlag is not legal: " + k4Var.f334545k, null);
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            tb2.e eVar = tb2.e.f363001m;
            activity.overridePendingTransition(eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).W4() ? R.anim.p : R.anim.e0, R.anim.p);
        }
    }

    public final f8 a(di5.a aVar) {
        if (!gp.b.d() && !gp.b.a()) {
            return this;
        }
        if (aVar == null) {
            return null;
        }
        aVar.invoke();
        return null;
    }

    public final void b(Intent intent) {
        kotlinx.coroutines.q2 q2Var;
        kotlin.jvm.internal.o.g(intent, "intent");
        long longExtra = intent.getLongExtra("CURRENT_FEED_ID", 0L);
        boolean booleanExtra = intent.getBooleanExtra("LAUNCH_WITH_ANIM", false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "checkFluentEnterCountDown feedId: " + longExtra + " isLaunchWithFluentAnimate: " + booleanExtra, null);
        if (!booleanExtra || longExtra == 0) {
            return;
        }
        y72.m mVar = y72.m.f432745a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFluentSwitchManager", "startEnterLiveCountDown feedId: " + longExtra, null);
        HashMap map = y72.m.f432746b;
        if (map.get(Long.valueOf(longExtra)) != null && (q2Var = (kotlinx.coroutines.q2) map.get(Long.valueOf(longExtra))) != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        map.put(Long.valueOf(longExtra), kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new y72.l(longExtra, null), 3, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r5 = this;
            java.lang.Class<ha0.e> r0 = ha0.e.class
            bv4.m r0 = bv4.n0.c(r0)
            ha0.e r0 = (ha0.e) r0
            hv4.k r0 = (hv4.k) r0
            boolean r0 = r0.da()
            r1 = 0
            if (r0 == 0) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = r5
        L14:
            r2 = 0
            if (r0 == 0) goto L4c
            boolean r3 = gp.b.d()
            if (r3 != 0) goto L23
            boolean r3 = gp.b.a()
            if (r3 == 0) goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L4c
            boolean r3 = gp.b.A()
            if (r3 == 0) goto L2d
            r0 = r1
        L2d:
            if (r0 == 0) goto L4c
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r4 = "getApplicationContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            boolean r3 = gp.b.i(r3, r2, r1)
            if (r3 != 0) goto L4c
            boolean r3 = gp.b.F(r1, r2)
            if (r3 != 0) goto L4c
            boolean r3 = gp.b.H()
            if (r3 == 0) goto L4d
        L4c:
            r0 = r1
        L4d:
            r3 = 1
            if (r0 != 0) goto L52
            r0 = r3
            goto L53
        L52:
            r0 = r2
        L53:
            if (r0 != 0) goto L69
            boolean r0 = gp.b.q(r1, r2)
            gp.b.r()
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.s(r0)
            if (r0 != 0) goto L65
            goto L66
        L65:
            r1 = r5
        L66:
            if (r1 == 0) goto L69
            r2 = r3
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.f8.c():boolean");
    }

    public final f8 d(di5.a aVar) {
        if (!((hv4.k) ((ha0.e) bv4.n0.c(ha0.e.class))).da()) {
            return this;
        }
        if (aVar != null) {
            aVar.invoke();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final qb2.f8 e(android.content.Context r9, boolean r10, di5.l r11) {
        /*
            r8 = this;
            tb2.e r0 = tb2.e.f363001m
            r1 = 0
            if (r0 == 0) goto Le
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r0.a(r2)
            zd2.v0 r0 = (zd2.v0) r0
            goto Lf
        Le:
            r0 = r1
        Lf:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2f
            java.lang.Class<zd2.x0> r4 = zd2.x0.class
            androidx.lifecycle.c1 r4 = r0.business(r4)
            zd2.x0 r4 = (zd2.x0) r4
            wq4.jp1 r4 = r4.f444317q
            long r4 = r4.getLong(r3)
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L2f
            boolean r4 = r0.Q4()
            if (r4 != 0) goto L2f
            r4 = r2
            goto L30
        L2f:
            r4 = r3
        L30:
            if (r4 == 0) goto L4a
            if (r11 == 0) goto L49
            java.lang.String r9 = np2.c.e(r9)
            if (r0 == 0) goto L3d
            java.lang.String r10 = r0.f444185n
            goto L3e
        L3d:
            r10 = r1
        L3e:
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.D0(r9, r10)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r11.invoke(r9)
        L49:
            return r1
        L4a:
            r9 = 3
            if (r10 == 0) goto L59
            qb2.nc r10 = qb2.nc.f334681a
            ni0.s r11 = r10.q0()
            if (r11 == 0) goto L6f
            qb2.nc.R(r10, r3, r1, r9, r1)
            goto L6f
        L59:
            th0.q r10 = th0.q.Q1
            if (r10 == 0) goto L5f
            r10 = r2
            goto L60
        L5f:
            r10 = r3
        L60:
            if (r10 != 0) goto L6a
            di0.b r10 = di0.b.T1
            if (r10 == 0) goto L67
            goto L68
        L67:
            r2 = r3
        L68:
            if (r2 == 0) goto L6f
        L6a:
            qb2.nc r10 = qb2.nc.f334681a
            qb2.nc.R(r10, r3, r1, r9, r1)
        L6f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.f8.e(android.content.Context, boolean, di5.l):qb2.f8");
    }

    public final f8 f(Context context, di5.a aVar) {
        if (!gp.b.i(context, false, null) && !gp.b.F(null, false) && !gp.b.H()) {
            return this;
        }
        if (aVar != null) {
            aVar.invoke();
        }
        return null;
    }

    public final void g(Context context, k4 k4Var, String str, String str2, Intent intent) {
        ArrayList arrayList;
        jp1 liveInfo;
        if (intent == null) {
            intent = new Intent();
        }
        boolean z16 = context instanceof Activity;
        intent.addFlags(268435456);
        k4.A.c(intent, k4Var);
        rv1 rv1Var = k4Var.f334535a;
        intent.putExtra("KEY_PARAMS_NOTICE", rv1Var != null ? rv1Var.toByteArray() : null);
        lr1 lr1Var = k4Var.f334536b;
        intent.putExtra("KEY_PARAMS_LIVE_TASK_INFO", lr1Var != null ? lr1Var.toByteArray() : null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Zb(str, intent);
        }
        intent.putExtra("key_click_tab_context_id", str2);
        LinkedList linkedList = k4Var.f334537c;
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((df1) it.next()).toByteArray());
            }
        } else {
            arrayList = null;
        }
        if (!(arrayList instanceof Serializable)) {
            arrayList = null;
        }
        intent.putExtra("KEY_PARAMS_VISITOR_WHITE_LIST", arrayList);
        intent.putExtra("KEY_PARAMS_VISIBLE_ROOM_MAX_COUNT", k4Var.f334538d);
        intent.putExtra("KEY_PARAMS_VISIBLE_USER_MAX_COUNT", k4Var.f334539e);
        intent.putExtra("KEY_PARAMS_LUCKY_MONEY_CONFIG", k4Var.f334540f);
        int intExtra = intent.getIntExtra("KEY_PARAMS_SOURCE_TYPE", -1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "[gotoAnchorLive] config.secondaryDeviceFlag" + k4Var.f334545k + ", sourceType:" + intExtra, null);
        if (intExtra == 5) {
            intent.setClass(context, md2.k4.f304092a.p0(context));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveJumpChecker", "gotoAnchorLive", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/FinderLiveBundle;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        LiveConfig liveConfig = (LiveConfig) k4Var.f334544j.get(0);
        if (liveConfig != null && k4Var.f334545k == -1) {
            FinderItem finderItemH = cl2.k.f24702a.h(liveConfig.f64551s);
            k4Var.f334545k = (finderItemH == null || (liveInfo = finderItemH.getLiveInfo()) == null) ? -1 : liveInfo.getInteger(21);
        }
        if (k4Var.f334545k != -1) {
            h(k4Var, intent, context);
            return;
        }
        LiveConfig liveConfig2 = (LiveConfig) k4Var.f334544j.get(0);
        if (liveConfig2 != null) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Yg(liveConfig2.f64551s, liveConfig2.f64556x, 0, false, true, "", new y7(k4Var, liveConfig2, intent, context));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(android.content.Context r32, qb2.k4 r33, java.lang.String r34, java.lang.String r35, android.content.Intent r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.f8.i(android.content.Context, qb2.k4, java.lang.String, java.lang.String, android.content.Intent, boolean):void");
    }
}
