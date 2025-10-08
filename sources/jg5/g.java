package jg5;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Polygon;
import java.util.List;

/* loaded from: classes11.dex */
public class g implements Polygon {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.Polygon f279864a;

    public g(com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon) {
        this.f279864a = polygon;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public boolean contains(LatLng latLng) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.contains(x.f(latLng));
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public int getFillColor() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.getFillColor();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon, com.tencent.mapsdk.raster.model.IOverlay
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.getId();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public int getLevel() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.getLevel();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public List getPoints() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return x.b(polygon.getPoints());
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public int getStrokeColor() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.getStrokeColor();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public float getStrokeWidth() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.getStrokeWidth();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public float getZIndex() {
        if (this.f279864a != null) {
            return r0.getZIndex();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon, com.tencent.mapsdk.raster.model.IOverlay
    public boolean isVisible() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            return polygon.isVisible();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon, com.tencent.mapsdk.raster.model.IOverlay
    public void remove() {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.remove();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setFillColor(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setFillColor(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setLevel(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setLevel(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setPoints(List list) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setPoints(x.g(list));
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setStrokeColor(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setStrokeColor(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setStrokeWidth(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            polygon.setStrokeWidth(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon, com.tencent.mapsdk.raster.model.IOverlay
    public void setVisible(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setVisible(z16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polygon
    public void setZIndex(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polygon polygon = this.f279864a;
        if (polygon != null) {
            polygon.setZIndex((int) f16);
        }
    }
}
