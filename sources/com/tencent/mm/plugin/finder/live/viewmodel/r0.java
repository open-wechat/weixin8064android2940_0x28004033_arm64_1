package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class r0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f110902d;

    public r0(a1 a1Var) {
        this.f110902d = a1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Activity context = this.f110902d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kotlinx.coroutines.y0.e(((u) zVar.a((AppCompatActivity) context).a(u.class)).C3().getSecurityDataScope(), null, 1, null);
    }
}
