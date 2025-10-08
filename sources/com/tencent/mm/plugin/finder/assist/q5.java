package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class q5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f97013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f97014e;

    public q5(Activity activity, di5.a aVar) {
        this.f97013d = activity;
        this.f97014e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        bv4.m mVarC = bv4.n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((j0) mVarC).Jg(this.f97013d, null);
        di5.a aVar = this.f97014e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
