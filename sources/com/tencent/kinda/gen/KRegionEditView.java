package com.tencent.kinda.gen;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public interface KRegionEditView extends KView {
    boolean getAutoLocation();

    String getCity();

    String getCountry();

    boolean getFocus();

    String getProvince();

    boolean getShowDomesticCity();

    boolean getShowSelectedLocation();

    boolean isUSOrCA();

    void setAreaExcludeArray(ArrayList<String> arrayList);

    void setAutoLocation(boolean z16);

    void setFocus(boolean z16);

    void setOnRegionSelectedCallback(KRegionEditViewOnRegionSelectedCallback kRegionEditViewOnRegionSelectedCallback);

    void setOriginRegion(String str, String str2, String str3, String str4);

    void setShowDomesticCity(boolean z16);

    void setShowSelectedLocation(boolean z16);
}
