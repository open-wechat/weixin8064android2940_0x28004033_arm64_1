package me3;

import a10.s0;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.smc.IDKey;
import com.tencent.matrix.hook.memory.MemoryHook;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.f0;
import com.tencent.mm.booter.s;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.performance.diagnostic.j;
import com.tencent.mm.plugin.performance.diagnostic.y;
import com.tencent.mm.plugin.performance.watchdogs.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerTracker;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import d70.g;
import di5.p;
import i40.g0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import ql3.f;
import rd5.t0;
import rg0.j1;
import tq4.lf;

/* loaded from: classes11.dex */
public class c extends com.tencent.mm.plugin.performance.diagnostic.d implements com.tencent.mm.matrix.dice.a {

    /* renamed from: r */
    public static final String f304454r;

    /* renamed from: s */
    public static final r6 f304455s;

    /* renamed from: t */
    public static final r6 f304456t;

    /* renamed from: u */
    public static final r6 f304457u;

    /* renamed from: g */
    public final a f304458g = new a(this);

    /* renamed from: h */
    public volatile long f304459h = 0;

    /* renamed from: i */
    public long f304460i = 0;

    /* renamed from: m */
    public int f304461m;

    /* renamed from: n */
    public long f304462n;

    /* renamed from: o */
    public String f304463o;

    /* renamed from: p */
    public int f304464p;

    /* renamed from: q */
    public long f304465q;

    static {
        String strP = com.tencent.mm.plugin.performance.diagnostic.d.p();
        String str = "MicroMsg.MemoryHookLogic" + strP;
        f304454r = str;
        String str2 = a3.f181960a.getFilesDir().getAbsolutePath() + "/memory_hook";
        String str3 = str2 + "/" + strP + Process.myPid() + "_memory_hook.log";
        String str4 = str2 + "/" + strP + Process.myPid() + "_memory_hook.json";
        f304455s = new r6(str2);
        f304456t = new r6(str3);
        f304457u = new r6(str4);
        m2.j(str, "init dump file path = %s", str3);
        m2.j(str, "init json file path = %s", str4);
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return TimeUnit.DAYS.toMinutes(1L);
    }

    @Override // ke3.c
    public void d() {
        m2.j(f304454r, "onRegistered: %s", "MemoryHook");
        y.f144152e.a("memory", this);
        com.tencent.mm.matrix.dice.c.f64698f.a(this);
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new d(this));
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        String str = f304454r;
        m2.j(str, "dice action !", null);
        a aVar = this.f304458g;
        if (aVar.f144119a.n(aVar.f144127i, 0) > 3) {
            m2.e(str, "skip process cmd, crashed for more than 3 times", null);
            return;
        }
        d0 d0Var = d0.clicfg_gallery_image_edit_icon_hide;
        ke3.a.INSTANCE.c(qy1.d.g().j("clicfg_diagnostic_memory_hook_expt_cmd", "<cmd><diagnostic><MemoryHook enable='1' source='expt' process='all' duration='24' hook='.*com\\.tencent\\.mm.*\\.so$;.*libhwui\\.so$;.*libEGL\\.so$;.*libGLES.*\\.so$;.*libstagefright_foundation\\.so$;.*libstagefright\\.so$;.*libandroidfw\\.so$' stack='1' min='0' max='0' force='1' enableExpt='0' sampling='1' mmap='0'/></diagnostic></cmd>", false, true));
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey(1571, 0, 1);
        IDKey iDKey2 = new IDKey(1571, a3.q() ? 20 : a3.m() ? 21 : (a3.v() || a3.u()) ? 22 : -1, 1);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        f.INSTANCE.b(arrayList, false);
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public com.tencent.mm.plugin.performance.diagnostic.f h() {
        return this.f304458g;
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public String j() {
        return "MemoryHook";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public String k() {
        StringBuilder sb6 = new StringBuilder("hook=");
        a aVar = this.f304458g;
        sb6.append(aVar.f144119a.t(aVar.f304444l, ""));
        sb6.append(",stack=");
        String str = aVar.f304446n;
        r4 r4Var = aVar.f144119a;
        sb6.append(r4Var.i(str, false));
        sb6.append(",mmap=");
        sb6.append(r4Var.i(aVar.f304451s, false));
        sb6.append("\t");
        return sb6.toString();
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "MemoryHook";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public void m(j jVar) {
        m2.j(f304454r, "onHookEnabled: source = %s", jVar.name());
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey(1571, 2, 1);
        IDKey iDKey2 = new IDKey(1571, a3.q() ? 40 : a3.m() ? 41 : (a3.v() || a3.u()) ? 42 : -1, 1);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        f.INSTANCE.b(arrayList, false);
        TPPlayerConfig.enableStackTrace = true;
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public eh.b q() {
        a aVar = this.f304458g;
        String strT = aVar.f144119a.t(aVar.f304444l, "");
        String str = aVar.f304445m;
        r4 r4Var = aVar.f144119a;
        String strT2 = r4Var.t(str, "");
        boolean zI = r4Var.i(aVar.f304446n, false);
        int iN = r4Var.n(aVar.f304447o, 0);
        int iN2 = r4Var.n(aVar.f304448p, 0);
        double dF = aVar.f();
        boolean zI2 = r4Var.i(aVar.f304450r, false);
        boolean zI3 = r4Var.i(aVar.f304451s, false);
        int iN3 = r4Var.n(aVar.f304452t, 5242880);
        Object[] objArr = {strT, strT2, Boolean.valueOf(zI), Integer.valueOf(iN), Integer.valueOf(iN2), Double.valueOf(dF), Boolean.valueOf(zI2), Boolean.valueOf(zI3), Integer.valueOf(iN3)};
        String str2 = f304454r;
        m2.j(str2, "hook:%s, ignore:%s, enableStacktrace:%s, min:%d, max:%d, sampling:%f, extreme:%s, mmap:%s, stacklog:%s", objArr);
        if (TextUtils.isEmpty(strT)) {
            m2.e(str2, "ERROR(MemoryHook): hook regex is blank", null);
            return null;
        }
        String[] strArrSplit = strT.split(";");
        String[] strArrSplit2 = strT2.split(";");
        MemoryHook memoryHook = MemoryHook.f34079k;
        memoryHook.getClass();
        for (String str3 : strArrSplit) {
            if (TextUtils.isEmpty(str3)) {
                vi.j.b("Matrix.MemoryHook", "thread regex is empty!!!", new Object[0]);
            } else {
                ((HashSet) memoryHook.f34080b).add(str3);
            }
        }
        for (String str4 : strArrSplit2) {
            if (!TextUtils.isEmpty(str4)) {
                ((HashSet) memoryHook.f34081c).add(str4);
            }
        }
        memoryHook.f34085g = zI;
        memoryHook.f34082d = iN;
        memoryHook.f34083e = iN2;
        memoryHook.f34084f = iN3;
        memoryHook.f34087i = zI3;
        return memoryHook;
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.d
    public void s(boolean z16) {
        r6 r6Var = f304457u;
        if (z16) {
            if (Debug.getNativeHeapAllocatedSize() > 524288000) {
                u(null, r6Var.o());
            }
            v(false, 0);
            return;
        }
        r6 r6Var2 = f304456t;
        u(r6Var2.o(), r6Var.o());
        v(false, 0);
        String str = z.f182616a;
        int iG = m2.g();
        String str2 = f304454r;
        if (iG > 1 && System.currentTimeMillis() - this.f304460i <= 60000) {
            m2.j(str2, "skip logging for freq. but ilogs was reported", null);
        } else {
            je3.d.d(str2, r6Var2);
            this.f304460i = System.currentTimeMillis();
        }
    }

    public final void u(String str, String str2) {
        String str3 = f304454r;
        m2.j(str3, "memory dump begin", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            r6 r6Var = f304455s;
            if (!r6Var.m()) {
                r6Var.H();
            }
            MemoryHook.f34079k.d(str, str2);
            m2.j(str3, "dump path = %s, json path = %s", f304456t.o(), f304457u.o());
        } catch (Exception e16) {
            m2.n(str3, e16, "something wrong when dumping", new Object[0]);
        }
        m2.j(str3, "memory dump end, cost = %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void v(boolean z16, int i16) {
        String str = f304454r;
        try {
            JSONObject jSONObject = new JSONObject(je3.d.e(f304457u.o()));
            String str2 = f0.f34132a;
            String str3 = f0.f34148q;
            m2.j(str, "recent scene @ %s", str3);
            String strA = b.f304453a.a();
            x(jSONObject, "NativeHeap", z16, i16, str3, strA);
            x(jSONObject, "mmap", z16, i16, str3, strA);
            w(jSONObject, "SoNativeSize", z16, i16, str3);
            w(jSONObject, "SoMmapSize", z16, i16, str3);
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        s sVar = ((vg0.c) j1.p().a()).f381494g;
        String str = f304454r;
        if (sVar != null && x8.m1(sVar.a(".com.tencent.mm.debug.disable_memory_hook"), false)) {
            m2.j(str, "disable memory hook by coolassist", null);
            return -1.0d;
        }
        String str2 = z.f182616a;
        if (lf.f366630k) {
            m2.j(str, "enable memory hook for Alpha", null);
            return 1.0d;
        }
        if (m2.g() <= 1) {
            m2.j(str, "enable memory hook for DEBUG", null);
            return 1.0d;
        }
        return 1.0d / ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_diagnostic_memory_hook_expt_rate_denominator_v2, 20000L);
    }

    public final void w(JSONObject jSONObject, String str, boolean z16, int i16, String str2) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            if (jSONArray.length() <= 0) {
                m2.j(f304454r, "reportSoSizeJson: report nothing", null);
            }
            String strValueOf = String.valueOf(Debug.getNativeHeapAllocatedSize());
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                ArrayList arrayList = new ArrayList();
                if ("SoNativeSize".equalsIgnoreCase(str)) {
                    arrayList.add(z16 ? "8" : "4");
                } else if ("SoMmapSize".equalsIgnoreCase(str)) {
                    arrayList.add(z16 ? "9" : "5");
                }
                arrayList.add(com.tencent.mm.app.z.f51272c);
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                String[] strArrSplit = jSONObject2.getString("so").split("/");
                arrayList.add(strArrSplit[strArrSplit.length - 1]);
                String string = jSONObject2.getString("size");
                arrayList.add(string);
                long jCurrentTimeMillis = 0;
                if (x8.U(string, 0L) < 1048576) {
                    m2.j(f304454r, "so size %s < 1M", string);
                    return;
                }
                while (arrayList.size() < 26) {
                    arrayList.add("");
                }
                arrayList.add(strValueOf);
                boolean zActive = ProcessExplicitBackgroundOwner.INSTANCE.active();
                if (zActive) {
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.f304459h;
                    } catch (Throwable th6) {
                        th = th6;
                        m2.n(f304454r, th, "reportSoSizeJson", new Object[0]);
                        return;
                    }
                }
                arrayList.add(zActive ? "2" : "1");
                arrayList.add(String.valueOf(jCurrentTimeMillis));
                m2.j(f304454r, "dumpAndReport: isBackground=%s, bgDuration=%s", Boolean.valueOf(zActive), Long.valueOf(jCurrentTimeMillis));
                arrayList.add(String.valueOf(Process.myPid()));
                arrayList.add(z.f182616a);
                arrayList.add(z.f182620e);
                arrayList.add(String.valueOf(i16));
                arrayList.add(str2);
                f.INSTANCE.l(21217, arrayList);
                Arrays.toString(arrayList.toArray());
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final void x(JSONObject jSONObject, String str, boolean z16, int i16, String str2, String str3) {
        JSONArray jSONArrayA;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            if (jSONArray.length() <= 0) {
                m2.j(f304454r, "reportStacktraceJson: report nothing", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            String str4 = "1";
            if ("mmap".equalsIgnoreCase(str)) {
                arrayList.add(z16 ? "7" : "1");
            } else if ("NativeHeap".equalsIgnoreCase(str)) {
                arrayList.add(z16 ? "6" : "0");
            }
            arrayList.add(com.tencent.mm.app.z.f51272c);
            this.f304461m = 0;
            this.f304462n = 0L;
            this.f304463o = null;
            this.f304464p = 0;
            this.f304465q = 0L;
            int size = 0;
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                String[] strArrSplit = jSONObject2.getString("so").split("/");
                arrayList.add(strArrSplit[strArrSplit.length - 1]);
                String string = jSONObject2.getString("size");
                arrayList.add(string);
                if (i17 == 0 && strArrSplit[strArrSplit.length - 1] != null && (strArrSplit[strArrSplit.length - 1].contains("libTP") || strArrSplit[strArrSplit.length - 1].contains("libvoip"))) {
                    size = TPThumbPlayerTracker.getTrackingMap().size();
                    ((t0) t0.f344539d).g(new c$$a());
                }
                if (i17 == 0 && x8.U(string, 0L) > DownloadHelper.SAVE_LENGTH && strArrSplit[strArrSplit.length - 1] != null && strArrSplit[strArrSplit.length - 1].contains("libhwui")) {
                    g.b(new p() { // from class: me3.c$$b
                        @Override // di5.p
                        public final Object invoke(Object obj, Object obj2) {
                            String str5 = (String) obj;
                            d70.a aVar = (d70.a) obj2;
                            c cVar = this.f304466d;
                            cVar.f304461m += aVar.size();
                            cVar.f304462n += aVar.a();
                            if (cVar.f304463o == null) {
                                cVar.f304463o = str5;
                                cVar.f304464p = aVar.size();
                                cVar.f304465q = aVar.a();
                            }
                            m2.j("DUMP_BITMAP", "count: %s, sum byte count: %s, %s\n trace: %s", Integer.valueOf(aVar.size()), Long.valueOf(aVar.a()), aVar, str5);
                            return null;
                        }
                    });
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray("top_stacks");
                for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i18);
                    arrayList.add(jSONObject3.getString("stack"));
                    arrayList.add(jSONObject3.getString("size"));
                }
            }
            while (arrayList.size() < 26) {
                arrayList.add("");
            }
            arrayList.add(String.valueOf(Debug.getNativeHeapAllocatedSize()));
            boolean zActive = ProcessExplicitBackgroundOwner.INSTANCE.active();
            long jCurrentTimeMillis = zActive ? System.currentTimeMillis() - this.f304459h : 0L;
            ProcessDeepBackgroundOwner processDeepBackgroundOwner = ProcessDeepBackgroundOwner.INSTANCE;
            if (processDeepBackgroundOwner.isBackground()) {
                str4 = "3";
            } else if (zActive) {
                str4 = "2";
            }
            arrayList.add(str4);
            arrayList.add(String.valueOf(jCurrentTimeMillis));
            m2.j(f304454r, "dumpAndReport: isBackground=%s, isDeepBg=%s, bgDuration=%s", Boolean.valueOf(zActive), Boolean.valueOf(processDeepBackgroundOwner.isBackground()), Long.valueOf(jCurrentTimeMillis));
            arrayList.add(String.valueOf(Process.myPid()));
            arrayList.add(z.f182616a);
            arrayList.add(z.f182620e);
            arrayList.add(String.valueOf(i16));
            arrayList.add(str2);
            arrayList.add(str3);
            try {
                JSONObject jSONObject4 = new JSONObject();
                if (size > 0) {
                    jSONObject4.put("TPCount", size);
                }
                long j16 = this.f304462n;
                if (j16 > 0) {
                    jSONObject4.put("bmSize", j16);
                    jSONObject4.put("bmCount", this.f304461m);
                    jSONObject4.put("t1Size", this.f304465q);
                    jSONObject4.put("t1Count", this.f304464p);
                    jSONObject4.put("t1Stack", this.f304463o);
                }
                int iGa = ((s0) ((b10.y) n0.c(b10.y.class))).ga();
                if (iGa > 0) {
                    jSONObject4.put("Flutter", iGa);
                    jSONObject4.put("FlutterBiz", ((s0) ((b10.y) n0.c(b10.y.class))).fa().toString().replace("[", "").replace("]", "").replace(",", "|").replace(" ", ""));
                }
                int iMb = ((i) ((g0) n0.c(g0.class))).Mb();
                if (iMb > 0) {
                    jSONObject4.put(WxaLiteAppInfo.KEY_LITE_APP, iMb);
                    jSONObject4.put(WxaLiteAppInfo.KEY_LITE_APP_ID, ((i) ((g0) n0.c(g0.class))).Jb().toString().replace("[", "").replace("]", "").replace(",", "|").replace(" ", ""));
                }
                if (a3.m() && (jSONArrayA = x.a()) != null) {
                    jSONObject4.put("appbrand", jSONArrayA);
                }
                arrayList.add(jSONObject4.toString().replace(",", ";"));
            } catch (Throwable th6) {
                m2.n(f304454r, th6, "ignore", new Object[0]);
            }
            f.INSTANCE.l(21217, arrayList);
            Arrays.toString(arrayList.toArray());
        } catch (Throwable th7) {
            m2.n(f304454r, th7, "reportStacktraceJson", new Object[0]);
        }
    }

    public void y(int i16) {
        r6 r6Var = f304456t;
        u(r6Var.o(), f304457u.o());
        v(true, i16);
        je3.d.d(f304454r, r6Var);
    }
}
