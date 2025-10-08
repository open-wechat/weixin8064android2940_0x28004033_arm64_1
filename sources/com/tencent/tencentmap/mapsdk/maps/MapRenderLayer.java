package com.tencent.tencentmap.mapsdk.maps;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.tencentmap.mapsdk.maps.model.MapViewType;

/* loaded from: classes11.dex */
public class MapRenderLayer extends MapView {
    public MapRenderLayer(Context context, TencentMapOptions tencentMapOptions) {
        super(context, tencentMapOptions);
        if (tencentMapOptions != null) {
            int extSurfaceWidth = tencentMapOptions.getExtSurfaceWidth();
            if (extSurfaceWidth > 0) {
                setLeft(0);
                setRight(extSurfaceWidth);
            }
            int extSurfaceHeight = tencentMapOptions.getExtSurfaceHeight();
            if (extSurfaceHeight > 0) {
                setTop(0);
                setBottom(extSurfaceHeight);
            }
        }
        onResume();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView
    public final MapViewType getViewType() {
        return MapViewType.RenderLayer;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.MapView
    public final void onSurfaceChanged(Object obj, int i16, int i17) {
        if ((obj instanceof Surface) || (obj instanceof SurfaceTexture) || (obj instanceof SurfaceHolder)) {
            super.onSurfaceChanged(obj, i16, i17);
        }
    }
}
