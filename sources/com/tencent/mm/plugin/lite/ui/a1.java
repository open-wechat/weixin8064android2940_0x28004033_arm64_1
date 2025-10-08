package com.tencent.mm.plugin.lite.ui;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f135732d;

    public a1(b1 b1Var) {
        this.f135732d = b1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f135732d.f135735d.finish();
    }
}
