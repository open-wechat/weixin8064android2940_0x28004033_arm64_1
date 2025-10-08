package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f63204d;

    public d0(e0 e0Var) {
        this.f63204d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f63204d;
        i40.f0 f0Var = e0Var.f63207b;
        if (f0Var != null) {
            f0Var.fail();
        }
        i iVar = e0Var.f63213h;
        Context context = e0Var.f63208c;
        Bundle bundle = e0Var.f63209d;
        boolean z16 = e0Var.f63210e;
        WxaLiteAppStartReport wxaLiteAppStartReport = e0Var.f63211f;
        LiteAppCenter.OpenExtraData openExtraData = e0Var.f63212g;
        i40.f0 f0Var2 = e0Var.f63207b;
        HashMap map = i.f63236q;
        iVar.ge(context, bundle, true, z16, wxaLiteAppStartReport, openExtraData, f0Var2);
    }
}
