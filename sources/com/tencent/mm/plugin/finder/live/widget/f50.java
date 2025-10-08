package com.tencent.mm.plugin.finder.live.widget;

import kotlin.Result;

/* loaded from: classes.dex */
public final class f50 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g50 f111775a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f111776b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f111777c;

    public f50(g50 g50Var, kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f111775a = g50Var;
        this.f111776b = c0Var;
        this.f111777c = qVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        String str = this.f111775a.I;
        StringBuilder sb6 = new StringBuilder("[showPublicConfirmDialog] isConfirmClick = ");
        kotlin.jvm.internal.c0 c0Var = this.f111776b;
        sb6.append(c0Var.f292771d);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Result.Companion companion = Result.INSTANCE;
        this.f111777c.resumeWith(Result.m311constructorimpl(Boolean.valueOf(c0Var.f292771d)));
    }
}
