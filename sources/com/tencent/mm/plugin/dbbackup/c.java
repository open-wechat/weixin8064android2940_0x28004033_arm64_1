package com.tencent.mm.plugin.dbbackup;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f91470d;

    /* renamed from: e */
    public final /* synthetic */ d f91471e;

    public c(d dVar, int i16) {
        this.f91471e = dVar;
        this.f91470d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f91471e;
        ProgressDialog progressDialog = dVar.f91474b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int i16 = this.f91470d;
        e1.i(dVar.f91475c, i16 != -3 ? i16 != -2 ? i16 != 0 ? R.string.hul : R.string.hup : R.string.huo : R.string.hun, R.string.yv);
    }
}
