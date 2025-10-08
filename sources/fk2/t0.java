package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t0 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f230629b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f230630c = true;

    /* renamed from: d, reason: collision with root package name */
    public static int f230631d;

    /* renamed from: e, reason: collision with root package name */
    public static int f230632e;

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f230628a = new t0();

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f230633f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f230634g = new ConcurrentHashMap();

    public final boolean a() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119229t5).getValue()).p()).intValue() == 0;
    }

    public final q0 b(int i16, int i17) {
        ConcurrentHashMap concurrentHashMap = f230634g;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(i16));
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(Integer.valueOf(i16), concurrentHashMap2);
        }
        q0 q0Var = (q0) concurrentHashMap2.get(Integer.valueOf(i17));
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0Var2 = new q0();
        concurrentHashMap2.put(Integer.valueOf(i17), q0Var2);
        return q0Var2;
    }

    public final r0 c(int i16) {
        ConcurrentHashMap concurrentHashMap = f230633f;
        r0 r0Var = (r0) concurrentHashMap.get(Integer.valueOf(i16));
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0();
        concurrentHashMap.put(Integer.valueOf(i16), r0Var2);
        return r0Var2;
    }

    public final void d(int i16, boolean z16, boolean z17, int i17) {
        if (!a() && f230629b) {
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onCgiStart] tabType:" + i16 + " isAuto:" + z17 + " cgiStatus:" + i17, null);
                h(i16, 11, z17);
                c(i16).f230582f = i17;
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onCgiEnd] tabType:" + i16 + " isAuto:" + z17 + " cgiStatus:" + i17, null);
            h(i16, 12, z17);
            c(i16).f230582f = i17;
        }
    }

    public final void e(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onEnterList] tabType:" + i16 + " curPosition:" + i17, null);
        f230632e = i16;
        c(i16).f230578b = i17;
        h(i16, 3, false);
        g(context, i16, new oh5.l(3, 0), false);
    }

    public final void f(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onLeaveList] tabType:" + i16 + " curPosition:" + i17, null);
        f230632e = i16;
        c(i16).f230578b = i17;
        h(i16, 4, false);
        g(context, i16, new oh5.l(4, 3), true);
    }

    public final long g(Context context, int i16, oh5.l lVar, boolean z16) {
        long jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        r0 r0VarC = c(i16);
        jSONObject.put("curPosition", r0VarC.f230578b);
        jSONObject.put("itemCount", r0VarC.f230577a);
        jSONObject.put("isExposed", r0VarC.f230580d);
        jSONObject.put("isLoading", r0VarC.f230579c);
        jSONObject.put("isTop", r0VarC.f230581e);
        jSONObject.put("cgiStatus", r0VarC.f230582f);
        q0 q0VarB = b(i16, ((Number) lVar.f319907d).intValue());
        jSONObject.put("actionType", q0VarB.f230562a);
        jSONObject.put("actionTime", q0VarB.f230563b);
        jSONObject.put("isAuto", q0VarB.f230564c);
        int iIntValue = ((Number) lVar.f319907d).intValue();
        Number number = (Number) lVar.f319908e;
        int iIntValue2 = number.intValue();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(iIntValue);
        sb6.append('-');
        sb6.append(iIntValue2);
        jSONObject.put("pairType", sb6.toString());
        q0 q0VarB2 = b(i16, number.intValue());
        long j16 = q0VarB2.f230563b;
        long j17 = 0;
        if (j16 > 0) {
            long j18 = q0VarB.f230563b;
            jCurrentTimeMillis = j18 > j16 ? j18 - j16 : System.currentTimeMillis() - q0VarB2.f230563b;
        } else {
            jCurrentTimeMillis = 0;
        }
        jSONObject.put("pairTime", jCurrentTimeMillis);
        if (z16) {
            q0 q0VarB3 = b(i16, 12);
            q0 q0VarB4 = b(i16, 11);
            long j19 = q0VarB4.f230563b;
            if (j19 > 0) {
                long jCurrentTimeMillis2 = q0VarB3.f230563b;
                if (jCurrentTimeMillis2 <= j19) {
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    j19 = q0VarB4.f230563b;
                }
                j17 = jCurrentTimeMillis2 - j19;
            }
            jSONObject.put("cgiTime", j17);
        }
        jSONObject.put("tabType", i16);
        jSONObject.put("enterTabType", f230631d);
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            long j26 = q0VarB.f230563b;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActionReporter", "[report23788] sessionId:" + al2VarJ3.getString(0) + ", contextId:" + al2VarJ3.getString(1) + ", clickTabContextId:" + al2VarJ3.getString(2) + ", commentScene:" + al2VarJ3.getInteger(5) + ", changeVersion:2 reportType:1, timeStamp:" + j26 + ", actionData:" + jSONObject, null);
            String string = jSONObject.toString();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23788, al2VarJ3.getString(0), al2VarJ3.getString(1), al2VarJ3.getString(2), Integer.valueOf(al2VarJ3.getInteger(5)), 2, 1, Integer.valueOf((int) (j26 / 1000)), string != null ? wk5.i0.r(string, ",", ";", false) : "");
        }
        return jCurrentTimeMillis;
    }

    public final void h(int i16, int i17, boolean z16) {
        q0 q0VarB = b(i16, i17);
        q0VarB.f230563b = System.currentTimeMillis();
        q0VarB.f230562a = i17;
        q0VarB.f230564c = z16;
    }
}
