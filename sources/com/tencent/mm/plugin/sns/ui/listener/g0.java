package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g0 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f159777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ au3.x f159778b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f159779c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159780d;

    public g0(i iVar, Object obj, au3.x xVar, View view) {
        this.f159780d = iVar;
        this.f159777a = obj;
        this.f159778b = xVar;
        this.f159779c = view;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$2");
        Object obj = this.f159777a;
        boolean z16 = obj instanceof BaseTimeLineItem.BaseViewHolder;
        au3.x xVar = this.f159778b;
        i iVar = this.f159780d;
        if (z16) {
            iVar.Q((BaseTimeLineItem.BaseViewHolder) obj, xVar);
        } else if (obj instanceof ry3.v) {
            iVar.M((ry3.v) obj, xVar);
        } else if (xVar != null) {
            if (i.o(iVar) == 0) {
                iVar.Q(null, xVar);
            } else {
                iVar.M(null, xVar);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$2");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$2");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$2");
        return this.f159779c;
    }
}
