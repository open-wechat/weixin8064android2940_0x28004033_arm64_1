package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f83325d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandInitConfigWC f83326e;

    public v2(String str, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f83325d = str;
        this.f83326e = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y2 y2Var = y2.f83335a;
        r4 r4VarA = y2.a(y2Var);
        String str = this.f83325d;
        String str2 = null;
        String strT = r4VarA.t(str, null);
        if (strT != null) {
            r4VarA.R(str);
            str2 = strT;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String strK = ym5.l.k(new String[]{str2, this.f83326e.f28806v, str, "2"}, ",");
        kotlin.jvm.internal.o.f(strK, "join(...)");
        y2.b(y2Var, strK);
    }
}
