package jg5;

import com.tencent.mapsdk.raster.model.TileOverlay;

/* loaded from: classes11.dex */
public class t implements TileOverlay {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.TileOverlay f279899a;

    public t(com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay) {
        this.f279899a = tileOverlay;
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public void clearTileCache() {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.clearTileCache();
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return null;
        }
        return tileOverlay.getId();
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public void reload() {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.reload();
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public void remove() {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.remove();
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public void setDiskCacheDir(String str) {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.setDiskCacheDir(str);
    }

    @Override // com.tencent.mapsdk.raster.model.TileOverlay
    public void setZindex(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.TileOverlay tileOverlay = this.f279899a;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.setZindex(i16);
    }
}
