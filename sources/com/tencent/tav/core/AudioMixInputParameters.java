package com.tencent.tav.core;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class AudioMixInputParameters {
    protected AudioTapProcessor audioTapProcessor;
    protected String audioTimePitchAlgorithm;
    protected int trackID;
    protected ArrayList<VolumeRange> volumeRanges = new ArrayList<>();

    public static class VolumeRange {
        public float endVolume;
        public float startVolume;
        public CMTimeRange timeRange;
    }

    public AudioMixInputParameters(int i16, String str) {
        this.trackID = i16;
        this.audioTimePitchAlgorithm = str;
    }

    public boolean containsTime(CMTime cMTime) {
        Iterator<VolumeRange> it = this.volumeRanges.iterator();
        while (it.hasNext()) {
            if (it.next().timeRange.containsTime(cMTime)) {
                return true;
            }
        }
        return false;
    }

    public AudioTapProcessor getAudioTapProcessor() {
        return this.audioTapProcessor;
    }

    public String getAudioTimePitchAlgorithm() {
        return this.audioTimePitchAlgorithm;
    }

    public int getTrackID() {
        return this.trackID;
    }

    public float getVolumeAtTime(CMTime cMTime) {
        VolumeRange next;
        long timeUs = cMTime.getTimeUs();
        Iterator<VolumeRange> it = this.volumeRanges.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (timeUs >= next.timeRange.getStart().getTimeUs() && timeUs < next.timeRange.getEnd().getTimeUs()) {
                break;
            }
        }
        if (next == null) {
            return 1.0f;
        }
        long timeUs2 = timeUs - next.timeRange.getStart().getTimeUs();
        float f16 = next.startVolume;
        return f16 + ((next.endVolume - f16) * ((timeUs2 * 1.0f) / next.timeRange.getDuration().getTimeUs()));
    }

    public VolumeRange getVolumeRampAtTimeRange(CMTime cMTime) {
        Iterator<VolumeRange> it = this.volumeRanges.iterator();
        while (it.hasNext()) {
            VolumeRange next = it.next();
            if (next.timeRange.containsTime(cMTime)) {
                return next;
            }
        }
        return null;
    }

    public String toString() {
        return "AudioMixInputParameters{trackID=" + this.trackID + ", audioTimePitchAlgorithm='" + this.audioTimePitchAlgorithm + "', audioTapProcessor=" + this.audioTapProcessor + ", volumeRanges=" + this.volumeRanges + '}';
    }
}
