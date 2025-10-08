package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class h0 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ FinderAggregationSettingUI f121623a;

    /* renamed from: b */
    public final /* synthetic */ View f121624b;

    /* renamed from: c */
    public final /* synthetic */ MMSwitchBtn f121625c;

    public h0(FinderAggregationSettingUI finderAggregationSettingUI, View view, MMSwitchBtn mMSwitchBtn) {
        this.f121623a = finderAggregationSettingUI;
        this.f121624b = view;
        this.f121625c = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        View view = this.f121624b;
        FinderAggregationSettingUI finderAggregationSettingUI = this.f121623a;
        if (!z16) {
            FinderAggregationSettingUI.f120801q.a(finderAggregationSettingUI, new f0(view, finderAggregationSettingUI, this.f121625c));
        } else {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.r.f11603a.d(1, new LinkedList(), new LinkedList(), new g0(finderAggregationSettingUI, view));
        }
    }
}
