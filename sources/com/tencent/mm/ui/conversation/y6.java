package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes7.dex */
public class y6 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f195320d;

    public y6(MainUI mainUI) {
        this.f195320d = mainUI;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        r3 r3Var = this.f195320d.f194440v;
        if (r3Var != null) {
            r3Var.notifyDataSetChanged();
            LauncherUI.getInstance().V6().n();
        }
    }
}
