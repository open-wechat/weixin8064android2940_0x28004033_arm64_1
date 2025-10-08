package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes6.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f131516d;

    /* renamed from: e */
    public final /* synthetic */ s f131517e;

    public r(s sVar, String str) {
        this.f131517e = sVar;
        this.f131516d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/page/GameWebActionBar$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        s sVar = this.f131517e;
        String strH = ((rj1.f0) uVar).h(sVar.f131520d.Q);
        Bundle bundle = new Bundle();
        bundle.putString("userName", sVar.f131520d.Q);
        bundle.putString("exportId", strH);
        bundle.putString("byPass", sVar.f131520d.U);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, t.class, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23044, 2, sVar.f131520d.Q, 0, 0, strH, Integer.valueOf(((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).i(sVar.f131520d.Q)), 2, this.f131516d, Integer.valueOf(sVar.f131520d.S));
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/page/GameWebActionBar$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
