package com.tencent.mm.app.plugin;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ c f51047d;

    public b(c cVar) {
        this.f51047d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f51047d.f51048d.a(false, null);
    }
}
