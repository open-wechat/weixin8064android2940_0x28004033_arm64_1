package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gi implements tz3.v0 {

    /* renamed from: a */
    public final /* synthetic */ int f158642a;

    /* renamed from: b */
    public final /* synthetic */ di f158643b;

    public gi(di diVar, int i16) {
        this.f158643b = diVar;
        this.f158642a = i16;
    }

    public int a() {
        SnsMethodCalculate.markStartTimeMs("getSelectPos", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        int selectPos = this.f158643b.f158385r.getSelectPos();
        SnsMethodCalculate.markEndTimeMs("getSelectPos", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        return selectPos;
    }

    public boolean b(tw4.f0 f0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("setFirstViewLoad", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        boolean zG0 = this.f158643b.f158385r.g0(f0Var, i16);
        SnsMethodCalculate.markEndTimeMs("setFirstViewLoad", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$3");
        return zG0;
    }
}
