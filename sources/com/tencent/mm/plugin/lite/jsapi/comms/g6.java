package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class g6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f135059d;

    public g6(di5.p pVar) {
        this.f135059d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f135059d.invoke(Boolean.FALSE, null);
    }
}
