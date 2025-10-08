package com.tencent.mm.plugin.qrcode.model;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f145745a;

    public g(DialogInterface.OnClickListener onClickListener) {
        this.f145745a = onClickListener;
    }

    @Override // f4.a
    public void accept(Object obj) {
        this.f145745a.onClick(null, -2);
    }
}
