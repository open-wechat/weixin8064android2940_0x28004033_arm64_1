package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f195281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PBool f195282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f195283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f195284g;

    public x0(String str, PBool pBool, ProgressDialog progressDialog, String str2) {
        this.f195281d = str;
        this.f195282e = pBool;
        this.f195283f = progressDialog;
        this.f195284g = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        w0 w0Var = new w0(this);
        String str = this.f195281d;
        nt0.g9.h(str, w0Var);
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
    }
}
