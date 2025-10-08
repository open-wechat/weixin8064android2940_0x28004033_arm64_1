package com.tencent.mm.feature.performance;

import android.content.Context;
import com.tencent.matrix.trace.tracer.StackTracer;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

@cv4.b
/* loaded from: classes11.dex */
public class t4 extends bv4.w implements c70.k3 {

    /* renamed from: d */
    public StackTracer f63789d;

    /* renamed from: e */
    public final DateFormat f63790e = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.CHINA);

    /* renamed from: f */
    public long f63791f = 0;

    /* renamed from: g */
    public final boolean f63792g = true;

    /* renamed from: h */
    public final boolean f63793h;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t4() {
        /*
            r3 = this;
            r3.<init>()
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd-HH-mm-ss"
            java.util.Locale r2 = java.util.Locale.CHINA
            r0.<init>(r1, r2)
            r3.f63790e = r0
            r0 = 0
            r3.f63791f = r0
            r0 = 1
            r3.f63792g = r0
            boolean r1 = com.tencent.mm.sdk.platformtools.z.f182626k
            if (r1 == 0) goto L23
            int r1 = tq4.lf.f366620a
            boolean r1 = vn.w0.q()
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = 0
        L24:
            r3.f63793h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.t4.<init>():void");
    }

    public String aa(float f16) throws Throwable {
        StackTracer stackTracer = this.f63789d;
        if (stackTracer != null && stackTracer.f346037d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f63791f < TimeUnit.MINUTES.toMillis(1L)) {
                return null;
            }
            TimeUnit timeUnit = TimeUnit.DAYS;
            int iN = com.tencent.mm.sdk.platformtools.r4.G().p("stack_tracer_last_dumped_date", 0L) == jCurrentTimeMillis / timeUnit.toMillis(1L) ? com.tencent.mm.sdk.platformtools.r4.G().n("stack_tracer_today_dumped_count", 0) : 0;
            if (iN >= 20 || Math.random() > f16) {
                return null;
            }
            String strB = q7.b("stackTrace");
            if (!w6.k(strB)) {
                w6.v(strB);
            }
            String str = String.format(Locale.CHINESE, "%s/%s_%s.trace", strB, this.f63790e.format(new Date(jCurrentTimeMillis)), com.tencent.mm.sdk.platformtools.z.f182622g);
            boolean zK = this.f63789d.k(str);
            str = zK ? str : null;
            if (zK && this.f63792g) {
                str = str + ".zip";
                rj.x.a(new r6(z7.a(str)), true, str);
            }
            if (str != null) {
                com.tencent.mm.sdk.platformtools.m2.j("StackTraceDumper", "Trace file dumped, filePath = %s", str);
                this.f63791f = jCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.r4.G().y("stack_tracer_last_dumped_date", jCurrentTimeMillis / timeUnit.toMillis(1L));
                com.tencent.mm.sdk.platformtools.r4.G().x("stack_tracer_today_dumped_count", iN + 1);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("StackTraceDumper", "Trace file dump failed, filePath = %s", str);
            }
        }
        return str;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        int i16;
        super.onCreate(context);
        if (this.f63793h) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            boolean z16 = false;
            int iB = pg.a.b("clicfg_stack_tracer_enable_type", 0);
            if (iB > 100 || (iB > 0 && (i16 = rg0.m.i()) != 0 && Math.abs((i16 ^ com.tencent.mm.sdk.platformtools.z.f182623h) ^ ((int) System.nanoTime())) % 100 < iB)) {
                z16 = true;
            }
            if (z16 && this.f63793h) {
                StackTracer stackTracer = this.f63789d;
                if (stackTracer == null || !stackTracer.f346037d) {
                    StackTracer stackTracer2 = new StackTracer(1048576, 10000L);
                    this.f63789d = stackTracer2;
                    stackTracer2.g();
                }
            }
        }
    }
}
