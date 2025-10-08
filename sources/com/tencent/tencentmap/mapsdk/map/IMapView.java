package com.tencent.tencentmap.mapsdk.map;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.tencentmap.mapsdk.map.MapView;

/* loaded from: classes11.dex */
public interface IMapView {
    void addView(View view, MapView.LayoutParams layoutParams);

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    TencentMap getMap();

    @Deprecated
    MapController getMapController();

    View getMapView();

    Projection getProjection();

    UiSettings getUiSettings();

    void onCreate(Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onLowMemory();

    void onPause();

    void onRestart();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onSizeChanged(int i16, int i17, int i18, int i19);

    void onStart();

    void onStop();

    void onSurfaceChanged(Object obj, int i16, int i17);

    boolean onTouchEvent(MotionEvent motionEvent);

    void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams);
}
