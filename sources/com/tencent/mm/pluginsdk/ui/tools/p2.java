package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes9.dex */
public final class p2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181382d;

    public p2(FileSelectorUI fileSelectorUI) {
        this.f181382d = fileSelectorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "handleTabSelected: cancel", null);
        FileSelectorUI fileSelectorUI = this.f181382d;
        TabLayout tabLayout = fileSelectorUI.f180943u;
        if (tabLayout != null) {
            int tabCount = tabLayout.getTabCount();
            for (int i17 = 0; i17 < tabCount; i17++) {
                ea.i iVarK = tabLayout.k(i17);
                Object obj = iVarK != null ? iVarK.f219935a : null;
                if (obj instanceof e7) {
                    e7 e7Var = (e7) obj;
                    if (e7Var.f181152c == fileSelectorUI.f180945w) {
                        e7Var.a(true);
                        iVarK.b();
                        fileSelectorUI.W6(fileSelectorUI.f180945w);
                    }
                }
            }
        }
    }
}
