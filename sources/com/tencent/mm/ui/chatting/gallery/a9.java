package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class a9 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d74.d f188796d;

    public a9(d74.d dVar) {
        this.f188796d = dVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onPause: loss focus canDuck " + z16, null);
        this.f188796d.setMute(true);
    }

    @Override // ho4.f
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onResume: gain focus", null);
        this.f188796d.setMute(false);
    }

    @Override // ho4.f
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onStop: loss focus", null);
    }
}
