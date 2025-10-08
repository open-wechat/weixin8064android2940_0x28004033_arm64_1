package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class p6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f194150d;

    public p6(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f194150d = onlyChatContactMgrUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f194150d;
        g4Var.g(0, onlyChatContactMgrUI.getString(R.string.f45851e9), R.drawable.f38147c14);
        g4Var.g(1, onlyChatContactMgrUI.getString(R.string.f45850e8), R.drawable.f38147c14);
        g4Var.g(2, onlyChatContactMgrUI.getString(R.string.f45849e7), R.drawable.f38147c14);
        g4Var.g(3, onlyChatContactMgrUI.getString(R.string.f45848e6), R.drawable.f38147c14);
    }
}
