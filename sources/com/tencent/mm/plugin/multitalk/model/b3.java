package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public lm0.c f141087a;

    /* renamed from: b, reason: collision with root package name */
    public SurfaceTexture f141088b;

    /* renamed from: c, reason: collision with root package name */
    public Surface f141089c;

    /* renamed from: d, reason: collision with root package name */
    public HandlerThread f141090d;

    /* renamed from: e, reason: collision with root package name */
    public um0.h f141091e;

    /* renamed from: f, reason: collision with root package name */
    public Handler f141092f;

    /* renamed from: g, reason: collision with root package name */
    public int f141093g = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f141094h = 1;

    /* renamed from: i, reason: collision with root package name */
    public rm0.c f141095i;

    public final void a(final di5.a task) {
        kotlin.jvm.internal.o.g(task, "task");
        Handler handler = this.f141092f;
        if (handler != null) {
            handler.post(new Runnable(task) { // from class: com.tencent.mm.plugin.multitalk.model.y2

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f141404d;

                {
                    kotlin.jvm.internal.o.g(task, "function");
                    this.f141404d = task;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f141404d.invoke();
                }
            });
        }
    }
}
