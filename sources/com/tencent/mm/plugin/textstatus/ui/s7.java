package com.tencent.mm.plugin.textstatus.ui;

import android.app.ProgressDialog;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164314d;

    public s7(TextStatusEditActivity textStatusEditActivity) {
        this.f164314d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        TextStatusEditActivity textStatusEditActivity = this.f164314d;
        ProgressDialog progressDialog = textStatusEditActivity.f163657o2;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        textStatusEditActivity.P6();
    }
}
