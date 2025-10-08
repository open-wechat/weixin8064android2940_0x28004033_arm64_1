package com.tencent.mm.plugin.announcement;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ d f70344d;

    public c(d dVar) {
        this.f70344d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f70344d.f70347b.L6();
    }
}
