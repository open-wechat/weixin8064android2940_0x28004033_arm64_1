package com.tencent.mm.ui.chatting;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public class i4 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f189606d;

    public i4(d4 d4Var) {
        this.f189606d = d4Var;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "optRecord finish", null);
        this.f189606d.H(obj);
    }
}
