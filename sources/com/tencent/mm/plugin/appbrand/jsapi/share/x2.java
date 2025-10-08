package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class x2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f78431d;

    public x2(di5.p pVar) {
        this.f78431d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f78431d.invoke(Boolean.FALSE, null);
    }
}
