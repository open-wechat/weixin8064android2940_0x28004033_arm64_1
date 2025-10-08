package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class e8 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f121417d;

    public e8(kotlinx.coroutines.q qVar) {
        this.f121417d = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Result.Companion companion = Result.INSTANCE;
        this.f121417d.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
