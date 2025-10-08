package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.plugin.appbrand.jsruntime.f2;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public final class c0 implements z {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f83084a = new c0();

    @Override // com.tencent.mm.plugin.appbrand.report.quality.z
    public final boolean isEnable() {
        if (f2.f79071a.b()) {
            return XWalkEnvironment.o() && XWalkEnvironment.f(1043);
        }
        return false;
    }
}
