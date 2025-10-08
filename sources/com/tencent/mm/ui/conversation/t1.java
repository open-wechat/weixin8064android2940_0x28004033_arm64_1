package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class t1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f195214e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PBool f195215f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f195216g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f195217h;

    public t1(Runnable runnable, String str, PBool pBool, ProgressDialog progressDialog, String str2) {
        this.f195213d = runnable;
        this.f195214e = str;
        this.f195215f = pBool;
        this.f195216g = progressDialog;
        this.f195217h = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195213d.run();
        nt0.g9.h(this.f195214e, new s1(this));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(this.f195217h, 15);
    }
}
