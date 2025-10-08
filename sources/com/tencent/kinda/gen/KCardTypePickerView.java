package com.tencent.kinda.gen;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public interface KCardTypePickerView extends KView {
    boolean getEnabled();

    boolean getFocus();

    void select(int i16);

    void setEnabled(boolean z16);

    void setFocus(boolean z16);

    void setHint(String str);

    void setOnSelectCallback(KCardTypePickerViewOnSelectCallback kCardTypePickerViewOnSelectCallback);

    void setOptions(ArrayList<Option> arrayList);

    void setTextSize(float f16);
}
