package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class s9 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f194232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194233e;

    public s9(SelectContactUI selectContactUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f194233e = selectContactUI;
        this.f194232d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f194233e.H1 = false;
        this.f194232d.a();
    }
}
