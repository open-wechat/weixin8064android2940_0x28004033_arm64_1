package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class l9 implements com.tencent.mm.pluginsdk.ui.tools.t3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f189105d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ga f189106e;

    public l9(w9 w9Var, ga gaVar) {
        this.f189105d = w9Var;
        this.f189106e = gaVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.t3
    public final void r(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "seek completed", null);
        if (z16) {
            ga holder = this.f189106e;
            kotlin.jvm.internal.o.f(holder, "$holder");
            w9.D(this.f189105d, holder);
        }
    }
}
