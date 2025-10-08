package com.tencent.mm.plugin.label.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import oz2.v0;
import tw4.e1;

/* loaded from: classes.dex */
public class ContactLabelBaseUI extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f134735e;

    public void L6(String str) {
        this.f134735e = e1.P(this, getString(R.string.f46545yv), str, true, true, new v0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 0;
    }

    public void hideLoading() {
        ProgressDialog progressDialog = this.f134735e;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f134735e.dismiss();
    }
}
