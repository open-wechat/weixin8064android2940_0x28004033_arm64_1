package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.media.AudioManager;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176282f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(Activity activity, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176280d = activity;
        this.f176281e = jVar;
        this.f176282f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f176280d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        HashMap map = new HashMap();
        map.put("data", Float.valueOf(streamVolume / streamMaxVolume));
        gj4.g gVar = this.f176281e.f247399d;
        gj4.y2 y2Var = this.f176282f;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "getVolume, maxVolume=" + streamMaxVolume + ", volume=" + streamVolume, null);
        return oh5.f0.f319900a;
    }
}
