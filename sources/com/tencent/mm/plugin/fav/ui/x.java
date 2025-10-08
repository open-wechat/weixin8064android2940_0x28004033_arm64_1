package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes13.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DoFavoriteEvent f95901d;

    public x(DoFavoriteEvent doFavoriteEvent) {
        this.f95901d = doFavoriteEvent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (i16 == -2) {
            a0.d(this.f95901d);
        }
    }
}
