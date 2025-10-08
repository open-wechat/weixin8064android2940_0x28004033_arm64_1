package in3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f271237d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_scan_crash_protect_enable, 1) == 1);
        m2.j("MicroMsg.ScanFileCrashManager", "crashProtect enable: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
