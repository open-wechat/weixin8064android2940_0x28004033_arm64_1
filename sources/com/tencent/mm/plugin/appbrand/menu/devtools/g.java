package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f80941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f80943f;

    public g(j jVar, h7 h7Var, String str, Context context) {
        this.f80941d = h7Var;
        this.f80942e = str;
        this.f80943f = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.a(1, R.string.f46008j3);
        g4Var.a(2, R.string.f46005j0);
        g4Var.a(7, R.string.f46007j2);
        g4Var.a(9, R.string.f46003iy);
        StringBuilder sb6 = new StringBuilder("appID: ");
        h7 h7Var = this.f80941d;
        sb6.append(h7Var.getAppId());
        g4Var.f(3, sb6.toString());
        g4Var.f(8, "username: " + h7Var.T1().a0().f28810x);
        String str = this.f80942e;
        if (x8.K0(str)) {
            str = "UNKNOWN PROCESS NAME";
        }
        g4Var.f(5, str);
        g4Var.f(6, this.f80943f.getString(R.string.f46004iz) + String.format("(cur:%b)", Boolean.valueOf(com.tencent.mm.plugin.appbrand.task.d.a())));
        g4Var.f(10, "JAVA ASSERT");
        g4Var.f(11, "JNI ASSERT");
        g4Var.f(13, "ANR ASSERT");
        g4Var.f(12, "Watch Dog Memory Report");
    }
}
