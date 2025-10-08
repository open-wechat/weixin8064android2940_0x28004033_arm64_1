package com.tencent.mm.legacy.app;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f64505d;

    public l0(m0 m0Var, Runnable runnable) {
        this.f64505d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f64505d.run();
    }
}
