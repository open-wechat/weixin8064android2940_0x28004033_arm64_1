package com.tencent.tav.asset;

import com.tencent.tav.asset.AsynchronousKeyValueLoading;
import com.tencent.tav.asset.CompositionTrack;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.logger.Logger;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes13.dex */
public class Composition<CTrack extends CompositionTrack> extends Asset {
    protected List<CTrack> tracks;

    public Composition() {
        this.tracks = new ArrayList();
    }

    @Override // com.tencent.tav.asset.Asset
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
                this.tracks.add(new CompositionTrack(this, i17, 1, new CMTimeRange(CMTime.CMTimeZero, getVideoDuration())));
            } else if (string.startsWith("audio/")) {
                int i18 = this.trackIndex;
                this.trackIndex = i18 + 1;
                this.tracks.add(new CompositionTrack(this, i18, 2, new CMTimeRange(CMTime.CMTimeZero, getAudioDuration())));
            }
        }
        Logger.e(Asset.TAG, " Composition createTracks finish, has track count: " + this.tracks);
    }

    @Override // com.tencent.tav.asset.Asset
    public CMTime getAudioDuration() {
        CMTime cMTime = CMTime.CMTimeZero;
        for (CTrack ctrack : this.tracks) {
            if (ctrack.getMediaType() == 2) {
                CMTime duration = ctrack.getDuration();
                if (duration.bigThan(cMTime)) {
                    cMTime = duration;
                }
            }
        }
        return cMTime;
    }

    @Override // com.tencent.tav.asset.Asset
    public List<CTrack> getTracks() {
        Objects.toString(this.tracks);
        return this.tracks;
    }

    @Override // com.tencent.tav.asset.Asset
    public CMTime getVideoDuration() {
        CMTime cMTime = CMTime.CMTimeZero;
        for (CTrack ctrack : this.tracks) {
            if (ctrack.getMediaType() == 1) {
                CMTime duration = ctrack.getDuration();
                if (duration.bigThan(cMTime)) {
                    cMTime = duration;
                }
            }
        }
        return cMTime;
    }

    @Override // com.tencent.tav.asset.AsynchronousKeyValueLoading
    public void loadValuesAsynchronouslyForKeys(List<String> list, AsynchronousKeyValueLoading.loadCallback loadcallback) {
    }

    @Override // com.tencent.tav.asset.AsynchronousKeyValueLoading
    public int statusOfValueForKey(String str) {
        return 1;
    }

    public String toString() {
        return "Composition{\ntracks=" + this.tracks + "\ntrackCount=" + this.trackCount + '}';
    }

    public Composition(URL url) {
        super(url);
        this.tracks = new ArrayList();
    }

    public Composition(String str) {
        super(str);
        this.tracks = new ArrayList();
    }
}
