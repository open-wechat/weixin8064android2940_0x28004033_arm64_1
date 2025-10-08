package com.tencent.mm.plugin.product.ui;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallBaseUI f144482d;

    public f(MallBaseUI mallBaseUI) {
        this.f144482d = mallBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f144482d.finish();
    }
}
