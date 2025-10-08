package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f83328d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f83329e;

    public w2(String str, kotlin.jvm.internal.h0 h0Var) {
        this.f83328d = str;
        this.f83329e = h0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        y2 y2Var = y2.f83335a;
        r4 r4VarA = y2.a(y2Var);
        kotlin.jvm.internal.h0 h0Var = this.f83329e;
        String str = (String) h0Var.f292782d;
        String str2 = this.f83328d;
        r4VarA.A(str2, str);
        String strK = ym5.l.k(new String[]{h0Var.f292782d, "", str2, "1"}, ",");
        kotlin.jvm.internal.o.f(strK, "join(...)");
        y2.b(y2Var, strK);
    }
}
