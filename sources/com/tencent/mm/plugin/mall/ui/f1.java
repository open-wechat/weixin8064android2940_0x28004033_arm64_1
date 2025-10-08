package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f1 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ MallIndexUI f139603d;

    public f1(MallIndexUI mallIndexUI) {
        this.f139603d = mallIndexUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f139603d.D = null;
    }
}
