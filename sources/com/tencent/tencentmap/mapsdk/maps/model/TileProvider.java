package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public interface TileProvider {
    public static final Tile NO_TILE = Tile.EMPTY_TILE;

    Tile getTile(int i16, int i17, int i18);
}
