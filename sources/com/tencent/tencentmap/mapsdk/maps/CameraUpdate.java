package com.tencent.tencentmap.mapsdk.maps;

import com.tencent.tencentmap.mapsdk.maps.model.CamerParameter;

/* loaded from: classes11.dex */
public final class CameraUpdate {
    private final CamerParameter camerPara;

    public CameraUpdate(CamerParameter camerParameter) {
        this.camerPara = camerParameter;
    }

    public final CamerParameter getParams() {
        return this.camerPara;
    }

    public final String toString() {
        return "CameraUpdate{camerPara=" + this.camerPara + '}';
    }
}
