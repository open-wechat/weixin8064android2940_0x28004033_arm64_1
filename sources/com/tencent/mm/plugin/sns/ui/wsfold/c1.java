package com.tencent.mm.plugin.sns.ui.wsfold;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class c1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f161488d;

    public c1(WxRecyclerView wxRecyclerView) {
        this.f161488d = wxRecyclerView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$2");
        m2.j("MicroMsg.SnsWsFoldMainUIC", "changeToNormalData onGlobalLayout", null);
        WxRecyclerView wxRecyclerView = this.f161488d;
        wxRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        wxRecyclerView.scrollTo(0, 0);
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$setupRecyclerView$2");
    }
}
