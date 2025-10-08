package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class ob implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoPreviewUI f84675d;

    public ob(AppBrandVideoPreviewUI appBrandVideoPreviewUI) {
        this.f84675d = appBrandVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandVideoPreviewUI$initVideoView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandVideoPreviewUI appBrandVideoPreviewUI = this.f84675d;
        com.tencent.mm.sdk.platformtools.m2.j(appBrandVideoPreviewUI.f84240e, "hy: request start to appid " + appBrandVideoPreviewUI.f84249q, null);
        sn0.f0 f0Var = sn0.g0.U0;
        String str = appBrandVideoPreviewUI.f84251s;
        Long l16 = appBrandVideoPreviewUI.f84250r;
        kotlin.jvm.internal.o.d(l16);
        com.tencent.mm.storage.i8 i8VarN = f0Var.n(str, l16.longValue());
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 11);
        StringBuilder sb6 = new StringBuilder("msg_");
        kotlin.jvm.internal.o.d(i8VarN);
        sb6.append(Long.toString(i8VarN.P0()));
        bundle.putString("stat_msg_id", sb6.toString());
        bundle.putString("stat_chat_talker_username", appBrandVideoPreviewUI.f84251s);
        bundle.putString("stat_send_msg_user", appBrandVideoPreviewUI.f84252t);
        String str2 = appBrandVideoPreviewUI.f84251s;
        kotlin.jvm.internal.o.d(str2);
        String str3 = appBrandVideoPreviewUI.f84252t;
        kotlin.jvm.internal.o.d(str3);
        vt0.f.i(str2, str3, 1136, null, rn0.q.u(i8VarN.j()), bundle);
        appBrandVideoPreviewUI.K6(5);
        appBrandVideoPreviewUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandVideoPreviewUI$initVideoView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
