package com.tencent.mm.plugin.ext.ui;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.r3;
import ez1.a;
import nt0.n8;
import tw4.e1;

/* loaded from: classes3.dex */
public class RedirectToChattingByPhoneStubUI extends HellActivity implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public r3 f94380d = null;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return (getAssets() == null || a3.f181964e == null) ? super.getResources() : a3.f181964e;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f94380d = e1.P(this, getString(R.string.f46576zq), "", true, false, null);
        x3.i(new a(this), 500L);
        n8.e().a(106, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(106, this);
        r3 r3Var = this.f94380d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f94380d = null;
        }
    }
}
