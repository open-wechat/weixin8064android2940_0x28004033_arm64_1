package com.tencent.tencentmap.mapsdk.maps.model;

import com.tencent.map.lib.models.CommandFunctionModelClass;
import com.tencent.map.lib.models.ReturnInfoModelClass;

/* loaded from: classes11.dex */
public interface VectorOverlay extends IOverlay {

    public interface OnVectorOverlayClickListener {
        void onClicked(LatLng latLng, String str, String str2);
    }

    public interface OnVectorOverlayLoadListener {
        void onVectorOverlayLoaded(boolean z16);
    }

    void enableClick(boolean z16);

    ReturnInfoModelClass.ReturnStatus executeCommandFunction(CommandFunctionModelClass.BaseCommandFunction baseCommandFunction);

    String getType();

    boolean isClickEnabled();

    void remove();

    void setLevel(int i16);

    void setOpacity(float f16);

    void setVisibility(boolean z16);

    void setZIndex(int i16);
}
