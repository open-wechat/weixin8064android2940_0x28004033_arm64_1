package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.pointers.PInt;
import java.util.Locale;
import wq4.b07;

/* loaded from: classes8.dex */
public class j4 extends gt4.c {

    /* renamed from: d */
    public final /* synthetic */ o4 f71212d;

    public j4(o4 o4Var) {
        this.f71212d = o4Var;
    }

    @Override // gt4.c
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LibIncrementalTestCase[incremental]", "DownloadMockLibInfo enter", null);
        b07 b07Var = new b07();
        Locale locale = Locale.US;
        String str = o4.f71302o;
        o4 o4Var = this.f71212d;
        b07Var.f395218d = String.format(locale, str, Integer.valueOf(o4Var.f71303g));
        b07Var.f395220f = o4Var.f71303g;
        b07Var.f395219e = o4Var.f71304h;
        b07Var.f395222h = 1;
        if (h7.f71175c) {
            y6.f71673a.b(b07Var, new PInt());
        } else {
            com.tencent.mm.plugin.appbrand.app.h9.ga().j(b07Var, new PInt());
        }
        l3.f71249a.run();
        da.c("@LibraryAppId", 0, b07Var.f395220f, b07Var.f395218d, null, new i4(this));
    }
}
