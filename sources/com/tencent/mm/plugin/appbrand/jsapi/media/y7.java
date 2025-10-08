package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes8.dex */
public final class y7 extends a8 {

    /* renamed from: g */
    public final String f77301g;

    /* renamed from: h */
    public final oh5.g f77302h;

    /* renamed from: i */
    public final oh5.g f77303i;

    /* renamed from: m */
    public final oh5.g f77304m;

    public y7(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f77301g = "MicroMsg.WxaAudioFocusService#" + hashCode();
        this.f77302h = oh5.h.a(new u7(context, this));
        this.f77303i = oh5.h.a(new x7(this));
        this.f77304m = oh5.h.a(new v7(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public boolean a() {
        oh5.g gVar = this.f77302h;
        if (((AudioManager) ((oh5.n) gVar).getValue()) == null) {
            return false;
        }
        AudioManager audioManager = (AudioManager) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(audioManager);
        return 1 == v4.h.a(audioManager, (v4.f) ((oh5.n) this.f77304m).getValue());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public String c() {
        return this.f77301g;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public boolean g() {
        oh5.g gVar = this.f77302h;
        if (((AudioManager) ((oh5.n) gVar).getValue()) == null) {
            return false;
        }
        AudioManager audioManager = (AudioManager) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(audioManager);
        return 1 == v4.h.b(audioManager, (v4.f) ((oh5.n) this.f77304m).getValue());
    }
}
