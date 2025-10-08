package com.tencent.map.lib.models;

/* loaded from: classes6.dex */
public enum DataSource {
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

    private final int mValue;

    DataSource(int i16) {
        this.mValue = i16;
    }

    public static DataSource get(int i16) {
        for (DataSource dataSource : values()) {
            if (dataSource.mValue == i16) {
                return dataSource;
            }
        }
        return NONE;
    }

    public final int getValue() {
        return this.mValue;
    }
}
