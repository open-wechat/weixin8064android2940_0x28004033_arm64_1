package lc5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.w1;
import rg0.j1;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f297475a;

    static {
        new b(null);
        try {
            boolean zA = j1.a();
            if (zA && f297475a == null) {
                f297475a = r4.H(w1.s() + "_scan_cost_mmkv");
            }
            m2.j("MicroMsg.ScanCostManager", "initMMKV %s, mmkv: %s", Boolean.valueOf(zA), f297475a);
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCostManager", e16, "checkInitMMKV exception", new Object[0]);
        }
    }
}
