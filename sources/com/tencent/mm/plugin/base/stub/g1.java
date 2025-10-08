package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WXPayEntryActivity f88331d;

    public g1(WXPayEntryActivity wXPayEntryActivity) {
        this.f88331d = wXPayEntryActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f88331d.finish();
    }
}
