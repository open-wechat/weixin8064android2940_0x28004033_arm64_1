package kx1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import h65.j;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.a2;

/* loaded from: classes14.dex */
public final class b implements fx1.c, i {

    /* renamed from: a, reason: collision with root package name */
    public final List f294454a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final h f294455b = new h(this);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f294457d = ex1.a.a();

    /* renamed from: c, reason: collision with root package name */
    public final d f294456c = new d();

    public static h65.b b(Activity activity) {
        if (activity != null) {
            return j.c(activity.getClass().getCanonicalName(), Integer.valueOf(activity.hashCode()));
        }
        try {
            h65.b bVarC = jx1.c.d().c();
            bVarC.a(0);
            bVarC.a(1);
            return bVarC;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityMonitor", e16, "getActivityOnFinish", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.app.Activity r9, android.content.Intent r10, java.lang.String r11, java.lang.String r12, int r13) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.b.c(android.app.Activity, android.content.Intent, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.app.Activity r17, android.content.Intent r18) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kx1.b.a(android.app.Activity, android.content.Intent):void");
    }

    public final void d(String str, boolean z16) {
        a.b(1);
        if (!z16 && fx1.b.m(str)) {
            m2.j("HABBYGE-MALI.ActivityMonitor", "_quiteActivity come frome: moveActivityTaskToBack", null);
            return;
        }
        a2 a2VarG = jx1.c.d().g();
        String str2 = a2VarG != null ? a2VarG.f394362d.f408147d : null;
        a.c(str);
        a.d(str2);
        m2.j("HABBYGE-MALI.ActivityMonitor", "_finish: from: %s, to: %s = ", str, str2);
    }
}
