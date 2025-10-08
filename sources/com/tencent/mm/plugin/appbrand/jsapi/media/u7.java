package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes8.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f77242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y7 f77243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(Context context, y7 y7Var) {
        super(0);
        this.f77242d = context;
        this.f77243e = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f77242d.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f77243e.f77301g, "audioManager is null", null);
        }
        return audioManager;
    }
}
