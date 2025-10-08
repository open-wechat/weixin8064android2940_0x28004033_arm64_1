package com.tencent.mapsdk.raster.model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import r51.y1;
import r51.z1;

/* loaded from: classes11.dex */
public final class PolylineOptions {
    public static final int LINE_TYPE_DOTTEDLINE = 2;
    public static final int LINE_TYPE_MULTICOLORLINE = 0;
    private BitmapDescriptor arrowTexture;
    private boolean enableGradient;
    private IndoorInfo mIndoorInfo;
    private BitmapDescriptor reviseArrowTexture;
    private List<y1> segmentTexts;
    private z1 textStyle;
    private boolean isDottedLine = false;
    private boolean isGeodesic = false;
    private boolean isVisible = true;
    private int color = -16777216;
    private int eraseColor = -7829368;
    private float width = 10.0f;
    private float zIndex = 0.0f;
    private float edgeWidth = 0.0f;
    private int edgeColor = -983041;
    private float arrowGap = 90.0f;
    private int lineType = 0;
    private BitmapDescriptor colorTexture = null;
    private int[] iColors = null;
    private int[] iIndexs = null;
    private int iLevel = OverlayLevel.OverlayLevelAboveRoads;
    private boolean lineCap = false;
    private final List<LatLng> points = new ArrayList();

    public static final class Colors {
        public static final int DARK_BLUE = 6;
        public static final int GRAYBLUE = 8;
        public static final int GREEN = 4;
        public static final int GREY = 0;
        public static final int LIGHT_BLUE = 1;
        public static final int LIVER_RED = 9;
        public static final int MID_BLUE = 5;
        public static final int RED = 2;
        public static final int TRANSPARENT = 7;
        public static final int YELLOW = 3;
    }

    public PolylineOptions add(LatLng latLng) {
        if (latLng == null) {
            return this;
        }
        this.points.add(latLng);
        return this;
    }

    public PolylineOptions addAll(Iterable<LatLng> iterable) {
        if (iterable == null) {
            return this;
        }
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.points.add(it.next());
        }
        return this;
    }

    public PolylineOptions arrowGap(float f16) {
        if (f16 > 0.0f) {
            this.arrowGap = f16;
        }
        return this;
    }

    public PolylineOptions arrowTexture(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            this.arrowTexture = bitmapDescriptor;
        }
        return this;
    }

    public PolylineOptions color(int i16) {
        this.color = i16;
        return this;
    }

    public PolylineOptions colorTexture(BitmapDescriptor bitmapDescriptor) {
        this.colorTexture = bitmapDescriptor;
        return this;
    }

    public PolylineOptions colors(int[] iArr, int[] iArr2) {
        this.iColors = iArr;
        this.iIndexs = iArr2;
        return this;
    }

    public PolylineOptions edgeColor(int i16) {
        this.edgeColor = i16;
        return this;
    }

    public PolylineOptions edgeWidth(float f16) {
        if (f16 > 0.0f) {
            this.edgeWidth = f16;
        }
        return this;
    }

    public PolylineOptions eraseColor(int i16) {
        this.eraseColor = i16;
        return this;
    }

    public PolylineOptions geodesic(boolean z16) {
        this.isGeodesic = z16;
        return this;
    }

    public float getArrowGap() {
        return this.arrowGap;
    }

    public BitmapDescriptor getArrowTexture() {
        return this.arrowTexture;
    }

    public int getColor() {
        return this.color;
    }

    public BitmapDescriptor getColorTexture() {
        return this.colorTexture;
    }

    public int[][] getColors() {
        int[] iArr;
        int[] iArr2 = this.iColors;
        if (iArr2 == null || (iArr = this.iIndexs) == null || iArr2.length != iArr.length) {
            return null;
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 2, iArr2.length);
        iArr3[0] = this.iColors;
        iArr3[1] = this.iIndexs;
        return iArr3;
    }

    public int getEdgeColor() {
        return this.edgeColor;
    }

    public float getEdgeWidth() {
        return this.edgeWidth;
    }

    public int getEraseColor() {
        return this.eraseColor;
    }

    public IndoorInfo getIndoorInfo() {
        return this.mIndoorInfo;
    }

    public int getLevel() {
        return this.iLevel;
    }

    public int getLineType() {
        return this.lineType;
    }

    public List<LatLng> getPoints() {
        return this.points;
    }

    public BitmapDescriptor getReviseArrowTexture() {
        return this.reviseArrowTexture;
    }

    public List<y1> getSegmentTexts() {
        return this.segmentTexts;
    }

    public z1 getTextStyle() {
        return this.textStyle;
    }

    public float getWidth() {
        return this.width;
    }

    public float getZIndex() {
        return this.zIndex;
    }

    public PolylineOptions indoorInfo(IndoorInfo indoorInfo) {
        this.mIndoorInfo = indoorInfo;
        return this;
    }

    public boolean isDottedLine() {
        return this.isDottedLine;
    }

    public boolean isGeodesic() {
        return this.isGeodesic;
    }

    public boolean isGradientEnable() {
        return this.enableGradient;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public PolylineOptions level(int i16) {
        if (i16 >= OverlayLevel.OverlayLevelAboveRoads && i16 <= OverlayLevel.OverlayLevelAboveLabels) {
            this.iLevel = i16;
        }
        return this;
    }

    public void lineCap(boolean z16) {
        this.lineCap = z16;
    }

    public PolylineOptions lineType(int i16) {
        this.lineType = i16;
        return this;
    }

    public PolylineOptions reviseArrowTexture(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            this.reviseArrowTexture = bitmapDescriptor;
        }
        return this;
    }

    public PolylineOptions setDottedLine(boolean z16) {
        this.isDottedLine = z16;
        return this;
    }

    public void setEnableGradient(boolean z16) {
        this.enableGradient = z16;
    }

    public PolylineOptions setSegmentTexts(List<y1> list) {
        this.segmentTexts = list;
        return this;
    }

    public PolylineOptions setTextStyle(z1 z1Var) {
        this.textStyle = z1Var;
        return this;
    }

    public PolylineOptions visible(boolean z16) {
        this.isVisible = z16;
        return this;
    }

    public PolylineOptions width(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        this.width = f16;
        return this;
    }

    public PolylineOptions zIndex(float f16) {
        this.zIndex = f16;
        return this;
    }

    public PolylineOptions add(LatLng... latLngArr) {
        if (latLngArr == null) {
            return this;
        }
        this.points.addAll(Arrays.asList(latLngArr));
        return this;
    }

    public boolean lineCap() {
        return this.lineCap;
    }
}
