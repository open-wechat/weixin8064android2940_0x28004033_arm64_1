package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

/* loaded from: classes4.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final lf0.g f155664a;

    public p0(int i16, long j16, int i17, String str, int i18, long j17, int i19) {
        lf0.g gVar = new lf0.g();
        this.f155664a = gVar;
        try {
            lf0.g gVar2 = new lf0.g();
            gVar2.h("cid", str);
            gVar2.o(gl.m.COL_EXPOSURECOUNT, i18);
            gVar2.p("stayTime", j17);
            gVar2.o("clickCount", i19);
            gVar.o(gl.m.COL_EXPOSURECOUNT, i16);
            gVar.p("stayTime", j16);
            gVar.o("clickCount", i17);
            gVar.h("btnInfo", gVar2);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", th6.toString(), null);
        }
    }
}
