package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f155399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f155400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f155401f;

    public d1(v0 v0Var, com.tencent.mm.ui.widget.dialog.o3 o3Var, String str) {
        this.f155401f = v0Var;
        this.f155399d = o3Var;
        this.f155400e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$18");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f155399d.z();
        HashMap map = new HashMap();
        map.put("ret", "0");
        map.put("err_msg", "fail not bind phone");
        v0.S(this.f155401f, this.f155400e, "fail not bind phone", map);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "handleBindPhoneNumber, not bind phone", null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$18");
    }
}
