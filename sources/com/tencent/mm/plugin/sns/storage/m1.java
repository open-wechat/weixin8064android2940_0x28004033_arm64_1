package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class m1 {

    /* renamed from: d */
    public static final l1 f156321d = new l1(null);

    /* renamed from: a */
    public final List f156322a;

    /* renamed from: b */
    public final float f156323b;

    /* renamed from: c */
    public final float f156324c;

    public m1(List tagInfoList, float f16, float f17) {
        kotlin.jvm.internal.o.g(tagInfoList, "tagInfoList");
        this.f156322a = tagInfoList;
        this.f156323b = f16;
        this.f156324c = f17;
    }

    public final List a() {
        SnsMethodCalculate.markStartTimeMs("getTagInfoList", "com.tencent.mm.plugin.sns.storage.PlayState");
        SnsMethodCalculate.markEndTimeMs("getTagInfoList", "com.tencent.mm.plugin.sns.storage.PlayState");
        return this.f156322a;
    }
}
