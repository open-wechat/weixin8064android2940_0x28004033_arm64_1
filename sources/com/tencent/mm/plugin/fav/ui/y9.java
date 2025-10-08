package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class y9 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f95953a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f95954b;

    public y9(long j16, Context context) {
        this.f95953a = j16;
        this.f95954b = context;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() throws ClassNotFoundException {
        long j16 = this.f95953a;
        if (j16 != -1) {
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 5);
            intent.putExtra("key_fav_item_id", j16);
            vz1.o1.C0(this.f95954b, ".ui.FavTagEditUI", intent, null);
        }
    }
}
