package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class b extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public a f138091f;

    public b(Context context) {
        super(context, R.style.f49672fd);
        v(1);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        a aVar = this.f138091f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setGravity(80);
        getWindow().setSoftInputMode(48);
        Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = defaultDisplay.getWidth();
        attributes.height = defaultDisplay.getHeight();
        getWindow().setAttributes(attributes);
    }
}
