package jg5;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.Animation;
import com.tencent.mapsdk.raster.model.BitmapDescriptor;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Collision;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class e implements Marker {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.model.Marker f279860a;

    /* renamed from: b, reason: collision with root package name */
    public final r f279861b;

    /* renamed from: c, reason: collision with root package name */
    public MarkerCollisionRelationUnit f279862c;

    public e(r rVar, com.tencent.tencentmap.mapsdk.maps.model.Marker marker) {
        this.f279861b = rVar;
        this.f279860a = marker;
        if (rVar == null || rVar.f279878f == null) {
            return;
        }
        synchronized (e.class) {
            ((ArrayList) rVar.f279878f).add(marker);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public MarkerCollisionRelationUnit addCollisionUnit(MarkerOptions markerOptions) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.addCollisionUnit(markerOptions);
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public float getAlpha() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getAlpha();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public String getContentDescription() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getContentDescription();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker, com.tencent.mapsdk.raster.model.IOverlay
    public String getId() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        return marker != null ? marker.getId() : "";
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public int getLevel() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getLevel();
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public View getMarkerView() {
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public LatLng getPosition() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return x.a(marker.getPosition());
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public float getRotation() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getRotation();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public String getSnippet() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getSnippet();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public Object getTag() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getTag();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public String getTitle() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.getTitle();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public float getZIndex() {
        if (this.f279860a != null) {
            return r0.getZIndex();
        }
        return 0.0f;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void hideInfoWindow() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.hideInfoWindow();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public boolean isDraggable() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.isDraggable();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public boolean isInfoWindowShown() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.isInfoWindowShown();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker, com.tencent.mapsdk.raster.model.IOverlay
    public boolean isVisible() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            return marker.isVisible();
        }
        return false;
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void refreshInfoWindow() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.refreshInfoWindow();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker, com.tencent.mapsdk.raster.model.IOverlay
    public void remove() {
        List list;
        if (this.f279860a != null) {
            synchronized (e.class) {
                r rVar = this.f279861b;
                if (rVar != null && (list = rVar.f279878f) != null) {
                    ((ArrayList) list).remove(this.f279860a);
                }
            }
            removeCollisionUnit();
            this.f279860a.remove();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void removeCollisionUnit(MarkerCollisionRelationUnit markerCollisionRelationUnit) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.removeCollisionUnit(markerCollisionRelationUnit);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void set2Top() {
        r rVar = this.f279861b;
        if (rVar == null || rVar.f279878f == null) {
            return;
        }
        synchronized (e.class) {
            int size = ((ArrayList) this.f279861b.f279878f).size();
            Iterator it = ((ArrayList) this.f279861b.f279878f).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.tencent.tencentmap.mapsdk.maps.model.Marker marker = (com.tencent.tencentmap.mapsdk.maps.model.Marker) it.next();
                if (marker.getZIndex() != Integer.MAX_VALUE && marker.getZIndex() > size) {
                    size = marker.getZIndex();
                }
            }
            this.f279860a.setZIndex(size < Integer.MAX_VALUE ? size + 1 : Integer.MAX_VALUE);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setAlpha(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setAlpha(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setAnchor(float f16, float f17) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setAnchor(f16, f17);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setCollisions(Collision... collisionArr) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setCollisions(collisionArr);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setContentDescription(String str) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setContentDescription(str);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setDraggable(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setDraggable(z16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setGifIcon(Bitmap[] bitmapArr, boolean z16, int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker == null || bitmapArr == null) {
            return;
        }
        marker.setIconLooper(BitmapDescriptorFactory.fromBitmaps(bitmapArr), z16, i16);
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker == null || bitmapDescriptor == null) {
            return;
        }
        com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapDescriptor.getBitmap());
        bitmapDescriptorFromBitmap.getFormater().setScale(2);
        marker.setIcon(bitmapDescriptorFromBitmap);
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setInfoWindowHideAnimation(Animation animation) {
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setInfoWindowOffset(int i16, int i17) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setInfoWindowOffset(i16, i17);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setInfoWindowShowAnimation(Animation animation) {
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setLevel(int i16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setLevel(i16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setMarkerView(View view) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setIcon(BitmapDescriptorFactory.fromView(view));
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setPosition(LatLng latLng) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setPosition(x.f(latLng));
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setRotation(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setRotation(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setSnippet(String str) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setSnippet(str);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setTag(Object obj) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setTag(obj);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setTitle(String str) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setTitle(str);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker, com.tencent.mapsdk.raster.model.IOverlay
    public void setVisible(boolean z16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setVisible(z16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void setZIndex(float f16) {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.setZIndex(f16);
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void showInfoWindow() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            marker.showInfoWindow();
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void addCollisionUnit() {
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker != null) {
            this.f279862c = marker.addCollisionUnit(marker.getOptions());
        }
    }

    @Override // com.tencent.mapsdk.raster.model.Marker
    public void removeCollisionUnit() {
        MarkerCollisionRelationUnit markerCollisionRelationUnit;
        com.tencent.tencentmap.mapsdk.maps.model.Marker marker = this.f279860a;
        if (marker == null || (markerCollisionRelationUnit = this.f279862c) == null) {
            return;
        }
        marker.removeCollisionUnit(markerCollisionRelationUnit);
    }
}
