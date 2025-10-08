package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile q3 f74686a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile HandlerThread f74687b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f74688c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Set f74689d = new ConcurrentSkipListSet();

    public static void a() {
        if (f74687b == null) {
            int i16 = wd5.i.f391268b;
            f74687b = wd5.f.a("app_brand_audio_player", 5);
            f74687b.start();
            f65.i.c("app_brand_audio_player", new f65.j(f74687b.getLooper(), "app_brand_audio_player"));
        }
        f74686a = new q3(f74687b.getLooper());
    }
}
