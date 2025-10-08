package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class x7 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ y7 f152181d;

    /* renamed from: e */
    public final /* synthetic */ int f152182e;

    /* renamed from: f */
    public final /* synthetic */ ni6 f152183f;

    public x7(y7 y7Var, int i16, ni6 ni6Var) {
        this.f152181d = y7Var;
        this.f152182e = i16;
        this.f152183f = ni6Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$SettingsAuthListAdapter$updateAuthItem$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        y7 y7Var = this.f152181d;
        t7 t7Var = y7Var.f152225m;
        if (t7Var != null) {
            kotlin.jvm.internal.o.d(view);
            int i16 = y7Var.f152226n;
            int i17 = y7Var.f152227o;
            ni6 userAuthApp = this.f152183f;
            kotlin.jvm.internal.o.g(userAuthApp, "userAuthApp");
            StringBuilder sb6 = new StringBuilder("onLongClick position: ");
            int i18 = this.f152182e;
            sb6.append(i18);
            sb6.append(", appId: ");
            sb6.append(userAuthApp.f405677d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", sb6.toString(), null);
            SettingsAuthUI settingsAuthUI = ((c8) t7Var).f151443a;
            o55.r rVar = settingsAuthUI.f150946v;
            if (rVar != null) {
                rVar.h(view, new a8(settingsAuthUI), new b8(settingsAuthUI, i18, userAuthApp), i16, i17);
            }
            mp3.f.f306155a.a(201, userAuthApp);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$SettingsAuthListAdapter$updateAuthItem$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
