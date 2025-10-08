package com.tencent.mm.plugin.appbrand.ui.recents;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandNearbyEmptyUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class k1 implements yt4.m0 {

    /* renamed from: a */
    public final /* synthetic */ Activity f84878a;

    /* renamed from: b */
    public final /* synthetic */ l1 f84879b;

    public k1(l1 l1Var, Activity activity) {
        this.f84879b = l1Var;
        this.f84878a = activity;
    }

    @Override // yt4.m0
    public void a(yt4.i0 i0Var) {
        yt4.i0 i0Var2 = yt4.i0.SYSTEM_REFUSE;
        Activity activity = this.f84878a;
        if (i0Var != i0Var2) {
            if (i0Var == yt4.i0.GRANTED) {
                l1 l1Var = this.f84879b;
                l1Var.f84887q = l1Var.p();
                l1Var.q(activity);
                return;
            }
            return;
        }
        Activity activity2 = this.f84878a;
        Intent intentPutExtra = new Intent(activity, (Class<?>) AppBrandNearbyEmptyUI.class).putExtra("extra_enter_reason", 1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(3);
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListNearByHeader$1", "onResult", "(Lcom/tencent/mm/sensitive/IPluginSensitive$PERMISSION_RESULT;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
