package com.tencent.mapsdk.raster.model;

/* loaded from: classes11.dex */
public interface TileProvider {
    public static final Tile NO_TILE = new Tile(-1, -1, null);

    Tile getTile(int i16, int i17, int i18);
}
