package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcel;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditTextView;

/* loaded from: classes7.dex */
public final class z4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderEditTextUI f122306d;

    public z4(FinderEditTextUI finderEditTextUI) {
        this.f122306d = finderEditTextUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        int i17 = FinderEditTextUI.f120878t;
        FinderEditTextUI finderEditTextUI = this.f122306d;
        Intent intent = finderEditTextUI.getIntent();
        FinderEditTextView finderEditTextView = finderEditTextUI.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        intent.putExtra("saveText", finderEditTextView.getText());
        finderEditTextUI.getIntent().writeToParcel(parcelObtain, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_OPEN_UPLOAD_DRAFT_STRING_SYNC, vc5.e.a(parcelObtain.marshall()));
        finderEditTextUI.finish();
    }
}
