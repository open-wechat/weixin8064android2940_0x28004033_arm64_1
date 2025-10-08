package com.tencent.mm.plugin.profile.ui.tab.observer;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.r;
import nh5.a;

/* loaded from: classes13.dex */
public class BizProfileExtraOperateObserver extends BaseBizProfileOperateObserver {
    @Override // com.tencent.mm.plugin.profile.ui.tab.observer.BaseBizProfileOperateObserver, lg3.a
    public boolean R(r rVar, d3 d3Var, boolean z16, int i16) {
        a.g(null, d3Var != null);
        String strH1 = d3Var.h1();
        boolean z17 = x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        a.g(null, strH1.length() > 0);
        a.g(null, rVar != null);
        return true;
    }
}
