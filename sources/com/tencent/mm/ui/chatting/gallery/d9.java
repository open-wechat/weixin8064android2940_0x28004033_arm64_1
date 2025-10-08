package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class d9 implements com.tencent.mm.pluginsdk.ui.tools.s3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f188864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ga f188865e;

    public d9(w9 w9Var, ga gaVar) {
        this.f188864d = w9Var;
        this.f188865e = gaVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.s3
    public final void k(int i16, int i17) {
        ga gaVar = this.f188865e;
        w9 w9Var = this.f188864d;
        if (i16 == 701) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "on buffering start", null);
            w9Var.J(gaVar);
        } else {
            if (i16 != 702) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "on buffering end", null);
            w9.D(w9Var, gaVar);
        }
    }
}
