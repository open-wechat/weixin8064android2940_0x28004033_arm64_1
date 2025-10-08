package sm3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.wechat.rtos.WeChatApi;
import eo.d0;
import java.io.File;
import vn.w0;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: k, reason: collision with root package name */
    public static final p f357531k = new p(null);

    /* renamed from: l, reason: collision with root package name */
    public static final oh5.g f357532l = oh5.h.a(o.f357526d);

    /* renamed from: a, reason: collision with root package name */
    public nm3.a f357533a;

    /* renamed from: b, reason: collision with root package name */
    public WeChatApi f357534b;

    /* renamed from: c, reason: collision with root package name */
    public e4 f357535c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f357536d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f357537e;

    /* renamed from: f, reason: collision with root package name */
    public q f357538f;

    /* renamed from: g, reason: collision with root package name */
    public r f357539g;

    /* renamed from: h, reason: collision with root package name */
    public s f357540h;

    /* renamed from: i, reason: collision with root package name */
    public String f357541i = "";

    /* renamed from: j, reason: collision with root package name */
    public boolean f357542j;

    public x() {
        m2.j("MicroMsg.Rtos.RtosWatchService", "init service", null);
        String strValueOf = String.valueOf(r4.G().getString("patch_id", ""));
        m2.j("MicroMsg.Rtos.RtosWatchService", "load so patchId".concat(strValueOf), null);
        rm3.m mVar = rm3.m.f347136a;
        String str = rm3.g.f347117a;
        d0.c(mVar.b("wechat_rtos_service", strValueOf));
        d0.o("wechat_rtos_service");
        m2.j("MicroMsg.Rtos.RtosWatchService", "finish load so", null);
    }

    public final synchronized void a() {
        nm3.d dVar;
        BroadcastReceiver broadcastReceiver;
        if (!this.f357536d) {
            m2.j("MicroMsg.Rtos.RtosWatchService", "already close", null);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchService", "onClose", null);
        e4 e4Var = this.f357535c;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f357535c = null;
        nm3.a aVar = this.f357533a;
        if (aVar != null) {
            nm3.d dVar2 = (nm3.d) aVar;
            m2.j("MicroMsg.Rtos.RtosBCChannel", "close", null);
            dVar2.b();
            dVar2.f312747f = 0L;
            m2.j("MicroMsg.Rtos.RtosBCChannel", "uninit", null);
            nm3.j jVar = dVar2.f312744c;
            if (jVar != null) {
                jVar.a();
            }
        }
        nm3.a aVar2 = this.f357533a;
        if (aVar2 != null && (broadcastReceiver = (dVar = (nm3.d) aVar2).f312752k) != null) {
            dVar.f312742a.unregisterReceiver(broadcastReceiver);
            dVar.f312752k = null;
        }
        this.f357533a = null;
        this.f357538f = null;
        this.f357539g = null;
        this.f357540h = null;
        this.f357536d = false;
        this.f357537e = false;
        this.f357542j = false;
        kv1.c.c(kv1.b.RTOS_SERVICE_DESTROY);
        m2.j("MicroMsg.Rtos.RtosWatchService", "onClose end", null);
    }

    public final synchronized void b() {
        if (this.f357536d) {
            m2.j("MicroMsg.Rtos.RtosWatchService", "already init", null);
            return;
        }
        this.f357536d = true;
        m2.j("MicroMsg.Rtos.RtosWatchService", "onInit", null);
        kv1.c.c(kv1.b.RTOS_SERVICE_CREATE);
        d();
        c();
        this.f357535c = new e4(Looper.getMainLooper(), (d4) new t(this), false);
        m2.j("MicroMsg.Rtos.RtosWatchService", "init done", null);
    }

    public final void c() {
        if (this.f357534b == null) {
            m2.j("MicroMsg.Rtos.RtosWatchService", "initAlita", null);
            WeChatApi weChatApi = new WeChatApi();
            this.f357534b = weChatApi;
            weChatApi.setCallback(new v(this));
            String strConcat = "RTOS_".concat(w0.k());
            String strA = z2.a(strConcat);
            m2.j("MicroMsg.Rtos.RtosWatchService", "rtosDeviceId = " + strConcat + " hw_device_id = " + strA, null);
            com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(a3.f181960a);
            boolean z16 = x8.K0(sVarB.d(".com.tencent.mm.debug.log.mmlog")) && x8.m1(sVarB.a(".com.tencent.mm.debug.test.uploadLog"), false);
            String strH0 = vj0.b.h0();
            m2.j("MicroMsg.Rtos.RtosWatchService", "xlog_path = " + strH0, null);
            pm3.g gVar = new pm3.g();
            gVar.f328902e = "";
            gVar.f328901d = "";
            gVar.f328912r = "";
            gVar.f328913s = "";
            String absolutePath = a3.f181960a.getCacheDir().getAbsolutePath();
            String absolutePath2 = a3.f181960a.getFilesDir().getAbsolutePath();
            m2.j("MicroMsg.Rtos.RtosWatchService", "alita dir " + absolutePath2 + ' ' + absolutePath, null);
            gVar.f328902e = absolutePath;
            gVar.f328901d = absolutePath2;
            String externalStorageState = Environment.getExternalStorageState();
            if (kotlin.jvm.internal.o.b("mounted", externalStorageState) || kotlin.jvm.internal.o.b("mounted_ro", externalStorageState)) {
                File externalFilesDir = a3.f181960a.getExternalFilesDir("");
                File externalCacheDir = a3.f181960a.getExternalCacheDir();
                m2.j("MicroMsg.Rtos.RtosWatchService", "external " + externalFilesDir + ' ' + externalCacheDir, null);
                if (externalFilesDir != null && externalCacheDir != null) {
                    gVar.f328912r = externalFilesDir.getAbsolutePath();
                    gVar.f328913s = externalCacheDir.getAbsolutePath();
                }
            }
            gVar.f328914t = strH0;
            gVar.f328903f = strA;
            gVar.f328904g = "RtosWatch";
            gVar.f328905h = Build.BRAND;
            gVar.f328906i = w0.m();
            gVar.f328907m = Build.VERSION.RELEASE;
            gVar.f328908n = 0;
            gVar.f328909o = z16;
            gVar.f328910p = true;
            m2.j("MicroMsg.Rtos.RtosWatchService", "begin start alita, isLogcatOpen " + z16, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            WeChatApi weChatApi2 = this.f357534b;
            if (weChatApi2 != null) {
                weChatApi2.start(gVar.toByteArray());
            }
            m2.j("MicroMsg.Rtos.RtosWatchService", "initAlita end, consume " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        }
    }

    public final void d() {
        if (this.f357533a == null) {
            m2.j("MicroMsg.Rtos.RtosWatchService", "initChannel", null);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            nm3.d dVar = new nm3.d(context);
            this.f357533a = dVar;
            dVar.f312746e = new w(this);
            m2.j("MicroMsg.Rtos.RtosWatchService", "initChannel end", null);
        }
    }
}
