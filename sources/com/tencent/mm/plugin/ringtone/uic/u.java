package com.tencent.mm.plugin.ringtone.uic;

/* loaded from: classes9.dex */
public final class u implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f149159d;

    public u(v vVar) {
        this.f149159d = vVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "onPause, loss audio focus", null);
        this.f149159d.B3();
    }

    @Override // ho4.f
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "onResume, gain audio focus", null);
        this.f149159d.C3();
    }

    @Override // ho4.f
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataUIC", "onStop, loss audio focus", null);
        this.f149159d.B3();
    }
}
