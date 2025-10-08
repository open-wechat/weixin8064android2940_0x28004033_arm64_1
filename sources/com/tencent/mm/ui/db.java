package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class db implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195398d;

    public db(int i16) {
        this.f195398d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        nt0.n8.b().q().w(65, Integer.valueOf(this.f195398d + 1));
    }
}
