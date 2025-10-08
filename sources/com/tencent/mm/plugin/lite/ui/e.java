package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public d f135740f;

    public e(Context context) {
        super(context, R.style.f49672fd);
        v(1);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        d dVar = this.f135740f;
        if (dVar != null) {
            ((s03.g) dVar).f351342a[0].dismiss();
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setGravity(80);
        Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = defaultDisplay.getWidth();
        getWindow().setAttributes(attributes);
    }
}
