package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f76929d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        boolean zNa = true;
        if (e0Var != null) {
            zNa = ((oy1.e) e0Var).Na(iw1.d0.clicfg_appbrand_android_use_audio_focus_service, true);
        }
        Boolean boolValueOf = Boolean.valueOf(zNa);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAudioFocusServiceFactory", "useAudioFocusService#get, " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
