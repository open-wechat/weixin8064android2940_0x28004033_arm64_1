package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class gj implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f187453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f187455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f187456g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cj f187457h;

    public gj(cj cjVar, long j16, com.tencent.mm.storage.i8 i8Var, int i16, int i17) {
        this.f187457h = cjVar;
        this.f187453d = j16;
        this.f187454e = i8Var;
        this.f187455f = i16;
        this.f187456g = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        cj cjVar = this.f187457h;
        cjVar.f187206h = true;
        cjVar.f187207i = false;
        cjVar.f187208m = 0;
        gn.d.f254624a.b(false, this.f187453d);
        cjVar.k0(this.f187454e, this.f187455f, this.f187456g == 125);
        dialogInterface.dismiss();
    }
}
