package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.widget.ScrollView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class w4 implements tw4.i {

    /* renamed from: a */
    public final /* synthetic */ x4 f155864a;

    public w4(x4 x4Var) {
        this.f155864a = x4Var;
    }

    @Override // tw4.i
    public void a(ScrollView scrollView, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onScrollChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        List list = this.f155864a.f156076t;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (a2Var.y()) {
                a2Var.H();
                a2Var.G();
            } else {
                a2Var.K();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScrollChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout$1");
    }
}
