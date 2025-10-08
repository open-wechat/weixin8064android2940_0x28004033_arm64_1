package com.tencent.maas.moviecomposing;

import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.MJEdgeInsets;

/* loaded from: classes6.dex */
public class HandleBoxSettings {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29831a;

    /* renamed from: b, reason: collision with root package name */
    public final Vec2 f29832b;

    /* renamed from: c, reason: collision with root package name */
    public final Vec2 f29833c;

    /* renamed from: d, reason: collision with root package name */
    public final Vec2 f29834d;

    /* renamed from: e, reason: collision with root package name */
    public final float f29835e;

    /* renamed from: f, reason: collision with root package name */
    public final MJEdgeInsets f29836f;

    /* renamed from: g, reason: collision with root package name */
    public final int f29837g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f29838h;

    private HandleBoxSettings(boolean z16, Vec2 vec2, Vec2 vec22, Vec2 vec23, float f16, MJEdgeInsets mJEdgeInsets, int i16, boolean z17) {
        this.f29831a = z16;
        this.f29832b = vec2;
        this.f29833c = vec22;
        this.f29834d = vec23;
        this.f29835e = f16;
        this.f29836f = mJEdgeInsets;
        this.f29837g = i16;
        this.f29838h = z17;
    }

    public String toString() {
        return "HandleBoxSettings{isVisible=" + this.f29831a + ", contentSize=" + this.f29832b + ", position=" + this.f29833c + ", scale=" + this.f29834d + ", rotation=" + this.f29835e + ", edgeInsets=" + this.f29836f + ", enabledButtonIDBits=" + this.f29837g + ", isNormalized=" + this.f29838h + '}';
    }
}
