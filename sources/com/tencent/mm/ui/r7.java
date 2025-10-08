package com.tencent.mm.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r7 implements com.tencent.mm.app.x2 {

    /* renamed from: a */
    public final /* synthetic */ DialogInterface.OnDismissListener f196419a;

    /* renamed from: b */
    public final /* synthetic */ s7 f196420b;

    public r7(s7 s7Var, DialogInterface.OnDismissListener onDismissListener) {
        this.f196420b = s7Var;
        this.f196419a = onDismissListener;
    }

    @Override // com.tencent.mm.app.x2
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSAPIUploadLogHelperUI", "uploadLog call by jsapi, error happened.", null);
        ProgressDialog progressDialog = this.f196420b.f196585b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarI = tw4.e1.i(this.f196420b.f196586c, R.string.k44, R.string.yv);
        if (g0VarI != null) {
            g0VarI.setOnDismissListener(this.f196419a);
        }
        synchronized (JSAPIUploadLogHelperUI.f185227g) {
            JSAPIUploadLogHelperUI.f185226f = false;
        }
    }

    @Override // com.tencent.mm.app.x2
    public void b(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "Upload canceled(%s, %s)", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.app.x2
    public void c(String str, int i16, long j16, long j17) {
        if (i16 != 100) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "uploadLog call by jsapi, ipxx progress:%d", Integer.valueOf(i16));
            ProgressDialog progressDialog = this.f196420b.f196585b;
            if (progressDialog != null) {
                progressDialog.setMessage(this.f196420b.f196586c.getString(R.string.k45) + i16 + "%");
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "uploadLog call by jsapi done.", null);
        ProgressDialog progressDialog2 = this.f196420b.f196585b;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarI = tw4.e1.i(this.f196420b.f196586c, R.string.k48, R.string.yv);
        if (g0VarI != null) {
            g0VarI.setOnDismissListener(this.f196419a);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12975, Long.valueOf(System.currentTimeMillis() / 1000));
        synchronized (JSAPIUploadLogHelperUI.f185227g) {
            JSAPIUploadLogHelperUI.f185226f = false;
        }
    }
}
