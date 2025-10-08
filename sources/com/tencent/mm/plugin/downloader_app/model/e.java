package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f91902e;

    public e(Context context, q0 q0Var) {
        this.f91901d = context;
        this.f91902e = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        o.b(this.f91901d, this.f91902e, false);
    }
}
