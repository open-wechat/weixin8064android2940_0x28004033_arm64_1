package com.tencent.mm.plugin.lite.jsapi.comms;

/* loaded from: classes6.dex */
public final class e6 implements p53.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f135036a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f135037b;

    public e6(String str, kotlin.jvm.internal.f0 f0Var, Runnable runnable) {
        this.f135036a = f0Var;
        this.f135037b = runnable;
    }

    @Override // p53.y0
    public final void a() {
        kotlin.jvm.internal.f0 f0Var = this.f135036a;
        int i16 = f0Var.f292775d - 1;
        f0Var.f292775d = i16;
        if (i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppSendVideoMessage", "doShareVideoAfterSelectConversation, send video done", null);
            this.f135037b.run();
        }
    }
}
