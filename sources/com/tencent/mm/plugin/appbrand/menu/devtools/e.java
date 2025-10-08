package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import h21.s0;
import java.util.HashMap;
import tw4.t4;

/* loaded from: classes6.dex */
public final class e implements t4 {

    /* renamed from: d */
    public final /* synthetic */ String f80936d;

    /* renamed from: e */
    public final /* synthetic */ Context f80937e;

    /* renamed from: f */
    public final /* synthetic */ h7 f80938f;

    public e(String str, Context context, h7 h7Var) {
        this.f80936d = str;
        this.f80937e = context;
        this.f80938f = h7Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            m2.j("MicroMsg.SecondaryMenuDelegateAudits", "open Audits auto next time, finish", null);
            String str = this.f80936d;
            r4 r4Var = s0.f258367a;
            s0.f258367a.putBoolean(str + "ENABLE_AUDITS_FLAG", true);
            String string = this.f80937e.getString(R.string.gmz);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ah0.v.V(new d(this.f80937e, string, this.f80938f));
            return;
        }
        if (itemId != 2) {
            return;
        }
        m2.j("MicroMsg.SecondaryMenuDelegateAudits", "open Audits immediately", null);
        com.tencent.mm.plugin.appbrand.performance.m.d();
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f80938f.T1().f70473p;
        if (c0Var == null) {
            m2.s("MicroMsg.EventOnGameAuditsStateChange", "service is null", null);
        } else {
            HashMap map = new HashMap();
            map.put("state", 0);
            k61.b bVar = new k61.b();
            bVar.t(map);
            bVar.u(c0Var);
            bVar.m();
        }
        this.f80938f.T1().J2();
    }
}
