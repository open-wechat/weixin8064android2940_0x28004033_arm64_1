package jg5;

import com.tencent.mapsdk.raster.model.BitmapDescriptor;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* loaded from: classes11.dex */
public class f implements Polyline {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.Polyline f279863a;

    public f(com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline) {
        this.f279863a = polyline;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void eraseTo(int i16, LatLng latLng) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline == null) {
            return;
        }
        polyline.eraseTo(i16, x.f(latLng));
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public int getColor() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return polyline.getColor();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline, com.tencent.mapsdk.raster.model.IOverlay
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return polyline.getId();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public int getLevel() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return polyline.getLevel();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public List getPoints() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return x.b(polyline.getPoints());
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public float getWidth() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return polyline.getWidth();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public float getZIndex() {
        if (this.f279863a != null) {
            return r0.getZIndex();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public boolean isDottedLine() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        return (polyline == null || polyline.getPattern() == null) ? false : true;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public boolean isGeodesic() {
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline, com.tencent.mapsdk.raster.model.IOverlay
    public boolean isVisible() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            return polyline.isVisible();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline, com.tencent.mapsdk.raster.model.IOverlay
    public void remove() {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.remove();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setColor(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.setColor(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setColorTexture(BitmapDescriptor bitmapDescriptor) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline == null) {
            return;
        }
        polyline.setColorTexture(BitmapDescriptorFactory.fromBitmap(bitmapDescriptor.getBitmap()));
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setDottedLine(boolean z16) {
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setEraseable(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline == null) {
            return;
        }
        polyline.setEraseable(z16);
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setGeodesic(boolean z16) {
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setLevel(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.setLevel(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setPoints(List list) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.setPoints(x.g(list));
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline, com.tencent.mapsdk.raster.model.IOverlay
    public void setVisible(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.setVisible(z16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setWidth(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            polyline.setWidth(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Polyline
    public void setZIndex(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Polyline polyline = this.f279863a;
        if (polyline != null) {
            polyline.setZIndex((int) f16);
        }
    }
}
