package com.tencent.mapsdk.internal;

/* loaded from: classes6.dex */
public enum ls {
    NONE(-1),
    SATELLITE(0),
    DEM(1),
    MAP(2),
    STREET_VIEW_ROAD(3),
    TRAFFIC_NETWORK(4),
    INDOOR_BUILDINGS(5),
    LANDMARK(6),
    TILE_OVERLAY(7),
    INDOOR_CONFIG(8),
    NUM(9);


    /* renamed from: l, reason: collision with root package name */
    private final int f31811l;

    ls(int i16) {
        this.f31811l = i16;
    }

    private static ls a(int i16) {
        for (ls lsVar : values()) {
            if (lsVar.f31811l == i16) {
                return lsVar;
            }
        }
        return NONE;
    }

    private int a() {
        return this.f31811l;
    }
}
