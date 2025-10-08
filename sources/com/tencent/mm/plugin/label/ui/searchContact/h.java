package com.tencent.mm.plugin.label.ui.searchContact;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134880d;

    public h(ContactManagerUI contactManagerUI) {
        this.f134880d = contactManagerUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ContactManagerUI contactManagerUI = this.f134880d;
        g4Var.d(0, contactManagerUI.getResources().getColor(R.color.f36120v7), contactManagerUI.getString(R.string.bok));
    }
}
