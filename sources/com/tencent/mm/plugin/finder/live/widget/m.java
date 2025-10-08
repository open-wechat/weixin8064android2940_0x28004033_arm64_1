package com.tencent.mm.plugin.finder.live.widget;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f112462d;

    public m(d0 d0Var) {
        this.f112462d = d0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f112462d.E();
    }
}
