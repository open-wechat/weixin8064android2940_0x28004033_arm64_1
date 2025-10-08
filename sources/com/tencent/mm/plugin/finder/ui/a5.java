package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class a5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderEditTextUI f121187d;

    public a5(FinderEditTextUI finderEditTextUI) {
        this.f121187d = finderEditTextUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_OPEN_UPLOAD_DRAFT_STRING_SYNC, "");
        this.f121187d.finish();
    }
}
