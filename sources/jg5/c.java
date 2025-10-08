package jg5;

import com.tencent.mapsdk.raster.model.CustomLayer;

/* loaded from: classes11.dex */
public class c implements CustomLayer {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.CustomLayer f279856a;

    public c(com.tencent.tencentmap.mapsdk.maps.model.CustomLayer customLayer) {
        this.f279856a = customLayer;
    }

    @Override // com.tencent.mapsdk.raster.model.CustomLayer
    public void clearDiskCache() {
        com.tencent.tencentmap.mapsdk.maps.model.CustomLayer customLayer = this.f279856a;
        if (customLayer == null) {
            return;
        }
        customLayer.clearDiskCache();
    }

    @Override // com.tencent.mapsdk.raster.model.CustomLayer
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.CustomLayer customLayer = this.f279856a;
        if (customLayer == null) {
            return null;
        }
        return customLayer.getId();
    }

    @Override // com.tencent.mapsdk.raster.model.CustomLayer
    public void reload() {
        com.tencent.tencentmap.mapsdk.maps.model.CustomLayer customLayer = this.f279856a;
        if (customLayer == null) {
            return;
        }
        customLayer.reload();
    }

    @Override // com.tencent.mapsdk.raster.model.CustomLayer
    public void remove() {
        com.tencent.tencentmap.mapsdk.maps.model.CustomLayer customLayer = this.f279856a;
        if (customLayer == null) {
            return;
        }
        customLayer.remove();
    }
}
