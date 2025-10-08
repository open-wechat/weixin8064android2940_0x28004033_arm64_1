package com.tencent.tav.asset;

import android.graphics.Matrix;
import android.media.MediaFormat;
import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.tav.decoder.DecoderUtils;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.AssetExtractor;
import com.tencent.tav.extractor.ExtractorUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class Asset<Track extends AssetTrack> implements AsynchronousKeyValueLoading {
    public static final String TAG = "Asset";
    private boolean canContainFragments;
    private boolean composable;
    private boolean containsFragments;
    private boolean exportable;
    protected AssetExtractor extractor;
    private boolean hasProtectedContent;
    private String lyrics;
    private MediaFormat mediaFormat;
    protected CGSize naturalSize;
    private CMTime overallDurationHint;
    private boolean playable;
    private Matrix preferredTransform;
    private boolean providesPreciseDurationAndTiming;
    private boolean readable;
    protected List<Track> tracks;
    protected int trackIndex = 0;
    protected int trackCount = 0;
    private CMTime duration = CMTime.CMTimeZero;
    private float preferredRate = 1.0f;
    protected int preferRotation = 0;
    private int mirror = 0;
    protected float preferredVolume = 1.0f;
    private int extractorRetryCount = 3;

    public Asset() {
    }

    private void initMembers() {
        this.trackCount = this.extractor.getTrackCount();
        this.duration = getDuration();
        this.naturalSize = ExtractorUtils.getVideoSize(this.extractor);
        int preferRotation = ExtractorUtils.getPreferRotation(this.extractor);
        this.preferRotation = preferRotation;
        if (preferRotation == 0) {
            return;
        }
        this.preferredTransform = new Matrix();
        while (true) {
            int i16 = this.preferRotation;
            if (i16 >= 0) {
                int i17 = i16 % 4;
                this.preferRotation = i17;
                Matrix matrix = this.preferredTransform;
                CGSize cGSize = this.naturalSize;
                DecoderUtils.getRotationMatrix(matrix, i17, cGSize.width, cGSize.height);
                return;
            }
            this.preferRotation = i16 + 4;
        }
    }

    private void tryInitMembers() throws InterruptedException {
        int i16 = this.extractorRetryCount;
        this.extractorRetryCount = i16 - 1;
        if (i16 <= 0) {
            return;
        }
        try {
            initMembers();
        } catch (Exception e16) {
            Logger.e(TAG, "Asset: initMembers failed, path = " + getSourcePath(), e16);
            trySleep(100);
            tryInitMembers();
        }
        Logger.v(TAG, "tryInitMembers: try count = " + (3 - this.extractorRetryCount));
    }

    private void trySleep(int i16) throws InterruptedException {
        try {
            Thread.sleep(i16);
        } catch (Exception e16) {
            Logger.e(TAG, "tryInitMembers: Thread.sleep(100) ", e16);
        }
    }

    public synchronized void cancelLoading() {
    }

    public void createTracks() {
        int trackCount = this.extractor.getTrackCount();
        if (this.tracks == null) {
            this.tracks = new ArrayList();
        }
        for (int i16 = 0; i16 < trackCount; i16++) {
            String string = this.extractor.getTrackFormat(i16).getString("mime");
            if (string.startsWith("video/")) {
                int i17 = this.trackIndex;
                this.trackIndex = i17 + 1;
                AssetTrack assetTrack = new AssetTrack(this, i17, 1, new CMTimeRange(CMTime.CMTimeZero, getVideoDuration()));
                assetTrack.setPreferredTransform(this.preferredTransform);
                assetTrack.setPreferredRotation(this.preferRotation);
                this.tracks.add(assetTrack);
            } else if (string.startsWith("audio/")) {
                int i18 = this.trackIndex;
                this.trackIndex = i18 + 1;
                AssetTrack assetTrack2 = new AssetTrack(this, i18, 2, new CMTimeRange(CMTime.CMTimeZero, getAudioDuration()));
                assetTrack2.setPreferredVolume(this.preferredVolume);
                this.tracks.add(assetTrack2);
            }
        }
        Logger.d(TAG, "Asset createTracks finish, has track count: " + this.tracks);
    }

    public CMTime getAudioDuration() {
        return TimeUtil.us2CMTime(this.extractor.getAudioDuration());
    }

    public synchronized CMTime getDuration() {
        CMTime cMTime = this.duration;
        if (cMTime == null || cMTime.equalsTo(CMTime.CMTimeZero)) {
            CMTime videoDuration = getVideoDuration();
            if (CMTime.CMTimeZero.equalsTo(videoDuration)) {
                videoDuration = getAudioDuration();
            }
            this.duration = videoDuration;
        }
        return this.duration;
    }

    public synchronized AssetExtractor getExtractor() {
        return this.extractor;
    }

    public String getLyrics() {
        return this.lyrics;
    }

    public MediaFormat getMediaFormat() {
        return this.mediaFormat;
    }

    public CGSize getNaturalSize() {
        return this.naturalSize;
    }

    public CMTime getOverallDurationHint() {
        return this.overallDurationHint;
    }

    public int getPreferRotation() {
        return this.preferRotation;
    }

    public float getPreferredRate() {
        return this.preferredRate;
    }

    public Matrix getPreferredTransform() {
        return this.preferredTransform;
    }

    public float getPreferredVolume() {
        return this.preferredVolume;
    }

    public synchronized String getSourcePath() {
        AssetExtractor assetExtractor = this.extractor;
        if (assetExtractor == null) {
            return null;
        }
        return assetExtractor.getSourcePath();
    }

    public int getTrackCount() {
        return this.trackCount;
    }

    public synchronized MediaFormat getTrackFormat(int i16) {
        AssetExtractor assetExtractor = this.extractor;
        if (assetExtractor == null) {
            return null;
        }
        return assetExtractor.getTrackFormat(i16);
    }

    public List<Track> getTracks() {
        Logger.e(TAG, "getTracks finish, has track count: " + this.tracks);
        return this.tracks;
    }

    public CMTime getVideoDuration() {
        return TimeUtil.us2CMTime(this.extractor.getDuration());
    }

    public boolean isCanContainFragments() {
        return this.canContainFragments;
    }

    public boolean isComposable() {
        return this.composable;
    }

    public boolean isContainsFragments() {
        return this.containsFragments;
    }

    public boolean isExportable() {
        return this.exportable;
    }

    public boolean isHasProtectedContent() {
        return this.hasProtectedContent;
    }

    public boolean isPlayable() {
        return this.playable;
    }

    public boolean isProvidesPreciseDurationAndTiming() {
        return this.providesPreciseDurationAndTiming;
    }

    public boolean isReadable() {
        return this.readable;
    }

    public void release() {
        AssetExtractor assetExtractor = this.extractor;
        if (assetExtractor != null) {
            assetExtractor.release();
        }
    }

    public synchronized void selectTrack(int i16) {
        AssetExtractor assetExtractor = this.extractor;
        if (assetExtractor != null) {
            assetExtractor.selectTrack(i16);
        }
    }

    public AssetTrack trackWithTrackID(int i16) {
        List<Track> list = this.tracks;
        if (list == null) {
            return null;
        }
        for (Track track : list) {
            if (track != null && track.getTrackID() == i16) {
                return track;
            }
        }
        return null;
    }

    public List<AssetTrack> tracksWithMediaCharacteristic(String str) {
        return null;
    }

    public List<AssetTrack> tracksWithMediaType(int i16) {
        if (this.tracks == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Track track : this.tracks) {
            if (track != null && track.getMediaType() == i16) {
                arrayList.add(track);
            }
        }
        return arrayList;
    }

    public Asset(URL url) {
    }

    public Asset(String str) throws InterruptedException {
        AssetExtractor assetExtractor = new AssetExtractor();
        this.extractor = assetExtractor;
        assetExtractor.setDataSource(str);
        tryInitMembers();
        createTracks();
    }
}
