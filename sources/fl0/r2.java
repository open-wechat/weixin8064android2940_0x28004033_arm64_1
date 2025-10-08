package fl0;

import android.os.health.HealthStats;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final r2 f231165a = new r2();

    /* renamed from: b, reason: collision with root package name */
    public static HealthStats f231166b;

    public final void a(String str, long j16, long j17, long j18, long j19) {
        if (nl.o.h(false, 1, null)) {
            long j26 = j17 - j16;
            long j27 = j18 > 0 ? j19 - j18 : -1L;
            if (wg.t.f391875k == null) {
                synchronized ("Matrix.battery.LifeCycle") {
                    if (wg.t.f391875k == null) {
                        throw new IllegalStateException("Call #init() first!".toString());
                    }
                }
            }
            wg.t tVar = wg.t.f391875k;
            kotlin.jvm.internal.o.d(tVar);
            wg.c cVarC = tVar.c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reset-tolerance", 600000);
            linkedHashMap.put("reset-charging", Boolean.valueOf(cVarC.d()));
            linkedHashMap.put("reset-percentage", Integer.valueOf(cVarC.b()));
            long j28 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            long j29 = j16 / j28;
            linkedHashMap.put("reset-battery-min", Long.valueOf(j29));
            linkedHashMap.put("reset-duration-min", Long.valueOf(j18 > 0 ? (System.currentTimeMillis() - j18) / j28 : -1L));
            linkedHashMap.put("reset-time-load", Long.valueOf(j27 > 0 ? fi5.d.c((j27 * 100.0f) / j16) : -1L));
            zn.a.a(1, "errHealthStats", null, linkedHashMap, str, (j26 / j28) + "min", (j17 / j28) + "min", j29 + "min");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x087c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.os.health.HealthStats r85) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2869
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.r2.b(android.os.health.HealthStats):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015e A[Catch: all -> 0x0203, TryCatch #0 {, blocks: (B:10:0x002f, B:12:0x0033, B:18:0x006c, B:22:0x007e, B:26:0x009b, B:28:0x00b3, B:30:0x00d4, B:34:0x00dc, B:36:0x00f1, B:38:0x011a, B:51:0x013c, B:59:0x015e, B:61:0x01ae, B:63:0x01b4, B:65:0x01c7, B:66:0x01d8, B:67:0x01df, B:70:0x01ff, B:60:0x0191, B:68:0x01e0), top: B:77:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0191 A[Catch: all -> 0x0203, TryCatch #0 {, blocks: (B:10:0x002f, B:12:0x0033, B:18:0x006c, B:22:0x007e, B:26:0x009b, B:28:0x00b3, B:30:0x00d4, B:34:0x00dc, B:36:0x00f1, B:38:0x011a, B:51:0x013c, B:59:0x015e, B:61:0x01ae, B:63:0x01b4, B:65:0x01c7, B:66:0x01d8, B:67:0x01df, B:70:0x01ff, B:60:0x0191, B:68:0x01e0), top: B:77:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b4 A[Catch: all -> 0x0203, TryCatch #0 {, blocks: (B:10:0x002f, B:12:0x0033, B:18:0x006c, B:22:0x007e, B:26:0x009b, B:28:0x00b3, B:30:0x00d4, B:34:0x00dc, B:36:0x00f1, B:38:0x011a, B:51:0x013c, B:59:0x015e, B:61:0x01ae, B:63:0x01b4, B:65:0x01c7, B:66:0x01d8, B:67:0x01df, B:70:0x01ff, B:60:0x0191, B:68:0x01e0), top: B:77:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.r2.c(java.lang.Object):void");
    }
}
