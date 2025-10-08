package com.tencent.map.lib.models;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class IndoorCellInfo {
    private List<String> areaIds = new ArrayList();
    private Style style;

    public static class Style {
        private int color;

        public Style(int i16) {
            this.color = i16;
        }

        public int getColor() {
            return this.color;
        }

        public void setColor(int i16) {
            this.color = i16;
        }

        public String toString() {
            return "Style{color=" + Integer.toHexString(this.color) + '}';
        }
    }

    public IndoorCellInfo(Style style) {
        this.style = style;
    }

    public final void addAreaId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.areaIds.add(str);
    }

    public final List<String> getAreaIds() {
        return this.areaIds;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final String toString() {
        StringBuilder sb6 = new StringBuilder("IndoorCellInfo{areaIds=");
        sb6.append(this.areaIds);
        sb6.append(", style=");
        Style style = this.style;
        sb6.append(style != null ? style.toString() : "null");
        sb6.append('}');
        return sb6.toString();
    }
}
