package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.media.AudioManager;

/* loaded from: classes8.dex */
public final class w7 implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f77271d;

    public w7(y7 y7Var) {
        this.f77271d = y7Var;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i16) {
        y7 y7Var = this.f77271d;
        com.tencent.mm.sdk.platformtools.m2.j(y7Var.f77301g, "onAudioFocusChange, focusChange: " + i16, null);
        if (i16 == -3 || i16 == -2) {
            y7Var.d();
        } else if (i16 == -1) {
            y7Var.f();
        } else {
            if (i16 != 1) {
                return;
            }
            y7Var.e();
        }
    }
}
