package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class gc implements com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f158617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158618b;

    public gc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, View view) {
        this.f158618b = snsAdNativeLandingPagesUI;
        this.f158617a = view;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onRemove", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$34");
        View view = this.f158617a;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$6902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        this.f158618b.f156966f3 = null;
        SnsMethodCalculate.markEndTimeMs("access$6902", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("onRemove", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$34");
    }
}
