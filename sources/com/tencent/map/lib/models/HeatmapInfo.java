package com.tencent.map.lib.models;

import com.tencent.map.sdk.utilities.visualization.datamodels.WeightedLatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public class HeatmapInfo extends OverlayListenerInfo {
    private static final float DEFAULT_MAX_OPACITY = 1.0f;
    private static final int DEFAULT_MAX_ZOOM = 22;
    private static final float DEFAULT_MIN_OPACITY = 0.0f;
    private static final int DEFAULT_MIN_ZOOM = 3;
    protected int colorMapSize;
    protected float[] colorPoints;
    protected int[] colors;
    protected int maxZoom;
    protected int minZoom;
    protected float opacity;
    protected int radius;
    protected boolean visible;
    protected int activeIndex = 0;
    protected int level = 1;
    protected int zIndex = 0;
    protected int sample = 4;
    protected float maxHeight = 1000.0f;
    protected boolean draw3D = false;
    protected boolean intensityFlag = false;
    protected float maxIntensity = 0.0f;
    protected float minIntensity = 0.0f;
    protected boolean mAnimate = false;
    protected int mAnimateDuration = 5000;
    protected WeightedLatLng[] notes = new WeightedLatLng[0];
    protected int[] nodeIndexes = new int[0];

    public boolean isAnimate() {
        return this.mAnimate;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setActiveIndex(int i16) {
        this.activeIndex = i16;
    }

    public void setAnimate(boolean z16) {
        this.mAnimate = z16;
    }

    public void setAnimateTime(int i16) {
        this.mAnimateDuration = i16;
    }

    public void setColorPoints(float[] fArr) {
        this.colorPoints = fArr;
    }

    public void setColors(int[] iArr) {
        this.colors = iArr;
    }

    public void setDataList(List<Collection<WeightedLatLng>> list) {
        if (list == null) {
            this.notes = new WeightedLatLng[0];
            this.nodeIndexes = new int[0];
            return;
        }
        this.nodeIndexes = new int[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            Collection<WeightedLatLng> collection = list.get(i16);
            this.nodeIndexes[i16] = collection.size();
            arrayList.addAll(collection);
        }
        this.notes = (WeightedLatLng[]) arrayList.toArray(new WeightedLatLng[0]);
    }

    public void setDraw3D(boolean z16) {
        this.draw3D = z16;
    }

    public void setLevel(int i16) {
        if (i16 == 1 || i16 == 2) {
            this.level = i16;
        }
    }

    public void setMaxHeight(float f16) {
        this.maxHeight = f16;
    }

    public void setMaxZoom(int i16) {
        if (i16 <= 22) {
            this.maxZoom = i16;
        } else {
            this.maxZoom = 22;
        }
    }

    public void setMinZoom(int i16) {
        if (i16 >= 3) {
            this.minZoom = i16;
        } else {
            this.minZoom = 3;
        }
    }

    public void setOpacity(float f16) {
        if (f16 > 1.0f) {
            this.opacity = 1.0f;
        } else if (f16 < 0.0f) {
            this.opacity = 0.0f;
        } else {
            this.opacity = f16;
        }
    }

    public void setRadius(int i16) {
        this.radius = i16;
    }

    public void setSample(int i16) {
        this.sample = i16;
    }

    public void setVisible(boolean z16) {
        this.visible = z16;
    }

    public void setZoomLevelRange(int i16, int i17) {
        if (i16 <= i17) {
            setMinZoom(i16);
            setMaxZoom(i17);
        }
    }

    public void setzIndex(int i16) {
        this.zIndex = i16;
    }
}
