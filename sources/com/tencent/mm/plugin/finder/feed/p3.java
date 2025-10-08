package com.tencent.mm.plugin.finder.feed;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class p3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f102848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f102849e;

    public p3(b7 b7Var, sf2.y0 y0Var) {
        this.f102848d = b7Var;
        this.f102849e = y0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        b7.o(this.f102848d, this.f102849e, true);
    }
}
