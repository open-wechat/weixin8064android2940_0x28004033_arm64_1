package com.tencent.tavkit.composition;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.asset.CompositionTrack;
import com.tencent.tav.asset.MutableComposition;
import com.tencent.tav.asset.MutableCompositionTrack;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.ciimage.CIImage;
import com.tencent.tavkit.composition.audio.TAVAudioTransition;
import com.tencent.tavkit.composition.model.TAVAudioConfiguration;
import com.tencent.tavkit.composition.model.TAVTransition;
import com.tencent.tavkit.composition.model.TAVTransitionableAudio;
import com.tencent.tavkit.composition.model.TAVTransitionableVideo;
import com.tencent.tavkit.composition.model.TAVVideoConfiguration;
import com.tencent.tavkit.composition.resource.TAVAssetTrackResource;
import com.tencent.tavkit.composition.resource.TAVEmptyResource;
import com.tencent.tavkit.composition.resource.TAVImageResource;
import com.tencent.tavkit.composition.resource.TAVResource;
import com.tencent.tavkit.composition.resource.TrackInfo;
import com.tencent.tavkit.composition.video.TAVVideoTransition;
import com.tencent.tavkit.utils.CompositionUtils;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TAVClip implements TAVTransitionableVideo, TAVTransitionableAudio, Cloneable {
    private final String TAG;
    private TAVAudioConfiguration audioConfiguration;
    private HashMap<String, Object> extraTrackInfoMap;
    private TAVResource resource;
    private CMTime startTime;
    private TAVTransition transition;
    private TAVVideoConfiguration videoConfiguration;

    public TAVClip() {
        this.TAG = "TAVClip@" + Integer.toHexString(hashCode());
        this.extraTrackInfoMap = new HashMap<>();
        this.startTime = CMTime.CMTimeZero;
        this.audioConfiguration = new TAVAudioConfiguration();
        this.videoConfiguration = new TAVVideoConfiguration();
    }

    @Override // com.tencent.tavkit.composition.model.TAVAudioCompositionTrack
    public CompositionTrack audioCompositionTrackForComposition(MutableComposition mutableComposition, int i16, boolean z16) {
        TrackInfo trackInfoTrackInfoForType = this.resource.trackInfoForType(2, i16);
        if (trackInfoTrackInfoForType == null) {
            return null;
        }
        CMTimeRange cMTimeRange = new CMTimeRange(this.startTime, trackInfoTrackInfoForType.getScaleToDuration());
        MutableCompositionTrack mutableCompositionTrackMutableTrackCompatibleWithTimeRange = z16 ? CompositionUtils.mutableTrackCompatibleWithTimeRange(mutableComposition, cMTimeRange, 2) : null;
        if (mutableCompositionTrackMutableTrackCompatibleWithTimeRange == null && trackInfoTrackInfoForType.getMediaType() != 0) {
            mutableCompositionTrackMutableTrackCompatibleWithTimeRange = mutableComposition.addMutableTrackWithMediaType(trackInfoTrackInfoForType.getMediaType(), 0);
        }
        if (mutableCompositionTrackMutableTrackCompatibleWithTimeRange != null) {
            CompositionUtils.insertTimeRangeToTrack(trackInfoTrackInfoForType, mutableCompositionTrackMutableTrackCompatibleWithTimeRange, cMTimeRange);
        }
        return mutableCompositionTrackMutableTrackCompatibleWithTimeRange;
    }

    public void fitToSpeed(float f16) {
        if (f16 == 0.0f) {
            return;
        }
        this.resource.setScaledDuration(this.resource.getSourceTimeRange().getDuration().multi(1.0f / f16));
    }

    @Override // com.tencent.tavkit.composition.model.TAVAudio
    public TAVAudioConfiguration getAudioConfiguration() {
        return this.audioConfiguration;
    }

    @Override // com.tencent.tavkit.composition.model.TAVTransitionableAudio
    public TAVAudioTransition getAudioTransition() {
        TAVTransition tAVTransition = this.transition;
        if (tAVTransition != null) {
            return tAVTransition.getAudioTransition();
        }
        return null;
    }

    @Override // com.tencent.tavkit.composition.model.TAVCompositionTimeRange
    public CMTime getDuration() {
        return this.resource.getScaledDuration();
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideoCompositionTrack
    public Object getExtraTrackInfo(String str) {
        return this.extraTrackInfoMap.get(str);
    }

    public TAVResource getResource() {
        return this.resource;
    }

    @Override // com.tencent.tavkit.composition.model.TAVCompositionTimeRange
    public CMTime getStartTime() {
        return this.startTime;
    }

    public CMTimeRange getTargetTimeRange() {
        return new CMTimeRange(this.startTime, getDuration());
    }

    @Override // com.tencent.tavkit.composition.model.TAVCompositionTimeRange
    public CMTimeRange getTimeRange() {
        return getTargetTimeRange();
    }

    public TAVTransition getTransition() {
        return this.transition;
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideo
    public TAVVideoConfiguration getVideoConfiguration() {
        return this.videoConfiguration;
    }

    @Override // com.tencent.tavkit.composition.model.TAVTransitionableVideo
    public TAVVideoTransition getVideoTransition() {
        TAVTransition tAVTransition = this.transition;
        if (tAVTransition != null) {
            return tAVTransition.getVideoTransition();
        }
        return null;
    }

    @Override // com.tencent.tavkit.composition.model.TAVAudioCompositionTrack
    public int numberOfAudioTracks() {
        return this.resource.tracksForType(2).size();
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideoCompositionTrack
    public int numberOfVideoTracks() {
        return this.resource.tracksForType(1).size();
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideoCompositionTrack
    public void putExtraTrackInfo(String str, Object obj) {
        this.extraTrackInfoMap.put(str, obj);
    }

    public void setAudioConfiguration(TAVAudioConfiguration tAVAudioConfiguration) {
        this.audioConfiguration = tAVAudioConfiguration;
    }

    @Override // com.tencent.tavkit.composition.model.TAVCompositionTimeRange
    public void setDuration(CMTime cMTime) {
        this.resource.setScaledDuration(cMTime);
    }

    public void setResource(TAVResource tAVResource) {
        this.resource = tAVResource;
    }

    @Override // com.tencent.tavkit.composition.model.TAVCompositionTimeRange
    public void setStartTime(CMTime cMTime) {
        this.startTime = cMTime;
        TAVVideoConfiguration tAVVideoConfiguration = this.videoConfiguration;
        if (tAVVideoConfiguration != null) {
            tAVVideoConfiguration.updateTimeRange(getTimeRange());
        }
    }

    public void setTransition(TAVTransition tAVTransition) {
        this.transition = tAVTransition;
    }

    public void setVideoConfiguration(TAVVideoConfiguration tAVVideoConfiguration) {
        this.videoConfiguration = tAVVideoConfiguration;
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideoCompositionTrack
    public CIImage sourceImageAtTime(CMTime cMTime, CGSize cGSize) {
        return this.resource.imageAtTime(cMTime, cGSize);
    }

    public String toString() {
        return "TAVClip{resource=" + this.resource + ", videoConfiguration=" + this.videoConfiguration + ", startTime=" + this.startTime + ", transition=" + this.transition + ", extraTrackInfoMap=" + this.extraTrackInfoMap + '}';
    }

    @Override // com.tencent.tavkit.composition.model.TAVVideoCompositionTrack
    public CompositionTrack videoCompositionTrackForComposition(MutableComposition mutableComposition, int i16, boolean z16) {
        TrackInfo trackInfoTrackInfoForType = this.resource.trackInfoForType(1, i16);
        if (trackInfoTrackInfoForType == null) {
            return null;
        }
        CMTimeRange cMTimeRange = new CMTimeRange(this.startTime, trackInfoTrackInfoForType.getScaleToDuration());
        MutableCompositionTrack mutableCompositionTrackMutableTrackCompatibleWithTimeRange = z16 ? CompositionUtils.mutableTrackCompatibleWithTimeRange(mutableComposition, cMTimeRange, 1) : null;
        if (mutableCompositionTrackMutableTrackCompatibleWithTimeRange == null && trackInfoTrackInfoForType.getMediaType() != 0) {
            mutableCompositionTrackMutableTrackCompatibleWithTimeRange = mutableComposition.addMutableTrackWithMediaType(trackInfoTrackInfoForType.getMediaType(), -1);
        }
        if (mutableCompositionTrackMutableTrackCompatibleWithTimeRange != null) {
            CompositionUtils.insertTimeRangeToTrack(trackInfoTrackInfoForType, mutableCompositionTrackMutableTrackCompatibleWithTimeRange, cMTimeRange);
        }
        return mutableCompositionTrackMutableTrackCompatibleWithTimeRange;
    }

    /* renamed from: clone */
    public TAVClip m298clone() {
        TAVClip tAVClip = new TAVClip();
        tAVClip.resource = this.resource.mo301clone();
        tAVClip.videoConfiguration = this.videoConfiguration.m300clone();
        tAVClip.audioConfiguration = this.audioConfiguration.m299clone();
        TAVTransition tAVTransition = this.transition;
        if (tAVTransition != null) {
            tAVClip.transition = tAVTransition;
        }
        tAVClip.extraTrackInfoMap = new HashMap<>(this.extraTrackInfoMap);
        return tAVClip;
    }

    public TAVClip(TAVResource tAVResource) {
        this();
        this.resource = tAVResource;
    }

    public TAVClip(Asset asset) {
        this(new TAVAssetTrackResource(asset));
    }

    public TAVClip(CIImage cIImage, CMTime cMTime) {
        this(new TAVImageResource(cIImage, cMTime));
    }

    public TAVClip(CMTime cMTime) {
        this(cMTime, false);
    }

    public TAVClip(CMTime cMTime, boolean z16) {
        this(new TAVEmptyResource(cMTime, z16));
    }
}
