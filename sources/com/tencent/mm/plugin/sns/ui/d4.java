package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class d4 implements w80.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f158359a;

    public d4(c4 c4Var) {
        this.f158359a = c4Var;
    }

    @Override // w80.e2
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$1");
        c4 c4Var = this.f158359a;
        if (c4.a(c4Var) != null && c4.a(c4Var).g()) {
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            c4Var.f158285t = true;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            boolean z16 = c4Var.f158278m;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsInfo snsInfo = c4Var.f158279n;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            q84 q84Var = c4Var.f158281p;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            c4Var.l(z16, snsInfo, q84Var, 2, null, 0);
        }
        SnsMethodCalculate.markEndTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$1");
    }
}
