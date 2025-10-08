package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f195109d;

    /* renamed from: e */
    public final /* synthetic */ String f195110e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.p3 f195111f;

    /* renamed from: g */
    public final /* synthetic */ PBool f195112g;

    /* renamed from: h */
    public final /* synthetic */ ProgressDialog f195113h;

    /* renamed from: i */
    public final /* synthetic */ Runnable f195114i;

    public q1(Context context, String str, com.tencent.mm.storage.p3 p3Var, PBool pBool, ProgressDialog progressDialog, Runnable runnable) {
        this.f195109d = context;
        this.f195110e = str;
        this.f195111f = p3Var;
        this.f195112g = pBool;
        this.f195113h = progressDialog;
        this.f195114i = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        PBool pBool = this.f195112g;
        ProgressDialog progressDialog = this.f195113h;
        Context context = this.f195109d;
        String str = this.f195110e;
        u1.d(context, str, this.f195111f, pBool, progressDialog, true);
        Runnable runnable = this.f195114i;
        if (runnable != null) {
            runnable.run();
        }
        if (bu0.z.l(str)) {
            bu0.a1 a1VarCa = bu0.x2.Ca();
            a1VarCa.b(str, 14, 0, 0.0f, 0.0f, 0, null, 0, a1VarCa.f17793i, null);
        }
    }
}
