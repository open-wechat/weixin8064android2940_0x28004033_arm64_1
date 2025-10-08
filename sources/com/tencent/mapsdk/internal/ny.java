package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.HeatmapInfo;
import com.tencent.map.sdk.utilities.visualization.heatmap.GradientVectorOverlayProvider;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class ny extends HeatmapInfo implements ni {

    /* renamed from: a, reason: collision with root package name */
    GradientVectorOverlayProvider f32027a;

    public ny(GradientVectorOverlayProvider gradientVectorOverlayProvider) {
        this.f32027a = gradientVectorOverlayProvider;
        ArrayList arrayList = new ArrayList();
        arrayList.add(gradientVectorOverlayProvider.getData());
        setDataList(arrayList);
        this.radius = gradientVectorOverlayProvider.getRadius();
        this.colors = gradientVectorOverlayProvider.getColors();
        this.colorPoints = gradientVectorOverlayProvider.getColorPoints();
        this.colorMapSize = gradientVectorOverlayProvider.getColorMapSize();
        this.visible = gradientVectorOverlayProvider.isVisibility();
        this.opacity = gradientVectorOverlayProvider.getOpacity();
        this.maxZoom = gradientVectorOverlayProvider.getMaxZoom();
        this.minZoom = gradientVectorOverlayProvider.getMinZoom();
        this.maxHeight = gradientVectorOverlayProvider.getMaxHeight();
        this.draw3D = gradientVectorOverlayProvider.isEnable3D();
        this.maxIntensity = gradientVectorOverlayProvider.getMaxIntensity();
        this.minIntensity = gradientVectorOverlayProvider.getMinIntensity();
        this.intensityFlag = gradientVectorOverlayProvider.isIntensityFlag();
        this.mAnimate = gradientVectorOverlayProvider.isAnimate();
        this.mAnimateDuration = gradientVectorOverlayProvider.getAnimateDuration();
        this.level = gradientVectorOverlayProvider.getDisplayLevel();
        this.zIndex = gradientVectorOverlayProvider.getZIndex();
        this.outterVectorOverlayLoadListener = gradientVectorOverlayProvider.getVectorOverlayLoadedListener();
        int length = this.colors.length;
        int i16 = 0;
        while (true) {
            int[] iArr = this.colors;
            if (i16 >= iArr.length) {
                int length2 = this.colorPoints.length;
                int length3 = this.notes.length;
                int length4 = this.nodeIndexes.length;
                return;
            }
            int i17 = iArr[i16];
            i16++;
        }
    }

    private GradientVectorOverlayProvider a() {
        return this.f32027a;
    }
}
