package com.tencent.mm.plugin.sns.ad.improve.base.item;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import vr3.p;
import vr3.r;
import vr3.s;

/* loaded from: classes4.dex */
public abstract class b extends d {

    /* renamed from: v */
    public final r f152989v;

    /* renamed from: w */
    public final p f152990w;

    /* renamed from: x */
    public final s f152991x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, r mBaseDataProvider, p mBaseActionProvider, s mBaseLayoutProvider) {
        super(context);
        o.g(context, "context");
        o.g(mBaseDataProvider, "mBaseDataProvider");
        o.g(mBaseActionProvider, "mBaseActionProvider");
        o.g(mBaseLayoutProvider, "mBaseLayoutProvider");
        this.f152989v = mBaseDataProvider;
        this.f152990w = mBaseActionProvider;
        this.f152991x = mBaseLayoutProvider;
    }

    @Override // com.tencent.mm.plugin.sns.ad.improve.base.item.a
    public p getBaseActionProvider() {
        SnsMethodCalculate.markStartTimeMs("getBaseActionProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getBaseActionProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        return this.f152990w;
    }

    @Override // com.tencent.mm.plugin.sns.ad.improve.base.item.a
    public r getBaseDataProvider() {
        SnsMethodCalculate.markStartTimeMs("getBaseDataProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getBaseDataProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        return this.f152989v;
    }

    @Override // com.tencent.mm.plugin.sns.ad.improve.base.item.a
    public s getBaseLayoutProvider() {
        SnsMethodCalculate.markStartTimeMs("getBaseLayoutProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getBaseLayoutProvider", "com.tencent.mm.plugin.sns.ad.improve.base.item.BaseAdTimelineItem");
        return this.f152991x;
    }
}
