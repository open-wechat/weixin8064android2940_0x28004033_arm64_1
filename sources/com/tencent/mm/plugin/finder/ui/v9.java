package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes7.dex */
public final class v9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderModifyNameUI f122181d;

    public v9(FinderModifyNameUI finderModifyNameUI) {
        this.f122181d = finderModifyNameUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderModifyNameUI finderModifyNameUI = this.f122181d;
        View view = finderModifyNameUI.f120971v;
        if (view != null) {
            finderModifyNameUI.I = view.getHeight();
        } else {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
    }
}
