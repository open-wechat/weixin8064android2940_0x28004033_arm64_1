package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;

/* loaded from: classes13.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f77255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(y7 y7Var) {
        super(0);
        this.f77255d = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = v4.f.f378129g;
        int i17 = AudioAttributesCompat.f7368b;
        v4.b cVar = Build.VERSION.SDK_INT >= 26 ? new v4.c() : new v4.b();
        cVar.a(1);
        cVar.f378109a.setLegacyStreamType(3);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat(cVar.build());
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) ((oh5.n) this.f77255d.f77303i).getValue();
        Handler handler = new Handler(Looper.getMainLooper());
        if (onAudioFocusChangeListener != null) {
            return new v4.f(2, onAudioFocusChangeListener, handler, audioAttributesCompat, false);
        }
        throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
    }
}
