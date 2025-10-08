package com.tencent.mm.plugin.finder.view;

import android.view.View;

/* loaded from: classes2.dex */
public final class e8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f124110d;

    /* renamed from: e */
    public final /* synthetic */ FinderExtendReadingEditView f124111e;

    public e8(View view, FinderExtendReadingEditView finderExtendReadingEditView) {
        this.f124110d = view;
        this.f124111e = finderExtendReadingEditView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f124110d;
        view.setPadding(0, view.getTop(), 0, view.getBottom() + com.tencent.mm.ui.ok.e(this.f124111e.getContext()));
    }
}
