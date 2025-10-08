package c13;

import android.graphics.Point;
import android.view.View;
import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.tencentmap.mapsdk.map.CameraUpdate;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes13.dex */
public interface h {
    void addPinView(View view, double d16, double d17);

    void addView(Object obj, double d16, double d17, String str);

    void animateCamera(CameraUpdate cameraUpdate);

    void clean();

    void destroy();

    Circle drawAccuracyCircle(double d16, double d17, double d18);

    void enableIndoorLevelPick(boolean z16);

    Collection getChilds();

    f getIController();

    int getMapCenterX();

    int getMapCenterY();

    Point getPointByGeoPoint(double d16, double d17);

    Set getTags();

    Object getViewByItag(String str);

    i getViewManager();

    int getZoom();

    int getZoomLevel();

    void invalidate();

    void removeView(View view);

    Object removeViewByTag(String str);

    void setBuiltInZoomControls(boolean z16);

    void setCanRotate(boolean z16);

    void setLogoMargin(int[] iArr);

    void setMapAnchor(float f16, float f17);

    void setMapViewOnTouchListener(View.OnTouchListener onTouchListener);

    void setMarkerClickListener(View view, TencentMap.OnMarkerClickListener onMarkerClickListener);

    void updateLocaitonPinLayout(View view, double d16, double d17);

    void updateMarkerView(View view);

    void zoomToSpan(double d16, double d17, double d18, double d19);
}
