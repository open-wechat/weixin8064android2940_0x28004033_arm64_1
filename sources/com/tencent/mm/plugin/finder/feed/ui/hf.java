package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.ui.FinderAggregationSettingUI;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class hf implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ FinderNewManagementUI f104364a;

    /* renamed from: b */
    public final /* synthetic */ MMSwitchBtn f104365b;

    public hf(FinderNewManagementUI finderNewManagementUI, MMSwitchBtn mMSwitchBtn) {
        this.f104364a = finderNewManagementUI;
        this.f104365b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        if (z16) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.r.f11603a.d(1, new LinkedList(), new LinkedList(), new gf());
        } else {
            FinderAggregationSettingUI.f120801q.a(this.f104364a, new ff(this.f104365b));
        }
    }
}
