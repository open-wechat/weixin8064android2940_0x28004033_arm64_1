package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class b6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f61115d;

    public b6(c6 c6Var) {
        this.f61115d = c6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f61115d.f61167a.f60903e.requestFocus();
    }
}
