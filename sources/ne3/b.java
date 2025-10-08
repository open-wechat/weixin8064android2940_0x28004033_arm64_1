package ne3;

import android.os.Process;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.matrix.hook.pthread.PthreadHook;
import com.tencent.mm.matrix.dice.c;
import com.tencent.mm.plugin.performance.diagnostic.d;
import com.tencent.mm.plugin.performance.diagnostic.j;
import com.tencent.mm.plugin.performance.diagnostic.y;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import oy1.e;
import ql3.f;

/* loaded from: classes11.dex */
public class b extends d implements com.tencent.mm.matrix.dice.a {

    /* renamed from: h */
    public static final String f310801h;

    /* renamed from: i */
    public static final r6 f310802i;

    /* renamed from: m */
    public static final r6 f310803m;

    /* renamed from: n */
    public static final Set f310804n;

    /* renamed from: g */
    public final a f310805g = new a(this);

    static {
        String str = z.f182616a;
        f310804n = new HashSet();
        String strP = d.p();
        String str2 = "MicroMsg.PthreadHookLogic" + strP;
        f310801h = str2;
        String str3 = a3.f181960a.getFilesDir().getAbsolutePath() + "/pthread_hook";
        String str4 = str3 + "/" + strP + Process.myPid() + "_pthread_hook.json";
        f310802i = new r6(str3);
        f310803m = new r6(str4);
        m2.j(str2, "init dump file path = %s", str4);
    }

    public static String u(Map map) {
        try {
            return new JSONObject(map).toString().replace(",", ";");
        } catch (Exception e16) {
            m2.n(f310801h, e16, "json error", new Object[0]);
            return e16.getMessage();
        }
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return TimeUnit.DAYS.toMinutes(1L);
    }

    @Override // ke3.c
    public void d() {
        m2.j(f310801h, "onRegistered: %s", "PthreadHook");
        y.f144152e.a("pthread", this);
        c.f64698f.a(this);
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        ke3.a.INSTANCE.c(((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_diagnostic_pthread_hook_expt_cmd, "<cmd><diagnostic><PthreadHook\n enable='1' process='all' duration='24' hook='.*\\.so$' thread='.*'/></diagnostic></cmd>", true));
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey(1571, 10, 1);
        IDKey iDKey2 = new IDKey(1571, a3.q() ? 50 : a3.m() ? 51 : (a3.v() || a3.u()) ? 52 : -1, 1);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        f.INSTANCE.b(arrayList, false);
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public com.tencent.mm.plugin.performance.diagnostic.f h() {
        return this.f310805g;
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public String j() {
        return "PthreadHook";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public String k() {
        StringBuilder sb6 = new StringBuilder("hook=");
        a aVar = this.f310805g;
        sb6.append(aVar.f144119a.t(aVar.f310798l, ""));
        sb6.append(",thread=");
        sb6.append(aVar.f144119a.t(aVar.f310800n, ""));
        sb6.append("\t");
        return sb6.toString();
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "PthreadHook";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public void m(j jVar) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey(1571, 12, 1);
        IDKey iDKey2 = new IDKey(1571, a3.q() ? 70 : a3.m() ? 71 : (a3.v() || a3.u()) ? 72 : -1, 1);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        f.INSTANCE.b(arrayList, false);
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public eh.b q() {
        a aVar = this.f310805g;
        String strT = aVar.f144119a.t(aVar.f310798l, "");
        String str = aVar.f310799m;
        r4 r4Var = aVar.f144119a;
        String strT2 = r4Var.t(str, null);
        String strT3 = r4Var.t(aVar.f310800n, "");
        String[] strArrSplit = strT.split(";");
        String[] strArrSplit2 = strT2 == null ? new String[0] : strT2.split(";");
        String[] strArrSplit3 = strT3 == null ? new String[]{".*"} : strT3.split(";");
        Object[] objArr = {Arrays.toString(strArrSplit)};
        String str2 = f310801h;
        m2.j(str2, "hookRegex = %s (ignored)", objArr);
        m2.j(str2, "ignoreRegex = %s (ignored)", Arrays.toString(strArrSplit2));
        m2.j(str2, "threadRegex = %s", Arrays.toString(strArrSplit3));
        PthreadHook pthreadHook = PthreadHook.f34090h;
        pthreadHook.f34094e = true;
        for (String str3 : strArrSplit3) {
            if (TextUtils.isEmpty(str3)) {
                vi.j.b("Matrix.Pthread", "thread regex is empty!!!", new Object[0]);
            } else {
                ((HashSet) pthreadHook.f34091b).add(str3);
            }
        }
        pthreadHook.f(true);
        return pthreadHook;
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public void s(boolean z16) {
        r6 r6Var;
        String str;
        Set set;
        int i16;
        v();
        r6 r6Var2 = new r6(f310803m.o());
        String str2 = "\n\t";
        String str3 = ";";
        Object[] objArr = {r6Var2.getName(), je3.d.f(r6Var2.y())};
        String str4 = f310801h;
        m2.j(str4, ">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> dump file = %s, modified = %s", objArr);
        if (r6Var2.m()) {
            try {
                JSONArray jSONArray = new JSONObject(je3.d.e(r6Var2.o())).getJSONArray("PthreadHook_not_exited");
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i17 = 0;
                while (i17 < jSONArray.length()) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17);
                    long jU = x8.U(jSONObject.getString("hash"), 0L);
                    String string = jSONObject.getString("native");
                    String string2 = jSONObject.getString("java");
                    JSONArray jSONArray2 = jSONArray;
                    r6Var = r6Var2;
                    try {
                        try {
                            int iO = x8.O(jSONObject.getString("count"), 0);
                            JSONArray jSONArray3 = jSONObject.getJSONArray("threads");
                            int i18 = i17;
                            long j16 = jCurrentTimeMillis;
                            m2.j(str4, "------------------------------- hash= %d -------------------------------", Long.valueOf(jU));
                            m2.j(str4, "native\n\t%s", string.replace(str3, str2));
                            m2.j(str4, "java\n\t%s", string2.replace(str3, str2));
                            m2.j(str4, "ThreadCount = %d", Integer.valueOf(iO));
                            ArrayList arrayList = new ArrayList();
                            HashSet hashSet = new HashSet();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String str5 = str2;
                            int i19 = 0;
                            while (true) {
                                int length = jSONArray3.length();
                                str = str3;
                                set = f310804n;
                                i16 = iO;
                                if (i19 >= length) {
                                    break;
                                }
                                StringBuilder sb6 = new StringBuilder();
                                String str6 = string2;
                                JSONObject jSONObject2 = jSONArray3.getJSONObject(i19);
                                JSONArray jSONArray4 = jSONArray3;
                                String name = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                                String str7 = string;
                                long j17 = jU;
                                String strOptString = jSONObject2.optString("tid", "-1");
                                String strOptString2 = jSONObject2.optString("renames", "");
                                sb6.append("{");
                                sb6.append(strOptString);
                                sb6.append("-");
                                sb6.append(name);
                                sb6.append("}");
                                String string3 = sb6.toString();
                                arrayList.add(string3);
                                int iD1 = x8.D1(strOptString, -1);
                                o.g(name, "name");
                                linkedHashMap.put("t-" + i19 + "-name", wi.e.h(name, iD1, false));
                                linkedHashMap.put("t-" + i19 + "-tid", strOptString);
                                linkedHashMap.put("t-" + i19 + "-renames", strOptString2);
                                if (!((HashSet) set).contains(string3)) {
                                    hashSet.add(string3);
                                }
                                i19++;
                                str3 = str;
                                iO = i16;
                                string2 = str6;
                                jSONArray3 = jSONArray4;
                                string = str7;
                                jU = j17;
                            }
                            String str8 = string2;
                            long j18 = jU;
                            String str9 = string;
                            m2.j(str4, "==> leaked threads : %s", arrayList.toString().replace(",", ""));
                            if (!hashSet.isEmpty()) {
                                f.INSTANCE.c(19816, 0, Long.valueOf(j16), Long.valueOf(j18), str9, str8, Integer.valueOf(i16), arrayList.toString().replace(",", ""), com.tencent.mm.app.z.f51272c, Integer.valueOf(Process.myPid()), z.f182616a, z.f182620e, u(linkedHashMap));
                                set.addAll(hashSet);
                                m2.j(str4, "reported %s", hashSet);
                            }
                            i17 = i18 + 1;
                            jSONArray = jSONArray2;
                            r6Var2 = r6Var;
                            jCurrentTimeMillis = j16;
                            str2 = str5;
                            str3 = str;
                        } catch (Throwable th6) {
                            th = th6;
                            r6Var.l();
                            throw th;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        m2.n(str4, e, "report kv error", new Object[0]);
                        r6Var.l();
                        m2.j(str4, "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< dump file = %s, modified = %s", r6Var.getName(), je3.d.f(r6Var.y()));
                    }
                }
                r6Var = r6Var2;
                if (v9.f182560b || vs4.c.a()) {
                    je3.d.b(r6Var);
                } else {
                    String str10 = z.f182616a;
                }
            } catch (Exception e17) {
                e = e17;
                r6Var = r6Var2;
            } catch (Throwable th7) {
                th = th7;
                r6Var = r6Var2;
            }
            r6Var.l();
            m2.j(str4, "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<< dump file = %s, modified = %s", r6Var.getName(), je3.d.f(r6Var.y()));
        }
    }

    public synchronized String v() {
        String str = f310801h;
        m2.j(str, "memory dump begin", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            r6 r6Var = f310802i;
            if (!r6Var.m()) {
                r6Var.H();
            }
            PthreadHook pthreadHook = PthreadHook.f34090h;
            r6 r6Var2 = f310803m;
            pthreadHook.d(r6Var2.o());
            m2.j(str, "dump path = %s", r6Var2.o());
        } catch (Exception e16) {
            m2.n(f310801h, e16, "something wrong when dumping", new Object[0]);
        }
        m2.j(f310801h, "memory dump end, cost = %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return f310803m.o();
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        String str = z.f182616a;
        return 1.0d / ((e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_diagnostic_pthread_hook_expt_rate_denominator, -1L);
    }
}
