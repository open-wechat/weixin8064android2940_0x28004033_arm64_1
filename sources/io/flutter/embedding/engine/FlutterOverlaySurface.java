package io.flutter.embedding.engine;

import android.view.Surface;

/* loaded from: classes12.dex */
public class FlutterOverlaySurface {

    /* renamed from: id, reason: collision with root package name */
    private final int f271279id;
    private final Surface surface;

    public FlutterOverlaySurface(int i16, Surface surface) {
        this.f271279id = i16;
        this.surface = surface;
    }

    public int getId() {
        return this.f271279id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
