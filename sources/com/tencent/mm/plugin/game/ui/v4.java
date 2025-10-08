package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y4 f133347d;

    public v4(y4 y4Var) {
        this.f133347d = y4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f133347d.notifyDataSetChanged();
    }
}
