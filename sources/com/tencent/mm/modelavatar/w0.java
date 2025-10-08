package com.tencent.mm.modelavatar;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes9.dex */
public class w0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f66459d;

    /* renamed from: e */
    public final String f66460e;

    /* renamed from: f */
    public final boolean f66461f;

    /* renamed from: h */
    public Runnable f66463h = null;

    /* renamed from: i */
    public Runnable f66464i = null;

    /* renamed from: g */
    public ProgressDialog f66462g = null;

    public w0(Context context, String str, boolean z16) {
        this.f66459d = context;
        this.f66460e = str;
        this.f66461f = z16;
        j1.d().a(157, this);
    }

    public boolean a(int i16, Runnable runnable, Runnable runnable2) {
        Context context = this.f66459d;
        String str = this.f66460e;
        nh5.a.g(null, (context == null || str == null || str.length() <= 0) ? false : true);
        this.f66463h = runnable;
        this.f66464i = runnable2;
        j1.d().g(new v0(i16, str, null, true));
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(runnable == null);
        m2.j("MicroMsg.ProcessUploadHDHeadImg", "post is null ? %B", objArr);
        return true;
    }

    public boolean b(int i16, Runnable runnable, boolean z16) {
        String str = this.f66460e;
        Context context = this.f66459d;
        nh5.a.g(null, (context == null || str == null || str.length() <= 0) ? false : true);
        this.f66463h = runnable;
        Context context2 = this.f66459d;
        this.f66462g = e1.P(context2, context2.getString(R.string.yv), context.getString(R.string.j0o), true, true, null);
        j1.d().g(new v0(i16, str, null, z16));
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(runnable == null);
        m2.j("MicroMsg.ProcessUploadHDHeadImg", "post is null ? %B", objArr);
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        tl.a aVarB;
        m2.j("MicroMsg.ProcessUploadHDHeadImg", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        j1.d().s(157, this);
        ProgressDialog progressDialog = this.f66462g;
        Context context = this.f66459d;
        if (progressDialog != null && progressDialog.isShowing() && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            try {
                this.f66462g.dismiss();
            } catch (IllegalArgumentException e16) {
                m2.e("MicroMsg.ProcessUploadHDHeadImg", "dismiss dialog err" + e16.getMessage(), null);
            }
        }
        if (i16 == 0 && i17 == 0) {
            co.a.makeText(context, R.string.j0n, 0).show();
            if (this.f66463h != null) {
                new q3(Looper.getMainLooper()).post(this.f66463h);
            }
            com.tencent.mm.plugin.report.service.c1.e(this.f66461f ? 1 : 4, 2);
            return;
        }
        if (this.f66464i != null) {
            new q3(Looper.getMainLooper()).post(this.f66464i);
        }
        if (i16 == 4 && (i17 == -100 || i17 == -2023)) {
            return;
        }
        if (str != null && str.length() > 0 && (aVarB = tl.a.b(str)) != null) {
            aVarB.c(context, null, null);
        } else if (i16 == 4 && i17 == -4) {
            co.a.makeText(context, R.string.bfj, 0).show();
        } else {
            co.a.makeText(context, R.string.j0m, 0).show();
        }
    }
}
