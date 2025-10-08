package in3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f271238d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        long jBa = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_scan_crash_valid_duration_seconds, 604800L);
        Long lValueOf = Long.valueOf(jBa > 0 ? jBa : 604800L);
        m2.j("MicroMsg.ScanFileCrashManager", "crashProtect crashValidDuration: " + lValueOf.longValue(), null);
        return lValueOf;
    }
}
