package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f194979d;

    /* renamed from: e */
    public final /* synthetic */ String f194980e;

    /* renamed from: f */
    public final /* synthetic */ PBool f194981f;

    /* renamed from: g */
    public final /* synthetic */ ProgressDialog f194982g;

    /* renamed from: h */
    public final /* synthetic */ Runnable f194983h;

    public n1(Context context, String str, PBool pBool, ProgressDialog progressDialog, Runnable runnable) {
        this.f194979d = context;
        this.f194980e = str;
        this.f194981f = pBool;
        this.f194982g = progressDialog;
        this.f194983h = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u1.b(this.f194979d, this.f194980e, this.f194981f, this.f194982g, true);
        Runnable runnable = this.f194983h;
        if (runnable != null) {
            runnable.run();
        }
    }
}
