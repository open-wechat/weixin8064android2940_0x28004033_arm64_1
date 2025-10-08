package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f155379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f155380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f155381f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f155382g;

    public c1(v0 v0Var, com.tencent.mm.ui.widget.dialog.o3 o3Var, String str, String str2) {
        this.f155382g = v0Var;
        this.f155379d = o3Var;
        this.f155380e = str;
        this.f155381f = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$17");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f155379d.z();
        HashMap map = new HashMap();
        map.put("ret", "0");
        map.put("err_msg", "ok");
        map.put("phoneNumber", this.f155380e);
        v0.S(this.f155382g, this.f155381f, "ok", map);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "handleBindPhoneNumber, ok", null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$17");
    }
}
