package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes7.dex */
public class r6 implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f84756d;

    public r6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI, v6 v6Var) {
        this.f84756d = v6Var;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 == 4 && keyEvent.getAction() == 1) {
            this.f84756d.b(false, null, 0);
            dialogInterface.dismiss();
        }
        return false;
    }
}
