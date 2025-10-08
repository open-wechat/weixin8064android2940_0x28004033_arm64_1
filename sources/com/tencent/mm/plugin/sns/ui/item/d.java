package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;

/* loaded from: classes4.dex */
public class d implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp f159424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f159425b;

    public d(BaseTimeLineItem baseTimeLineItem, pp ppVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f159424a = ppVar;
        this.f159425b = baseViewHolder;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f159424a.f160248f;
        if (iVar != null) {
            iVar.O(this.f159425b);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
    }

    @Override // au3.l
    public View b() {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159425b;
        if (baseViewHolder instanceof m) {
            viewGroup = ((m) baseViewHolder).I0;
            SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        } else if (baseViewHolder instanceof a0) {
            viewGroup = (ViewGroup) ((a0) baseViewHolder).H0.f386235z;
            SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        } else {
            SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
            viewGroup = null;
        }
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$3");
        return viewGroup;
    }
}
