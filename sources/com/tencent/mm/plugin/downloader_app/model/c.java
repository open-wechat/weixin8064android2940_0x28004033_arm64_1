package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f91897d;

    /* renamed from: e */
    public final /* synthetic */ q0 f91898e;

    public c(Context context, q0 q0Var) {
        this.f91897d = context;
        this.f91898e = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        o.b(this.f91897d, this.f91898e, false);
    }
}
