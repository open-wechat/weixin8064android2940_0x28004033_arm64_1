package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ee implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge f187323e;

    public ee(ge geVar, com.tencent.mm.storage.i8 i8Var) {
        this.f187323e = geVar;
        this.f187322d = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f187323e.j0(this.f187322d);
    }
}
