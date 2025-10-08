package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.BaseAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nt implements rx1.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160048a;

    public nt(SnsUIAction snsUIAction) {
        this.f160048a = snsUIAction;
    }

    @Override // rx1.e
    public void a(View view, int i16, int i17, int i18) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
            return;
        }
        if (i17 < 0 || i18 <= 0) {
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsUIAction snsUIAction = this.f160048a;
        BaseAdapter baseAdapterM = snsUIAction.m();
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (baseAdapterM == null) {
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        } else {
            SnsUIAction.c(snsUIAction, view, baseAdapterM, i17, i18);
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        }
    }

    @Override // rx1.e
    public void b(View view, int i16, int i17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsUIAction snsUIAction = this.f160048a;
        BaseAdapter baseAdapterM = snsUIAction.m();
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        if (baseAdapterM == null) {
            SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        } else {
            SnsUIAction.c(snsUIAction, snsUIAction.getSnsListView(), baseAdapterM, i16, i17);
            SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.SnsUIAction$15");
        }
    }
}
