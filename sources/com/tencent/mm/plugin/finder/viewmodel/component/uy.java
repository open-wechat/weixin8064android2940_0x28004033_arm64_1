package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public final class uy implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f128048d;

    public uy(Context context) {
        this.f128048d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_create_scene", 18);
        intent.putExtra("key_router_to_profile", false);
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).ob(this.f128048d, intent);
    }
}
