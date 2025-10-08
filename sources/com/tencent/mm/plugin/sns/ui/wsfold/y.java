package com.tencent.mm.plugin.sns.ui.wsfold;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes4.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUIV3 f161596d;

    public y(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3) {
        this.f161596d = snsWsFoldDetailUIV3;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$initActionBar$2");
        kotlin.jvm.internal.o.g(it, "it");
        SnsMethodCalculate.markStartTimeMs("reportWsFoldSettingBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportWsFoldSettingBtn >> ".concat("view_clk"), null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("sns_3_dot", "view_clk", ph5.q0.f327432d, 33050);
        SnsMethodCalculate.markEndTimeMs("reportWsFoldSettingBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        int i16 = SnsWsFoldDetailUIV3.f161479f;
        SnsMethodCalculate.markStartTimeMs("access$setupBottomSheet", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3 = this.f161596d;
        snsWsFoldDetailUIV3.getClass();
        SnsMethodCalculate.markStartTimeMs("setupBottomSheet", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        i1 i1Var = new i1((Context) snsWsFoldDetailUIV3.getContext(), 1, false);
        i1Var.f198461i = new a0(snsWsFoldDetailUIV3);
        i1Var.A = b0.f161483a;
        i1Var.f198469q = new f0(snsWsFoldDetailUIV3);
        SnsMethodCalculate.markEndTimeMs("setupBottomSheet", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsMethodCalculate.markEndTimeMs("access$setupBottomSheet", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        i1Var.u();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$initActionBar$2");
        return true;
    }
}
