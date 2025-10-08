package com.tencent.mm.plugin.account.ui;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class g4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69550d;

    public g4(LoginHistoryUI loginHistoryUI) {
        this.f69550d = loginHistoryUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.size() == 0) {
            Iterator it = this.f69550d.V.iterator();
            while (it.hasNext()) {
                g4Var.v((tw4.h4) it.next());
            }
        }
    }
}
