package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class kc implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f187660d;

    public kc(tb tbVar) {
        this.f187660d = tbVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws Resources.NotFoundException {
        tb tbVar = this.f187660d;
        if (tbVar.f186947d.B() && !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.equals(tbVar.f186947d.v())) {
            tbVar.B();
            tbVar.A0();
            tbVar.getClass();
        }
    }
}
