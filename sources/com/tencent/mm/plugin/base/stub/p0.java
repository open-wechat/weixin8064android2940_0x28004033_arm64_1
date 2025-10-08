package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXCustomSchemeEntryActivity f88363d;

    public p0(WXCustomSchemeEntryActivity wXCustomSchemeEntryActivity) {
        this.f88363d = wXCustomSchemeEntryActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f88363d.finish();
    }
}
