package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class pg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingProtectUI f121925d;

    public pg(FinderSettingProtectUI finderSettingProtectUI) {
        this.f121925d = finderSettingProtectUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSettingProtectUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zG = j42.r.g();
        FinderSettingProtectUI finderSettingProtectUI = this.f121925d;
        if (zG) {
            int i16 = FinderSettingProtectUI.f121103t;
            finderSettingProtectUI.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderSettingProtectUI, 1, true);
            i1Var.q(finderSettingProtectUI.getString(R.string.nqw), 17, 0);
            i1Var.f198461i = new rg(finderSettingProtectUI);
            i1Var.f198469q = new sg(finderSettingProtectUI);
            i1Var.u();
        } else {
            int i17 = FinderSettingProtectUI.f121103t;
            finderSettingProtectUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderSettingProtectUI", "modUserProtect open", null);
            finderSettingProtectUI.U6();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0.f286042e.s(true, finderSettingProtectUI.f121106s, finderSettingProtectUI.f121105r);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSettingProtectUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
