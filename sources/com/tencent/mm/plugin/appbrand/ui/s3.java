package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class s3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f84972e;

    public s3(AppBrandDebugUI appBrandDebugUI, EditText editText) {
        this.f84971d = appBrandDebugUI;
        this.f84972e = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws NumberFormatException {
        try {
            AppBrandDebugUI appBrandDebugUI = this.f84971d;
            int i17 = Integer.parseInt(this.f84972e.getText().toString());
            appBrandDebugUI.getClass();
            com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
            kotlin.jvm.internal.o.d(r4VarA);
            r4VarA.putInt("AppBrandPreloadDowngradeSwitcher.MMKV_HARD_CODE_LEVEL_TAG", i17);
        } catch (NumberFormatException unused) {
        }
    }
}
