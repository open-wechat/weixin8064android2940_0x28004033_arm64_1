package com.tencent.thumbplayer.adapter;

import android.text.TextUtils;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class TPPlaybackInfo {
    private static String TAG = "TPPlaybackInfo";
    private long audioBitRate;
    private String audioCodec;
    private int audioProfile;
    private int channels;
    private String containerFormat;
    private int currentPlayClipNo;
    private long currentPositionMs;
    private String definition;
    private long demuxerOffset = -1;
    private long durationMs;
    private long height;
    private long playableDurationMs;
    private long sampleRate;
    private long videoBitRate;
    private String videoCodec;
    private int videoCodedId;
    private int videoColorSpace;
    private int videoLevel;
    private int videoProfile;
    private long width;

    public static TPPlaybackInfo parseInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return new TPPlaybackInfo();
        }
        String[] strArrSplit = str.split("\n");
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            if (!strArrSplit[i16].startsWith("#") && strArrSplit[i16].contains("=")) {
                String[] strArrSplit2 = strArrSplit[i16].split("=");
                if (strArrSplit2 == null || strArrSplit2.length < 2) {
                    String str2 = TAG;
                    StringBuilder sb6 = new StringBuilder("parseInfo, ");
                    sb6.append((strArrSplit2 == null || strArrSplit2.length < 1) ? "param null, " : strArrSplit2[0]);
                    sb6.append("is empty");
                    TPLogUtil.i(str2, sb6.toString());
                } else {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
        }
        TPPlaybackInfo tPPlaybackInfo = new TPPlaybackInfo();
        if (map.containsKey("ContainerFormat")) {
            tPPlaybackInfo.setContainerFormat((String) map.get("ContainerFormat"));
        }
        if (map.containsKey("VideoCodec")) {
            tPPlaybackInfo.setVideoCodec((String) map.get("VideoCodec"));
        }
        if (map.containsKey("AudioCodec")) {
            tPPlaybackInfo.setAudioCodec((String) map.get("AudioCodec"));
        }
        if (map.containsKey("Width")) {
            tPPlaybackInfo.setWidth(Long.valueOf((String) map.get("Width")).longValue());
        }
        if (map.containsKey("Height")) {
            tPPlaybackInfo.setHeight(Long.valueOf((String) map.get("Height")).longValue());
        }
        if (map.containsKey("VideoBitRate")) {
            tPPlaybackInfo.setVideoBitRate(Long.valueOf((String) map.get("VideoBitRate")).longValue());
        }
        if (map.containsKey("AudioBitRate")) {
            tPPlaybackInfo.setAudioBitRate(Long.valueOf((String) map.get("AudioBitRate")).longValue());
        }
        if (map.containsKey("SampleRate")) {
            tPPlaybackInfo.setSampleRate(Long.valueOf((String) map.get("SampleRate")).longValue());
        }
        if (map.containsKey("Channels")) {
            tPPlaybackInfo.setChannels(Integer.valueOf((String) map.get("Channels")).intValue());
        }
        if (map.containsKey("Definition")) {
            tPPlaybackInfo.setDefinition((String) map.get("Definition"));
        }
        return tPPlaybackInfo;
    }

    public void clear() {
        this.containerFormat = null;
        this.videoCodec = null;
        this.videoProfile = 0;
        this.videoCodedId = 0;
        this.width = 0L;
        this.height = 0L;
        this.videoBitRate = 0L;
        this.audioCodec = null;
        this.audioProfile = 0;
        this.audioBitRate = 0L;
        this.channels = 0;
        this.sampleRate = 0L;
        this.videoColorSpace = 2;
        this.videoLevel = 0;
        this.currentPositionMs = 0L;
        this.durationMs = 0L;
        this.playableDurationMs = 0L;
        this.currentPlayClipNo = 0;
        this.demuxerOffset = -1L;
    }

    public long getAudioBitRate() {
        return this.audioBitRate;
    }

    public String getAudioCodec() {
        return this.audioCodec;
    }

    public int getAudioProfile() {
        return this.audioProfile;
    }

    public int getChannels() {
        return this.channels;
    }

    public String getContainerFormat() {
        return this.containerFormat;
    }

    public int getCurrentPlayClipNo() {
        return this.currentPlayClipNo;
    }

    public long getCurrentPositionMs() {
        return this.currentPositionMs;
    }

    public String getDefinition() {
        return this.definition;
    }

    public long getDemuxerOffset() {
        return this.demuxerOffset;
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public long getHeight() {
        return this.height;
    }

    public long getPlayableDurationMs() {
        return this.playableDurationMs;
    }

    public long getSampleRate() {
        return this.sampleRate;
    }

    public long getVideoBitRate() {
        return this.videoBitRate;
    }

    public String getVideoCodec() {
        return this.videoCodec;
    }

    public int getVideoCodedId() {
        return this.videoCodedId;
    }

    public int getVideoColorSpace() {
        return this.videoColorSpace;
    }

    public int getVideoLevel() {
        return this.videoLevel;
    }

    public int getVideoProfile() {
        return this.videoProfile;
    }

    public long getWidth() {
        return this.width;
    }

    public void setAudioBitRate(long j16) {
        this.audioBitRate = j16;
    }

    public void setAudioCodec(String str) {
        this.audioCodec = str;
    }

    public void setAudioProfile(int i16) {
        this.audioProfile = i16;
    }

    public void setChannels(int i16) {
        this.channels = i16;
    }

    public void setContainerFormat(String str) {
        this.containerFormat = str;
    }

    public void setCurrentPlayClipNo(int i16) {
        this.currentPlayClipNo = i16;
    }

    public void setCurrentPositionMs(long j16) {
        this.currentPositionMs = j16;
    }

    public void setDefinition(String str) {
        this.definition = str;
    }

    public void setDemuxerOffset(long j16) {
        this.demuxerOffset = j16;
    }

    public void setDurationMs(long j16) {
        this.durationMs = j16;
    }

    public void setHeight(long j16) {
        this.height = j16;
    }

    public void setPlayableDurationMs(long j16) {
        this.playableDurationMs = j16;
    }

    public void setSampleRate(long j16) {
        this.sampleRate = j16;
    }

    public void setVideoBitRate(long j16) {
        this.videoBitRate = j16;
    }

    public void setVideoCodec(String str) {
        this.videoCodec = str;
    }

    public void setVideoCodedId(int i16) {
        this.videoCodedId = i16;
    }

    public void setVideoColorSpace(int i16) {
        this.videoColorSpace = i16;
    }

    public void setVideoLevel(int i16) {
        this.videoLevel = i16;
    }

    public void setVideoProfile(int i16) {
        this.videoProfile = i16;
    }

    public void setWidth(long j16) {
        this.width = j16;
    }
}
