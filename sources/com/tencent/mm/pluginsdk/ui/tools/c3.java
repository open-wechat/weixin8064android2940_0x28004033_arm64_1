package com.tencent.mm.pluginsdk.ui.tools;

import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.mb;

/* loaded from: classes10.dex */
public final class c3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181110d;

    public c3(FileSelectorUI fileSelectorUI) {
        this.f181110d = fileSelectorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FileSelectorUI fileSelectorUI = this.f181110d;
        fileSelectorUI.setMMTitle(fileSelectorUI.getString(R.string.dcq));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "backBtn", null);
        com.tencent.mm.plugin.multitalk.model.e3.sa().K();
        mb mbVar = fileSelectorUI.B;
        if (mbVar != null) {
            mbVar.c();
        }
        mb mbVar2 = fileSelectorUI.B;
        if (mbVar2 != null) {
            mbVar2.removeAllViews();
        }
        View contentView = fileSelectorUI.getContentView();
        kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) contentView).removeView(fileSelectorUI.B);
        fileSelectorUI.Y6();
        fileSelectorUI.getClass();
        fileSelectorUI.getClass();
        fileSelectorUI.setRequestedOrientation(1);
        fileSelectorUI.addSearchMenu(true, fileSelectorUI.f180936n);
        fileSelectorUI.C = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markExitDuringProfileUI", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 2L, 1L);
        return false;
    }
}
