package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class ta implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsDelAuthUI f152031d;

    public ta(SettingsDelAuthUI settingsDelAuthUI) {
        this.f152031d = settingsDelAuthUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsDelAuthUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsDelAuthUI settingsDelAuthUI = this.f152031d;
        ni6 ni6Var = settingsDelAuthUI.f150985f;
        if (ni6Var != null) {
            mp3.f.f306155a.a(205, ni6Var);
        }
        settingsDelAuthUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsDelAuthUI.getContext(), 1, true);
        String string = settingsDelAuthUI.getResources().getString(R.string.ipe);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Object[] objArr = new Object[1];
        ni6 ni6Var2 = settingsDelAuthUI.f150985f;
        String str = ni6Var2 != null ? ni6Var2.f405678e : null;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        i1Var.q(str2, 17, is4.a.b(settingsDelAuthUI, 14));
        i1Var.f198461i = new va(settingsDelAuthUI);
        i1Var.f198469q = new wa(settingsDelAuthUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsDelAuthUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
