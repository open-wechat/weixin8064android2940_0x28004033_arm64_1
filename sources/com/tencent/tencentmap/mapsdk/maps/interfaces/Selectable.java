package com.tencent.tencentmap.mapsdk.maps.interfaces;

/* loaded from: classes11.dex */
public interface Selectable {

    public interface OnSelectedListener<T> {
        void onSelected(T t16);
    }

    boolean isSelected();

    void setSelected(boolean z16);

    <T> void setSelectedListener(OnSelectedListener<T> onSelectedListener);
}
