package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mapsdk.raster.model.IndoorLevel;

/* loaded from: classes12.dex */
public final class i implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final IndoorLevel f136151d;

    public i(CustomIndoorPicker customIndoorPicker, IndoorLevel level) {
        kotlin.jvm.internal.o.g(level, "level");
        this.f136151d = level;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
