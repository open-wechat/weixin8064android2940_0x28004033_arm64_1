package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class pd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164246d;

    public pd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        this.f164246d = textStatusOtherTopicFriendsActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        f64.o.h(f64.o.f226133a, 41L, null, 0, null, null, null, 0, 0L, 0L, null, null, null, null, null, 16382, null);
        dd ddVar = TextStatusOtherTopicFriendsActivity.f163719y;
        TextStatusOtherTopicFriendsActivity context = this.f164246d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusOtherTopicFriendsActivity", "showMoreOptionBottomSheet", null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        i1Var.f198461i = new ad(context);
        i1Var.f198469q = new bd(context);
        i1Var.A = cd.f163859a;
        i1Var.u();
        return true;
    }
}
