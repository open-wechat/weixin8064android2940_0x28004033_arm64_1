package com.tencent.mapsdk.raster.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class PolygonOptions {
    private List<Integer> pattern;
    private int strokeColor = -16777216;
    private int fillColor = -16777216;
    private float strokeWidth = 10.0f;
    private boolean isVisible = true;
    private float zIndex = 0.0f;
    private int iLevel = OverlayLevel.OverlayLevelAboveLabels;
    private final List<LatLng> points = new ArrayList();

    public PolygonOptions add(LatLng latLng) {
        if (latLng == null) {
            return this;
        }
        this.points.add(latLng);
        return this;
    }

    public PolygonOptions addAll(Iterable<LatLng> iterable) {
        if (iterable == null) {
            return this;
        }
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.points.add(it.next());
        }
        return this;
    }

    public PolygonOptions fillColor(int i16) {
        this.fillColor = i16;
        return this;
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public int getLevel() {
        return this.iLevel;
    }

    public List<Integer> getPattern() {
        return this.pattern;
    }

    public List<LatLng> getPoints() {
        return this.points;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public float getZIndex() {
        return this.zIndex;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public PolygonOptions level(int i16) {
        if (i16 >= OverlayLevel.OverlayLevelAboveRoads && i16 <= OverlayLevel.OverlayLevelAboveLabels) {
            this.iLevel = i16;
        }
        return this;
    }

    public PolygonOptions pattern(List<Integer> list) {
        this.pattern = list;
        return this;
    }

    public PolygonOptions strokeColor(int i16) {
        this.strokeColor = i16;
        return this;
    }

    public PolygonOptions strokeWidth(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        this.strokeWidth = f16;
        return this;
    }

    public PolygonOptions visible(boolean z16) {
        this.isVisible = z16;
        return this;
    }

    public PolygonOptions zIndex(float f16) {
        this.zIndex = f16;
        return this;
    }

    public PolygonOptions add(LatLng... latLngArr) {
        if (latLngArr == null) {
            return this;
        }
        this.points.addAll(Arrays.asList(latLngArr));
        return this;
    }
}
