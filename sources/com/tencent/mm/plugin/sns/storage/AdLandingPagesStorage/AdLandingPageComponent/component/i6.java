package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.SnsAdProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i6 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a */
    public final /* synthetic */ k6 f155522a;

    public i6(k6 k6Var) {
        this.f155522a = k6Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        k6 k6Var = this.f155522a;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp$1");
        if (obj instanceof String) {
            try {
                JSONObject jSONObject = new JSONObject((String) obj);
                jSONObject.optString(gl.d4.COL_USERNAME);
                k6Var.getClass();
                k6Var.D = jSONObject.optString("aliasname");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagePersonalProfileBtnComp", "parse username exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPagePersonalProfileBtnComp", "onCallback, errType=" + i16 + ", errNo=" + i17, null);
        k6 k6Var = this.f155522a;
        Context context = k6Var.f155306d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPagePersonalProfileBtnComp", "onCallback, isFinishing return", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp$1");
            return;
        }
        k6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
        com.tencent.mm.sdk.platformtools.x3.h(new j6(k6Var));
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
        if (i16 == 0 && i17 == 0 && (obj instanceof byte[])) {
            Intent intent = new Intent(k6Var.f155306d, (Class<?>) SnsAdProxyUI.class);
            intent.putExtra("action_type", 3);
            intent.putExtra("searchContactResponseByte", (byte[]) obj);
            String str = k6Var.D;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            intent.putExtra("searchWord", str);
            Context context2 = k6Var.f155306d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPagePersonalProfileBtnComp$1", "onCallback", "(IILjava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPagePersonalProfileBtnComp$1", "onCallback", "(IILjava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new h6(this));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp$1");
    }
}
