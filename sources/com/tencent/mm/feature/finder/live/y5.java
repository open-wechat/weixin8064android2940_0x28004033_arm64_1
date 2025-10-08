package com.tencent.mm.feature.finder.live;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f63165d;

    public y5(Continuation continuation) {
        this.f63165d = continuation;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Result.Companion companion = Result.INSTANCE;
        this.f63165d.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
