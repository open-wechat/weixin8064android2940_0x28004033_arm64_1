package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class g1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s80.f f187403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f187404e;

    public g1(g2 g2Var, s80.f fVar) {
        this.f187404e = g2Var;
        this.f187403d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        s80.f fVar = this.f187403d;
        if (fVar != null) {
            ((com.tencent.mm.roomsdk.model.factory.h) fVar).a();
        }
        com.tencent.mm.roomsdk.model.factory.a aVar = this.f187404e.f187415q;
        if (aVar != null) {
            aVar.a();
        }
    }
}
