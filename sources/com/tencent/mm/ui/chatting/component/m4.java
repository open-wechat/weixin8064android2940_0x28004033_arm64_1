package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.wework.api.IWWAPI;
import com.tencent.wework.api.WWAPIFactory;

/* loaded from: classes7.dex */
public class m4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ l4 f187767d;

    public m4(l4 l4Var) {
        this.f187767d = l4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.a(0, R.string.h0q);
        g4Var.a(1, R.string.h0r);
        l4 l4Var = this.f187767d;
        Activity activityG = l4Var.f187712d.f186947d.g();
        IWWAPI.WWAppType wWAppType = IWWAPI.WWAppType.WwAppTypeWxwork;
        boolean zH = com.tencent.mm.ui.chatting.dc.h(activityG, wWAppType);
        e5 e5Var = l4Var.f187712d;
        if (zH && !com.tencent.mm.ui.chatting.dc.k()) {
            Activity activityG2 = e5Var.f186947d.g();
            Activity activityG3 = e5Var.f186947d.g();
            IWWAPI iwwapiA = WWAPIFactory.a(activityG3);
            String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
            g4Var.f(2, activityG2.getString(R.string.h0s, !ga5.a.f236988a.a() ? activityG3.getString(R.string.l_7) : iwwapiA.d(wWAppType)));
        }
        Activity activityG4 = e5Var.f186947d.g();
        IWWAPI.WWAppType wWAppType2 = IWWAPI.WWAppType.WwAppTypeLocal;
        if (!com.tencent.mm.ui.chatting.dc.h(activityG4, wWAppType2) || com.tencent.mm.ui.chatting.dc.j()) {
            return;
        }
        Activity activityG5 = e5Var.f186947d.g();
        Activity activityG6 = e5Var.f186947d.g();
        IWWAPI iwwapiA2 = WWAPIFactory.a(activityG6);
        String str2 = com.tencent.mm.sdk.platformtools.d9.f182035a;
        g4Var.f(3, activityG5.getString(R.string.h0s, !ga5.a.f236988a.a() ? activityG6.getString(R.string.l_7) : iwwapiA2.d(wWAppType2)));
    }
}
