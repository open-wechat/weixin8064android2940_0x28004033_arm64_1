package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class mj implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f191798d;

    public mj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, com.tencent.mm.modelbase.n1 n1Var) {
        this.f191798d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f191798d);
    }
}
