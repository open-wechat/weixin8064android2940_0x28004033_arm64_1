package com.tencent.map.lib.models;

import com.tencent.map.sdk.utilities.visualization.datamodels.TrailLatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public class TrailOverlayInfo extends OverlayListenerInfo {
    private static final int DEFAULT_MAX_ZOOM = 22;
    private static final int DEFAULT_MIN_ZOOM = 3;
    protected float[] colorPoints;
    protected int[] colors;
    protected int mType = 0;
    protected int mZIndex = 0;
    protected int activeIndex = 0;
    protected float mOpacity = 1.0f;
    protected boolean mVisibility = true;
    protected int mMinZoom = 3;
    protected int mMaxZoom = 22;
    protected int mDisplayLevel = 1;
    protected float mWidth = 4.0f;
    protected boolean mAnimate = true;
    protected int mHighLightDuration = 5000;
    protected int mAnimateStartTime = 0;
    protected int mAnimateEndTime = 2000;
    protected int mAnimateColor = -16776961;
    protected int colorMapSize = 200;
    protected float mPlayRatio = 1.0f;
    protected int mPulseInterval = 200;
    protected TrailLatLng[] notes = new TrailLatLng[0];
    protected int[] nodeIndexes = new int[0];

    public int getAnimateColor() {
        return this.mAnimateColor;
    }

    public boolean getIsAnimate() {
        return this.mAnimate;
    }

    public boolean isVisible() {
        return this.mVisibility;
    }

    public void setActiveDataIndex(int i16) {
        this.activeIndex = i16;
    }

    public void setAnimate(boolean z16) {
        this.mAnimate = z16;
    }

    public void setAnimateColor(int i16) {
        this.mAnimateColor = i16;
    }

    public void setAnimateEndTime(int i16) {
        this.mAnimateEndTime = i16;
    }

    public void setAnimateStartTime(int i16) {
        this.mAnimateStartTime = i16;
    }

    public void setDataList(List<Collection<TrailLatLng>> list) {
        if (list == null || list.size() == 0) {
            this.notes = new TrailLatLng[0];
            this.nodeIndexes = new int[0];
            return;
        }
        this.nodeIndexes = new int[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            Collection<TrailLatLng> collection = list.get(i16);
            this.nodeIndexes[i16] = collection.size();
            arrayList.addAll(collection);
        }
        this.notes = (TrailLatLng[]) arrayList.toArray(new TrailLatLng[0]);
    }

    public void setDisplayLevel(int i16) {
        this.mDisplayLevel = i16;
    }

    public void setHighLightDuration(int i16) {
        this.mHighLightDuration = i16;
    }

    public void setMaxZoom(int i16) {
        if (i16 <= 22) {
            this.mMaxZoom = i16;
        } else {
            this.mMaxZoom = 22;
        }
    }

    public void setMinZoom(int i16) {
        if (i16 >= 3) {
            this.mMinZoom = i16;
        } else {
            this.mMinZoom = 3;
        }
    }

    public void setNodes(TrailLatLng[] trailLatLngArr) {
        this.notes = trailLatLngArr;
    }

    public void setOpacity(float f16) {
        this.mOpacity = f16;
    }

    public void setPlayRatio(float f16) {
        this.mPlayRatio = f16;
    }

    public void setType(int i16) {
        this.mType = i16;
    }

    public void setVisibility(boolean z16) {
        this.mVisibility = z16;
    }

    public void setWidth(float f16) {
        this.mWidth = f16;
    }

    public void setZoomLevelRange(int i16, int i17) {
        if (i16 <= i17) {
            setMinZoom(i16);
            setMaxZoom(i17);
        }
    }

    public void setzIndex(int i16) {
        this.mZIndex = i16;
    }
}
