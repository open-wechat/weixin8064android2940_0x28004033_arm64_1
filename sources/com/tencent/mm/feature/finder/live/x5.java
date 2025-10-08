package com.tencent.mm.feature.finder.live;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f63153d;

    public x5(Continuation continuation) {
        this.f63153d = continuation;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Result.Companion companion = Result.INSTANCE;
        this.f63153d.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
