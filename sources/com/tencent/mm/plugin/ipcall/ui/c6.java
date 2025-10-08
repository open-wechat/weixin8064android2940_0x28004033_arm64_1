package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class c6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f134300d;

    public c6(l6 l6Var) {
        this.f134300d = l6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f134300d.f134449w.finish();
    }
}
