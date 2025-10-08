package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class ap implements zw.i {

    /* renamed from: a */
    public final /* synthetic */ SnsTagDetailUI f158032a;

    public ap(SnsTagDetailUI snsTagDetailUI) {
        this.f158032a = snsTagDetailUI;
    }

    @Override // zw.i
    public boolean a(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemLongClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$4");
        zw.f fVar = this.f158032a.f157658g.L;
        if (fVar != null) {
            ((xp4.t1) fVar).f426119f.a(i16);
        }
        SnsMethodCalculate.markEndTimeMs("onItemLongClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$4");
        return true;
    }
}
