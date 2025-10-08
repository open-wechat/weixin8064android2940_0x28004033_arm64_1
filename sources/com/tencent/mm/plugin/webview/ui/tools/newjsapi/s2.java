package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.media.AudioManager;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f176375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176377g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Activity activity, float f16, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176374d = activity;
        this.f176375e = f16;
        this.f176376f = jVar;
        this.f176377g = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f176374d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f16 = this.f176375e;
        sn.a.c(audioManager, 3, (int) (streamMaxVolume * f16), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "setVolume, maxVolume=" + streamMaxVolume + ", volume=" + f16, null);
        gj4.g gVar = this.f176376f.f247399d;
        gj4.y2 y2Var = this.f176377g;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return oh5.f0.f319900a;
    }
}
