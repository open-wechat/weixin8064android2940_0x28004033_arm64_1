package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import com.tencent.mm.ui.contact.SnsLabelContactListUI;

/* loaded from: classes4.dex */
public class gb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsLabelContactListUI.ReturnSnsObjectDetailEventListener f193804d;

    public gb(SnsLabelContactListUI.ReturnSnsObjectDetailEventListener returnSnsObjectDetailEventListener) {
        this.f193804d = returnSnsObjectDetailEventListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsLabelContactListUI.this.finish();
    }
}
