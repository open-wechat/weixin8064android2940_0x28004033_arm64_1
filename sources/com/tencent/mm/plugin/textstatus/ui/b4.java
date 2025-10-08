package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class b4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f163799d;

    public b4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f163799d = textStatusCardFeedsActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163799d.onBackPressed();
        return true;
    }
}
