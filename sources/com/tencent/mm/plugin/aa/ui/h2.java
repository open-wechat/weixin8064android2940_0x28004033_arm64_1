package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f68478d;

    public h2(i2 i2Var) {
        this.f68478d = i2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f68478d.f68487d.finish();
    }
}
