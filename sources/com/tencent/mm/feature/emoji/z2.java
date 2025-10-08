package com.tencent.mm.feature.emoji;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class z2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f62741d;

    public z2(di5.l lVar, int i16) {
        this.f62741d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.cancel();
        this.f62741d.invoke(2);
    }
}
