package com.tencent.thumbplayer.composition;

import com.tencent.thumbplayer.api.composition.ITPMediaAssetOrderedMap;
import com.tencent.thumbplayer.utils.TPLogUtil;

/* loaded from: classes11.dex */
public class TPMediaAssetOrderedMap implements ITPMediaAssetOrderedMap {
    private static final String TAG = "TPMediaAssetOrderedMap";
    private StringBuilder mOrderedStrings = new StringBuilder();

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAssetOrderedMap
    public void addKeyValue(String str, String str2) {
        TPLogUtil.i(TAG, "addKeyValue key:" + str + "=" + str2);
        StringBuilder sb6 = this.mOrderedStrings;
        sb6.append(str);
        sb6.append("=");
        sb6.append(str2);
        sb6.append(";");
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAssetOrderedMap
    public String getKeyValueStr() {
        TPLogUtil.i(TAG, "getKeyValueStr " + this.mOrderedStrings.toString());
        return this.mOrderedStrings.toString();
    }
}
