package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class x6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f199158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vq4.a f199159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f7 f199160f;

    public x6(f7 f7Var, int i16, vq4.a aVar) {
        this.f199160f = f7Var;
        this.f199158d = i16;
        this.f199159e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vq4.a aVar = this.f199159e;
        this.f199160f.e(this.f199158d, aVar.f385520e, aVar.f385519d, aVar.f385522g);
        dialogInterface.dismiss();
    }
}
