package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f83332d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandInitConfigWC f83333e;

    public x2(String str, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f83332d = str;
        this.f83333e = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y2 y2Var = y2.f83335a;
        r4 r4VarA = y2.a(y2Var);
        String str = this.f83332d;
        String str2 = null;
        String strT = r4VarA.t(str, null);
        if (strT != null) {
            r4VarA.R(str);
            str2 = strT;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String strK = ym5.l.k(new String[]{str2, this.f83333e.f28806v, str, "3"}, ",");
        kotlin.jvm.internal.o.f(strK, "join(...)");
        y2.b(y2Var, strK);
    }
}
