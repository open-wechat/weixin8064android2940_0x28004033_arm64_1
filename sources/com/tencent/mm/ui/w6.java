package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class w6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f197805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vq4.a f197806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f7 f197807f;

    public w6(f7 f7Var, int i16, vq4.a aVar) {
        this.f197807f = f7Var;
        this.f197805d = i16;
        this.f197806e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vq4.a aVar = this.f197806e;
        this.f197807f.e(this.f197805d, aVar.f385520e, aVar.f385519d, aVar.f385522g);
        dialogInterface.dismiss();
    }
}
