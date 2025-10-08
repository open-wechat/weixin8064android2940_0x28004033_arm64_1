package b43;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a */
    public static final w0 f11921a = new w0();

    public final boolean a(s0 s0Var) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        String str;
        kotlin.jvm.internal.o.g(s0Var, "switch");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = vs4.c.a();
        boolean z17 = s0Var.f11907a;
        iw1.b0 b0Var = s0Var.f11908b;
        if (b0Var != null) {
            boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(b0Var, z17 ? 1 : 0) == 1);
        } else {
            boolValueOf = null;
        }
        Boolean boolValueOf2 = (!zA || (str = s0Var.f11909c) == null) ? null : Boolean.valueOf(r4.H("MagicBrushDebugStorage").getBoolean("MagicBrushTestSwitch_".concat(str), z17));
        if (boolValueOf2 != null) {
            boolValueOf2.booleanValue();
            zBooleanValue = boolValueOf2.booleanValue();
        } else if (boolValueOf != null) {
            boolValueOf.booleanValue();
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = z17 ? 1 : 0;
        }
        m2.j("MicroMsg.MagicBrushInternalSwitchMgr", "hy: try get switch " + s0Var + " result is " + zBooleanValue + " using " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ": abtest " + boolValueOf + " local " + boolValueOf2 + " hasDebugger " + zA + " default " + z17, null);
        return zBooleanValue;
    }
}
