package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.base.preference.SelectPreference;

/* loaded from: classes9.dex */
public final class se implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectSexUI f122071d;

    public se(FinderSelectSexUI finderSelectSexUI) {
        this.f122071d = finderSelectSexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        String str;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderSelectSexUI.f121054i;
        FinderSelectSexUI finderSelectSexUI = this.f122071d;
        finderSelectSexUI.getClass();
        Intent intent = new Intent();
        SelectPreference selectPreference = finderSelectSexUI.f121056f;
        if (selectPreference == null) {
            kotlin.jvm.internal.o.o("selectMale");
            throw null;
        }
        if (selectPreference.N) {
            str = "male";
        } else {
            SelectPreference selectPreference2 = finderSelectSexUI.f121057g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectFeMale");
                throw null;
            }
            if (selectPreference2.N) {
                str = "female";
            } else {
                SelectPreference selectPreference3 = finderSelectSexUI.f121058h;
                if (selectPreference3 == null) {
                    kotlin.jvm.internal.o.o("selectUnshow");
                    throw null;
                }
                if (!selectPreference3.N) {
                    return true;
                }
                str = "unshow";
            }
        }
        vc5.g.c(finderSelectSexUI.f121055e, "outputSex = ".concat(str));
        intent.putExtra("key_output_sex", str);
        finderSelectSexUI.setResult(-1, intent);
        finderSelectSexUI.finish();
        return true;
    }
}
