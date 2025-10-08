package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f197730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vq4.a f197731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f7 f197732f;

    public v6(f7 f7Var, int i16, vq4.a aVar) {
        this.f197732f = f7Var;
        this.f197730d = i16;
        this.f197731e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vq4.a aVar = this.f197731e;
        this.f197732f.e(this.f197730d, aVar.f385520e, aVar.f385519d, aVar.f385522g);
        dialogInterface.dismiss();
    }
}
