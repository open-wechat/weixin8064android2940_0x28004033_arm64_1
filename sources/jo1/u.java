package jo1;

import android.content.Context;
import android.content.IntentFilter;
import bv4.n0;
import com.tencent.matrix.trace.tracer.FileHookTracer;
import com.tencent.mm.feature.performance.adpf.s0;
import com.tencent.mm.feature.performance.adpf.x1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.clean.model.SubCoreClean$CalcWxCallback;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.e7;
import com.tencent.mm.vfs.w6;
import io1.h1;
import io1.i1;
import io1.l0;
import io1.p0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import p53.t0;
import rg0.j1;
import vl1.a0;
import vl1.m0;
import vl1.x;

@cv4.b
/* loaded from: classes10.dex */
public class u extends bv4.w {

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f281605i = nl.k.f312585y.h();

    /* renamed from: d, reason: collision with root package name */
    public c70.d f281606d = null;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f281607e = new long[5];

    /* renamed from: f, reason: collision with root package name */
    public final n f281608f = new o(this);

    /* renamed from: g, reason: collision with root package name */
    public final n f281609g = new q(this);

    /* renamed from: h, reason: collision with root package name */
    public final n f281610h = new r(this);

    public static synchronized u aa() {
        return (u) n0.c(u.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        super.onAccountInitialized(context);
        m2.j("MicroMsg.SubCoreClean", "summerclean onAccountPostReset updated", null);
        so4.b.b(new a(), "//clean");
        x xVar = x.f384279a;
        Context context2 = a3.f181960a;
        x.f384283e = new vl1.e();
        if (!a0.f384210b) {
            vl1.e eVar = x.f384283e;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            context2.registerReceiver(eVar, intentFilter);
        }
        synchronized (p0.f271627a) {
            r4 r4VarE = r4.E("mmkv_convert_to_wxam", j1.b().h(), 1);
            long j16 = r4VarE.getLong("mmkv_convert_to_wxam_no_report_count", 0L);
            if (j16 > 0) {
                long j17 = r4VarE.getLong("mmkv_convert_to_wxam_no_report_size", 0L);
                long j18 = r4VarE.getLong("mmkv_convert_to_wxam_no_report_jpg_size", 0L);
                long j19 = r4VarE.getLong("mmkv_convert_to_wxam_no_report_wxam_size", 0L);
                m2.j("MicroMsg.OptimizeC2CFilesService", "rescueConvertWxamError, Report kill, noReportCount = " + j16 + ", noReportSize = " + j17 + ", noReportJpgSize = " + j18 + ", noReportWxamSize = " + j19, null);
                ql3.f.INSTANCE.c(26980, 1000, Long.valueOf(j16), Long.valueOf(j17), "killed", "", 0, "", 0, Long.valueOf(j18), Long.valueOf(j19));
                r4VarE.remove("mmkv_convert_to_wxam_no_report_count");
                r4VarE.remove("mmkv_convert_to_wxam_no_report_size");
                r4VarE.remove("mmkv_convert_to_wxam_no_report_jpg_size");
                r4VarE.remove("mmkv_convert_to_wxam_no_report_wxam_size");
            }
            c2.ya();
            String[] strArrB = r4VarE.b();
            kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
            for (String str : strArrB) {
                if (r4VarE.getBoolean(str, false)) {
                    bv4.m mVarC = n0.c(t0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    String strZ2 = t0.Z2((t0) mVarC, null, v55.w.f378981f, str, "", "", false, false, 64, null);
                    m2.j("MicroMsg.OptimizeC2CFilesService", "rescueConvertWxamError, bigFullPath = " + strZ2, null);
                    if (w6.k(strZ2)) {
                        w6.h(strZ2 + "_bk");
                        w6.h(strZ2 + "_wxam_bk");
                        r4VarE.remove(str);
                    }
                }
            }
        }
        synchronized (p0.f271627a) {
            r4 r4VarE2 = r4.E("mmkv_convert_to_wxam", j1.b().h(), 1);
            long j26 = r4VarE2.getLong("mmkv_convert_to_wxam_no_report_count", 0L);
            if (j26 > 0) {
                long j27 = r4VarE2.getLong("mmkv_convert_to_h265_no_report_count", 0L);
                long j28 = r4VarE2.getLong("mmkv_convert_to_h265_no_report_h264_size", 0L);
                long j29 = r4VarE2.getLong("mmkv_convert_to_h265_no_report_h265_size", 0L);
                m2.j("MicroMsg.OptimizeC2CFilesService", "rescueConvertH265Error, Report kill, noReportCount = " + j26 + ", noReportSize = " + j27 + ", noReportH264Size = " + j28 + ", noReportH265Size = " + j29, null);
                ql3.f.INSTANCE.c(26980, 2000, Long.valueOf(j26), Long.valueOf(j27), "killed", "", 0, "", 0, Long.valueOf(j28), Long.valueOf(j29));
                r4VarE2.remove("mmkv_convert_to_wxam_no_report_count");
                r4VarE2.remove("mmkv_convert_to_wxam_no_report_size");
                r4VarE2.remove("mmkv_convert_to_wxam_no_report_jpg_size");
                r4VarE2.remove("mmkv_convert_to_wxam_no_report_wxam_size");
            }
            String[] strArrB2 = r4VarE2.b();
            kotlin.jvm.internal.o.f(strArrB2, "allKeys(...)");
            for (String str2 : strArrB2) {
                if (r4VarE2.getBoolean(str2, false)) {
                    w6.h(str2);
                }
            }
        }
        m2.j("MicroMsg.VFSExpireCallbackManager", "reportExpireOriginC2CMedia", null);
        e7 e7Var = e7.f199597a;
        e7Var.b("c2c_origin_image", new h1());
        e7Var.b("c2c_origin_video", new i1());
        try {
            l0.f271564a.m();
        } catch (Throwable th6) {
            m2.e("MicroMsg.CalcWxNewService", "tryToResumeCompressMediaTaskAsync error, msg = " + th6.getMessage(), null);
        }
        if (r4.G().getBoolean("LinkifyError", false)) {
            m0.f384259a.i();
        }
        if (r4.G().getBoolean("DownloadMigrationError", false)) {
            m0.f384259a.h();
        }
        if (io1.m.f271586a.l()) {
            if (vs4.c.a()) {
                z16 = true;
            } else {
                String str3 = z.f182616a;
                z16 = false;
            }
            if (z16 || hi5.e.f262034d.d(1000) != 0) {
                r4 r4VarE3 = r4.E(io1.m.f271601p, j1.b().h(), 1);
                r4 r4VarE4 = r4.E(io1.m.f271602q, j1.b().h(), 1);
                String strH = j1.u().h();
                m2.j("MicroMsg.C2CWildFileCleaner", "onFileOpen, start, accountPath = " + strH, null);
                kotlin.jvm.internal.o.d(strH);
                String strL0 = wk5.n0.l0(strH, "com.tencent.mm", strH);
                FileHookTracer fileHookTracer = new FileHookTracer();
                FileHookTracer.f34416f = strL0;
                FileHookTracer.f34417g = new String[]{"libbbcr11.so", "libbvv5yde.so", "libkxqpplatform.so", "libe7inxj6bn2lm.so", "libglr1cs.so", "libq4uey6gtlcih5.so"};
                FileHookTracer.f34415e = new io1.g(r4VarE3, r4VarE4);
                fileHookTracer.d();
            } else {
                m2.j("MicroMsg.C2CWildFileCleaner", "checkNewWildFileFromMMKV not this time", null);
            }
        } else {
            m2.j("MicroMsg.C2CWildFileCleaner", "hookFile, expt false return", null);
        }
        if (f281605i) {
            this.f281606d = new SubCoreClean$CalcWxCallback();
            ((s0) ((c70.f) n0.c(c70.f.class))).ga(this.f281606d);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        Object next;
        m2.j("MicroMsg.SubCoreClean", "summerclean onAccountRelease", null);
        this.f281608f.a(true);
        this.f281609g.a(true);
        this.f281610h.a(true);
        x xVar = x.f384279a;
        vl1.e eVar = x.f384283e;
        if (eVar != null) {
            if (!a0.f384210b) {
                a3.f181960a.unregisterReceiver(eVar);
            }
            eVar.a();
        }
        if (this.f281606d != null) {
            c70.f fVar = (c70.f) n0.c(c70.f.class);
            c70.d callback = this.f281606d;
            s0 s0Var = (s0) fVar;
            s0Var.getClass();
            kotlin.jvm.internal.o.g(callback, "callback");
            Iterator it = x1.f63562f.a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((x1) next).b(callback)) {
                        break;
                    }
                }
            }
            x1 x1Var = (x1) next;
            kotlin.jvm.internal.o.d(x1Var);
            x1Var.i(callback);
            if (x1Var.j() == 0) {
                x1Var.h();
                x1.f63562f.a().remove(x1Var);
            }
            s0Var.da();
            this.f281606d = null;
        }
        so4.b.c("//clean");
    }
}
