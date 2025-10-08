package com.tencent.mm.plugin.appbrand;

import android.webkit.JavascriptInterface;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n9 {

    /* renamed from: l */
    public static final ReentrantLock f81069l = new ReentrantLock();

    /* renamed from: a */
    public t8 f81070a;

    /* renamed from: b */
    public final com.tencent.mm.plugin.appbrand.jsruntime.v f81071b;

    /* renamed from: d */
    public final ArrayList f81073d;

    /* renamed from: e */
    public String f81074e;

    /* renamed from: f */
    public final ve1.b f81075f = new ve1.b();

    /* renamed from: g */
    public final LinkedList f81076g = new LinkedList();

    /* renamed from: h */
    public final AtomicBoolean f81077h = new AtomicBoolean(false);

    /* renamed from: i */
    public final AtomicBoolean f81078i = new AtomicBoolean(false);

    /* renamed from: j */
    public final AtomicBoolean f81079j = new AtomicBoolean(false);

    /* renamed from: k */
    public final fk.m3 f81080k = new p9(this);

    /* renamed from: c */
    public final fk.l3 f81072c = b();

    public n9(t8 t8Var) {
        this.f81070a = t8Var;
        this.f81071b = (com.tencent.mm.plugin.appbrand.jsruntime.v) t8Var.getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class);
        ArrayList arrayList = new ArrayList();
        this.f81073d = arrayList;
        arrayList.add(new fk.j3(this.f81070a.n0() + "wxa_library/bootstrap_j2v8_worker.js", zc1.h.e("wxa_library/bootstrap_j2v8_worker.js")));
        t8Var.getF139120e().addJavascriptInterface(this, "WeixinWorker");
    }

    public void a(ArrayList arrayList, String str, boolean z16, String workerType) throws JSONException {
        JSONObject config = z16 ? this.f81070a.j0() : this.f81070a.k0();
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(workerType, "workerType");
        try {
            config.put("workerContentType", workerType);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WASnapshotConfigProvider", e16, "put with key(workerContentType)", new Object[0]);
        }
        arrayList.add(new fk.j3(this.f81070a.n0() + "config", String.format("var __wxConfig = %s;", config.toString())));
    }

    public fk.l3 b() {
        return new fk.l3(this.f81080k);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(java.lang.String r18, java.lang.String r19, fk.i3 r20, int r21, fk.k3 r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.n9.c(java.lang.String, java.lang.String, fk.i3, int, fk.k3):int");
    }

    @JavascriptInterface
    public int create(String str) {
        return createWithParams(str, null);
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x026a: IF  (r11 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:339:0x02a0, block:B:323:0x026a */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00cc A[Catch: all -> 0x01f7, InterruptedException -> 0x01fa, TRY_LEAVE, TryCatch #11 {InterruptedException -> 0x01fa, all -> 0x01f7, blocks: (B:186:0x0015, B:188:0x0029, B:189:0x002b, B:202:0x005b, B:204:0x005f, B:210:0x0074, B:212:0x007a, B:218:0x008f, B:220:0x009d, B:222:0x00a5, B:224:0x00b5, B:232:0x00cc, B:227:0x00bd, B:238:0x00e1, B:240:0x012a, B:247:0x0142, B:249:0x0148, B:255:0x0156, B:239:0x0106, B:259:0x015b, B:260:0x015c, B:262:0x0164, B:264:0x0169, B:266:0x017b, B:190:0x002c, B:191:0x0037, B:193:0x003d, B:195:0x004b, B:201:0x005a), top: B:348:0x0015, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0202 A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #3 {all -> 0x0269, blocks: (B:297:0x0202, B:298:0x020a, B:299:0x0217, B:303:0x021d, B:304:0x0225), top: B:344:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x021d A[Catch: all -> 0x0269, TryCatch #3 {all -> 0x0269, blocks: (B:297:0x0202, B:298:0x020a, B:299:0x0217, B:303:0x021d, B:304:0x0225), top: B:344:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0234  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int createWXLibWorker(java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.n9.createWXLibWorker(java.lang.String, java.lang.String):int");
    }

    @JavascriptInterface
    public int createWithParams(String str, String str2) {
        return c(str, str2, fk.i3.USER, -1, null);
    }

    public List d() {
        fk.l3 l3Var = this.f81072c;
        ConcurrentHashMap concurrentHashMap = l3Var.f230034b;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(5);
        Iterator it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            fk.q0 q0Var = (fk.q0) concurrentHashMap.get((Integer) it.next());
            l3Var.getClass();
            arrayList.add(new fk.f3(l3Var, q0Var));
        }
        return arrayList;
    }

    public fk.j3 e(String str) {
        return new fk.j3(this.f81070a.n0() + str, this.f81070a.z().n(str), str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED + this.f81070a.z().i());
    }

    public fk.j3 f(String str) {
        return new fk.j3(this.f81070a.r0() + str, com.tencent.mm.plugin.appbrand.appcache.u9.p(this.f81070a.getRuntime(), str) + this.f81070a.q0(str));
    }

    public final boolean g(String str) {
        try {
            return "ad".equals(new JSONObject(str).optString("type"));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandWorkerContainer", e16, "[createWXLibWorker] get type fail", new Object[0]);
            return false;
        }
    }

    public final void h() {
        AtomicBoolean atomicBoolean = this.f81077h;
        if (atomicBoolean.get() || !this.f81078i.get() || this.f81070a.getRuntime() == null) {
            return;
        }
        ve1.b bVar = this.f81075f;
        if (bVar.f381223b != null) {
            atomicBoolean.set(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWorkerContainer", "dispatch OnWxConfigReady to worker %s", this.f81074e);
            fk.q0 engine = bVar.f381223b;
            kotlin.jvm.internal.o.g(engine, "engine");
            engine.d(String.format(Locale.ENGLISH, ";(function(global){if(typeof global.WXConfig==='undefined'){global.WXConfig={};};Object.assign(global.WXConfig, %s);})(this)", this.f81070a.k0()), new a(new n9$$a()));
            engine.d(String.format(Locale.US, ";(function(global){ if(global.WXConfig.preload) { %s; return true; } else { return false; }})(this);", com.tencent.mm.plugin.appbrand.jsapi.se.c("onWxConfigReady", "", 0, 0)), new a(new n9$$b()));
        }
    }

    @JavascriptInterface
    public void postMsgToWorker(int i16, String str) {
        fk.l3 l3Var = this.f81072c;
        fk.q0 q0Var = (fk.q0) l3Var.f230034b.get(Integer.valueOf(i16));
        if (q0Var == null) {
            return;
        }
        ((fk.a) q0Var.f230072b).h(new fk.g3(l3Var, q0Var, str), false);
    }

    @JavascriptInterface
    public void terminate(int i16) {
        fk.l3 l3Var = this.f81072c;
        fk.q0 q0Var = (fk.q0) l3Var.f230034b.remove(Integer.valueOf(i16));
        if (q0Var != null) {
            l3Var.e(i16, q0Var);
        }
    }
}
