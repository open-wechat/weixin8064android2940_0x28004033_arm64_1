package jg5;

import android.graphics.DashPathEffect;
import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.mapsdk.raster.model.LatLng;

/* loaded from: classes11.dex */
public class b implements Circle {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.Circle f279855a;

    public b(com.tencent.tencentmap.mapsdk.maps.model.Circle circle) {
        this.f279855a = circle;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public boolean contains(LatLng latLng) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.contains(x.f(latLng));
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public LatLng getCenter() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return x.a(circle.getCenter());
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public int getFillColor() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getFillColor();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle, com.tencent.mapsdk.raster.model.IOverlay
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getId();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public int getLevel() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getLevel();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public double getRadius() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getRadius();
        }
        return 0.0d;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public int getStrokeColor() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getStrokeColor();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public boolean getStrokeDash() {
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public DashPathEffect getStrokeDashPathEffect() {
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public float getStrokeWidth() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.getStrokeWidth();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public float getZIndex() {
        if (this.f279855a != null) {
            return r0.getZIndex();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle, com.tencent.mapsdk.raster.model.IOverlay
    public boolean isVisible() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            return circle.isVisible();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Circle, com.tencent.mapsdk.raster.model.IOverlay
    public void remove() {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.remove();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setCenter(LatLng latLng) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setCenter(x.f(latLng));
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setFillColor(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setFillColor(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setLevel(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setLevel(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setRadius(double d16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setRadius(d16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setStrokeColor(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setStrokeColor(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setStrokeDash(boolean z16) {
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setStrokeWidth(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            circle.setStrokeWidth(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle, com.tencent.mapsdk.raster.model.IOverlay
    public void setVisible(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setVisible(z16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void setZIndex(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Circle circle = this.f279855a;
        if (circle != null) {
            circle.setZIndex((int) f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Circle
    public void strokeDashPathEffect(DashPathEffect dashPathEffect) {
    }
}
