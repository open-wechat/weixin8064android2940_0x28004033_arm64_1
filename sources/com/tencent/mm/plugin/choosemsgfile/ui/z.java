package com.tencent.mm.plugin.choosemsgfile.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class z implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90259d;

    public z(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90259d = chooseMsgFileUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        ChooseMsgFileUI chooseMsgFileUI = this.f90259d;
        g4Var.f(0, chooseMsgFileUI.getString(R.string.b7c));
        g4Var.f(1, chooseMsgFileUI.getString(R.string.b7e));
        g4Var.f(2, chooseMsgFileUI.getString(R.string.b7f));
        g4Var.f(3, chooseMsgFileUI.getString(R.string.b7d));
    }
}
