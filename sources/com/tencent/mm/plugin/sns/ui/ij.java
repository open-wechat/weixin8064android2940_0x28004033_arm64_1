package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ij implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f158828d;

    public ij(SnsMsgUI snsMsgUI) {
        this.f158828d = snsMsgUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onItemLongClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$11");
        SnsMsgUI snsMsgUI = this.f158828d;
        if (i16 < snsMsgUI.f157494e.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsMsgUI", "on header view long click, ignore", null);
            SnsMethodCalculate.markEndTimeMs("onItemLongClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$11");
            return true;
        }
        o55.r rVar = new o55.r(snsMsgUI);
        SnsMsgUI snsMsgUI2 = this.f158828d;
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        tw4.t4 t4Var = snsMsgUI2.L;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        rVar.g(view, i16, j16, snsMsgUI2, t4Var, SnsMsgUI.L6(snsMsgUI)[0], SnsMsgUI.L6(snsMsgUI)[1]);
        SnsMethodCalculate.markEndTimeMs("onItemLongClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$11");
        return true;
    }
}
