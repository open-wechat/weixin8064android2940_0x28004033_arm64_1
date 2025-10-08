package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.autogen.mmdata.rpt.AndroidWAServiceLibSnapshotQualityStruct;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.NoSuchElementException;
import tq4.lf;

/* loaded from: classes8.dex */
public final class q2 {

    /* renamed from: a, reason: collision with root package name */
    public static final q2 f85560a = new q2();

    public final boolean a() {
        int i16;
        int i17;
        int i18 = lf.f366626g;
        wk5.a.a(16);
        String string = Integer.toString(i18, 16);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
        r4 r4VarA = k0Var.a();
        String string2 = r4VarA != null ? r4VarA.getString("WxaCommLibV8Snapshot#BlockClientVersion", "") : null;
        String str = string2 != null ? string2 : "";
        k2 k2Var = k2.f85501a;
        k2Var.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotPreConditions", "needBlock, curClientVersion: " + string + ", blockClientVersion: " + str, null);
        }
        if (!k2Var.b() && kotlin.jvm.internal.o.b(string, str)) {
            return true;
        }
        j1 j1Var = j1.f85489a;
        String[] strArr = j1.f85491c;
        if (strArr.length == 0) {
            throw new NoSuchElementException();
        }
        String str2 = strArr[0];
        r4 r4VarA2 = k0Var.a();
        if (r4VarA2 != null) {
            i16 = r4VarA2.getInt("V8ConsecutiveCrash#Count_" + str2, 0);
        } else {
            i16 = 0;
        }
        ph5.x0 it = new ji5.k(1, strArr.length - 1).iterator();
        while (((ji5.j) it).f280347f) {
            String str3 = strArr[it.b()];
            r4 r4VarA3 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
            if (r4VarA3 != null) {
                i17 = r4VarA3.getInt("V8ConsecutiveCrash#Count_" + str3, 0);
            } else {
                i17 = 0;
            }
            if (i16 < i17) {
                i16 = i17;
            }
        }
        k2 k2Var2 = k2.f85501a;
        k2Var2.getClass();
        boolean z16 = k2.f85503c;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotPreConditions", "needBlock, v8ConsecutiveCrashCount: " + i16, null);
        }
        if (!k2Var2.b()) {
            k2Var2.getClass();
            if (k2.f85514n <= i16) {
                r4 r4VarA4 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
                if (r4VarA4 != null) {
                    r4VarA4.A("WxaCommLibV8Snapshot#BlockClientVersion", string);
                }
                j1 j1Var2 = j1.f85489a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8CrashMonitor", "reset", null);
                j1Var2.b(0);
                j3 j3Var = j3.f85495a;
                k2Var2.getClass();
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onSnapshotBlock, snapshotTotalExceptionCount: -1, v8ConsecutiveCrashCount: " + i16, null);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1923, 0);
                if (j3Var.b()) {
                    AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
                    androidWAServiceLibSnapshotQualityStruct.f52445d = 1;
                    androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
                    androidWAServiceLibSnapshotQualityStruct.p(String.valueOf(-1));
                    androidWAServiceLibSnapshotQualityStruct.q(String.valueOf(i16));
                    androidWAServiceLibSnapshotQualityStruct.k();
                }
                return true;
            }
        }
        return false;
    }
}
