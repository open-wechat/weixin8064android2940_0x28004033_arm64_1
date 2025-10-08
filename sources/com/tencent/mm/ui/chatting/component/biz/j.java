package com.tencent.mm.ui.chatting.component.biz;

import android.content.DialogInterface;
import cu0.q0;
import nt0.n8;

/* loaded from: classes7.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f187110d;

    public j(a aVar, q0 q0Var) {
        this.f187110d = q0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f187110d);
    }
}
