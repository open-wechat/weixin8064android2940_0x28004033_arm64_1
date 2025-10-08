package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class b9 implements com.tencent.mm.pluginsdk.ui.tools.v3 {

    /* renamed from: d */
    public final /* synthetic */ w9 f188818d;

    /* renamed from: e */
    public final /* synthetic */ ga f188819e;

    public b9(w9 w9Var, ga gaVar) {
        this.f188818d = w9Var;
        this.f188819e = gaVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v3
    public final void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "First video frame has been rendered", null);
        w9.D(this.f188818d, this.f188819e);
    }
}
