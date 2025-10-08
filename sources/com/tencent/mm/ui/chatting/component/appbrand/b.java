package com.tencent.mm.ui.chatting.component.appbrand;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import oq4.l;

/* loaded from: classes7.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f187000d;

    public b(f fVar) {
        this.f187000d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/appbrand/AppBrandServiceComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrandServiceComponent", "MMTitleGotoBtn onClick", null);
        f fVar = this.f187000d;
        Activity activityG = fVar.f187020d.g();
        WxaExposedParams wxaExposedParams = fVar.f187007g;
        fVar.getClass();
        if (activityG == null || wxaExposedParams == null) {
            m2.e("MicroMsg.AppBrandServiceComponent", "activity or exportUrlParams is null", null);
        } else if (7 == fVar.f187006f) {
            m2.j("MicroMsg.AppBrandServiceComponent", "goToAppBrandProfileUI, from profile", null);
            activityG.finish();
        } else {
            m2.j("MicroMsg.AppBrandServiceComponent", "exportUrlParams : %s", wxaExposedParams.toString());
            String str = wxaExposedParams.f73059g;
            if (!x8.K0(str)) {
                Intent intent = new Intent();
                intent.putExtra("key_username", str);
                intent.putExtra("key_from_scene", 8);
                intent.putExtra("key_scene_exposed_params", wxaExposedParams);
                l.j(activityG, "appbrand", ".ui.AppBrandProfileUI", intent, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/appbrand/AppBrandServiceComponent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
