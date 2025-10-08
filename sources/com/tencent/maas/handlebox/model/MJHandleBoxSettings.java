package com.tencent.maas.handlebox.model;

import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.MJEdgeInsets;

/* loaded from: classes6.dex */
public class MJHandleBoxSettings {

    /* renamed from: a, reason: collision with root package name */
    public final Vec2 f29544a;

    /* renamed from: b, reason: collision with root package name */
    public final Vec2 f29545b;

    /* renamed from: c, reason: collision with root package name */
    public final MJEdgeInsets f29546c;

    /* renamed from: d, reason: collision with root package name */
    public final Vec2 f29547d;

    /* renamed from: e, reason: collision with root package name */
    public final float f29548e;

    public MJHandleBoxSettings(Vec2 vec2, Vec2 vec22, MJEdgeInsets mJEdgeInsets, Vec2 vec23, float f16) {
        this.f29544a = vec2;
        this.f29545b = vec22;
        this.f29546c = mJEdgeInsets;
        this.f29547d = vec23;
        this.f29548e = f16;
    }

    public Vec2 getContentSize() {
        return this.f29545b;
    }

    public MJEdgeInsets getEdgeInsets() {
        return this.f29546c;
    }

    public Vec2 getPosition() {
        return this.f29544a;
    }

    public float getRotation() {
        return this.f29548e;
    }

    public Vec2 getScale() {
        return this.f29547d;
    }

    public String toString() {
        return "MJHandleBoxSettings{position=" + this.f29544a + ", contentSize=" + this.f29545b + ", edgeInsets=" + this.f29546c + ", scale=" + this.f29547d + ", rotation=" + this.f29548e + '}';
    }
}
