package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class h6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f135069d;

    public h6(di5.p pVar) {
        this.f135069d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f135069d.invoke(Boolean.FALSE, null);
    }
}
