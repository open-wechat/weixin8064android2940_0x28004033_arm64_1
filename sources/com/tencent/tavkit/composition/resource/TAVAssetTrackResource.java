package com.tencent.tavkit.composition.resource;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.URLAsset;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVAssetTrackResource extends TAVResource {
    private Asset asset;

    public TAVAssetTrackResource(String str) {
        this(new URLAsset(str));
    }

    public Asset getAsset() {
        return this.asset;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public TrackInfo trackInfoForType(int i16, int i17) {
        AssetTrack assetTrack = tracksForType(i16).get(i17);
        TrackInfo trackInfo = new TrackInfo();
        trackInfo.setTrack(assetTrack);
        trackInfo.setSelectedTimeRange(getSourceTimeRange());
        trackInfo.setScaleToDuration(getScaledDuration());
        return trackInfo;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public List<AssetTrack> tracksForType(int i16) {
        Asset asset = this.asset;
        return asset != null ? asset.tracksWithMediaType(i16) : new ArrayList();
    }

    public TAVAssetTrackResource(Asset asset) {
        this.asset = asset;
        this.duration = asset.getDuration();
        this.sourceTimeRange = new CMTimeRange(CMTime.CMTimeZero, asset.getDuration());
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    /* renamed from: clone */
    public TAVResource mo301clone() {
        TAVAssetTrackResource tAVAssetTrackResource = new TAVAssetTrackResource(this.asset);
        tAVAssetTrackResource.sourceTimeRange = this.sourceTimeRange.m292clone();
        tAVAssetTrackResource.scaledDuration = this.scaledDuration.m291clone();
        tAVAssetTrackResource.duration = this.duration.m291clone();
        return tAVAssetTrackResource;
    }
}
