package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class q1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f75225d;

    public q1(kotlinx.coroutines.q qVar) {
        this.f75225d = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kotlinx.coroutines.q qVar = this.f75225d;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }
}
