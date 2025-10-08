package com.tencent.tencentmap.mapsdk.maps.model;

import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.exception.NetErrorException;
import java.net.URL;

/* loaded from: classes11.dex */
public abstract class UrlTileProvider implements TileProvider {
    private static final boolean DEBUG = false;
    private static final String TAG = "UrlTileProvider";
    private final int mHeight;
    private final int mWidth;

    public UrlTileProvider() {
        this(256, 256);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.TileProvider
    public final Tile getTile(int i16, int i17, int i18) {
        URL tileUrl = getTileUrl(i16, i17, i18);
        Tile tile = TileProvider.NO_TILE;
        if (tileUrl == null) {
            return tile;
        }
        NetResponse netResponseRequestTileData = requestTileData(tileUrl.toString());
        byte[] bArr = null;
        if (netResponseRequestTileData != null) {
            if (!netResponseRequestTileData.available()) {
                return netResponseRequestTileData.exception instanceof NetErrorException ? netResponseRequestTileData.statusCode == 404 ? tile : new Tile(this.mWidth, this.mHeight, null) : netResponseRequestTileData.statusCode == 404 ? tile : new Tile(this.mWidth, this.mHeight, null);
            }
            bArr = netResponseRequestTileData.data;
        }
        Tile tile2 = (bArr == null || bArr.length == 0) ? tile : new Tile(this.mWidth, this.mHeight, bArr);
        return tile2.equals(tile) ? Tile.EMPTY_TILE : tile2;
    }

    public abstract URL getTileUrl(int i16, int i17, int i18);

    public NetResponse requestTileData(String str) {
        try {
            return NetManager.getInstance().builder().url(str).doGet();
        } catch (Exception unused) {
            return null;
        }
    }

    public UrlTileProvider(int i16, int i17) {
        this.mWidth = i16;
        this.mHeight = i17;
    }
}
