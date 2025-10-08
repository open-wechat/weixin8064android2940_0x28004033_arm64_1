package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.CompoundButton;

/* loaded from: classes.dex */
public final class lf implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ FinderOriginalRequestUI f104510a;

    public lf(FinderOriginalRequestUI finderOriginalRequestUI) {
        this.f104510a = finderOriginalRequestUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        FinderOriginalRequestUI finderOriginalRequestUI = this.f104510a;
        finderOriginalRequestUI.T6().setClickable(z16);
        finderOriginalRequestUI.T6().setEnabled(z16);
    }
}
