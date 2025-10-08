package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactRemarkInfoModUI f193700d;

    public c2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f193700d = contactRemarkInfoModUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f193700d;
        g4Var.f(1, contactRemarkInfoModUI.getString(R.string.jo8));
        g4Var.f(2, contactRemarkInfoModUI.getString(R.string.igh));
    }
}
