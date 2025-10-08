package com.tencent.mm.console;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61726d;

    public h0(String str) {
        this.f61726d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.b0.e(this.f61726d);
    }
}
