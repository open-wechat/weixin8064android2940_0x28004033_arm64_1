package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class v1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f78407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f78408e;

    public v1(di5.p pVar, Long l16) {
        this.f78407d = pVar;
        this.f78408e = l16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f78407d.invoke(Boolean.FALSE, this.f78408e);
    }
}
