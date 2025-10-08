package com.tencent.mm.console;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61719d;

    public e0(String str) {
        this.f61719d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.b0.e(this.f61719d);
    }
}
