package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f186456d;

    /* renamed from: e */
    public final /* synthetic */ LiveBizSessionTipsBar f186457e;

    public c9(LiveBizSessionTipsBar liveBizSessionTipsBar, int i16) {
        this.f186457e = liveBizSessionTipsBar;
        this.f186456d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LiveBizSessionTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiveBizSessionTipsBar liveBizSessionTipsBar = this.f186457e;
        nx4.c cVar = liveBizSessionTipsBar.f185294e;
        if (cVar != null) {
            liveBizSessionTipsBar.f185296g = cVar.v();
        }
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        String strE = zVar.e(liveBizSessionTipsBar.f185296g);
        String str = liveBizSessionTipsBar.f185296g;
        int iO = str == null ? 0 : com.tencent.mm.pluginsdk.model.z.f179184c.o("live_scene-".concat(str), 0);
        int i16 = com.tencent.mm.storage.i1.f183472b;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(23044, 2, liveBizSessionTipsBar.f185296g, Integer.valueOf(this.f186456d), Integer.valueOf(i16), strE, Integer.valueOf(iO), 0, "");
        zVar.o(liveBizSessionTipsBar.f185294e.g(), liveBizSessionTipsBar.f185296g, strE, null, 4, iO, null, null, null, null, null, null, null);
        g0Var.c(15721, liveBizSessionTipsBar.f185296g, 0L, 26, Integer.valueOf((int) (System.currentTimeMillis() / 1000)), Integer.valueOf(com.tencent.mm.storage.i1.f183472b));
        ie0.a.h(this, "com/tencent/mm/ui/LiveBizSessionTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
