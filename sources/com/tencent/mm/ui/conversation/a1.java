package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f194507d;

    /* renamed from: e */
    public final /* synthetic */ PBool f194508e;

    /* renamed from: f */
    public final /* synthetic */ Context f194509f;

    /* renamed from: g */
    public final /* synthetic */ String f194510g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.p3 f194511h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f194512i;

    /* renamed from: m */
    public final /* synthetic */ boolean f194513m;

    public a1(ProgressDialog progressDialog, PBool pBool, Context context, String str, com.tencent.mm.storage.p3 p3Var, Runnable runnable, boolean z16) {
        this.f194507d = progressDialog;
        this.f194508e = pBool;
        this.f194509f = context;
        this.f194510g = str;
        this.f194511h = p3Var;
        this.f194512i = runnable;
        this.f194513m = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ProgressDialog progressDialog = this.f194507d;
        progressDialog.show();
        PBool pBool = this.f194508e;
        pBool.value = false;
        com.tencent.mm.storage.p3 p3Var = this.f194511h;
        Context context = this.f194509f;
        String str = this.f194510g;
        u1.d(context, str, p3Var, pBool, progressDialog, true);
        Runnable runnable = this.f194512i;
        if (runnable != null) {
            runnable.run();
        }
        if (this.f194513m) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 0, 3, str);
        }
    }
}
