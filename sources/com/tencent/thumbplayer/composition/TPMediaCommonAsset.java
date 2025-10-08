package com.tencent.thumbplayer.composition;

import com.tencent.thumbplayer.api.composition.ITPMediaAsset;
import com.tencent.thumbplayer.api.composition.ITPMediaAssetExtraParam;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPMediaCommonAsset implements ITPMediaAsset {
    private ITPMediaAssetExtraParam mExtraParam;
    private Map<String, String> mHttpHeader;

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public ITPMediaAssetExtraParam getExtraParam() {
        return this.mExtraParam;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public Map<String, String> getHttpHeader() {
        return this.mHttpHeader;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public int getMediaType() {
        return 0;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public String getUrl() {
        return "";
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public void setExtraParam(ITPMediaAssetExtraParam iTPMediaAssetExtraParam) {
        this.mExtraParam = iTPMediaAssetExtraParam;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public void setHttpHeader(Map<String, String> map) {
        this.mHttpHeader = map;
    }
}
