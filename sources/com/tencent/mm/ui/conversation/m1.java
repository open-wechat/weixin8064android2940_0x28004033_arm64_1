package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f194953d;

    /* renamed from: e */
    public final /* synthetic */ PBool f194954e;

    /* renamed from: f */
    public final /* synthetic */ Context f194955f;

    /* renamed from: g */
    public final /* synthetic */ String f194956g;

    /* renamed from: h */
    public final /* synthetic */ boolean f194957h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f194958i;

    public m1(ProgressDialog progressDialog, PBool pBool, Context context, String str, boolean z16, Runnable runnable) {
        this.f194953d = progressDialog;
        this.f194954e = pBool;
        this.f194955f = context;
        this.f194956g = str;
        this.f194957h = z16;
        this.f194958i = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ProgressDialog progressDialog = this.f194953d;
        progressDialog.show();
        PBool pBool = this.f194954e;
        pBool.value = false;
        Context context = this.f194955f;
        String str = this.f194956g;
        u1.b(context, str, pBool, progressDialog, true);
        if (this.f194957h) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 1, 3, str);
        }
        Runnable runnable = this.f194958i;
        if (runnable != null) {
            runnable.run();
        }
    }
}
