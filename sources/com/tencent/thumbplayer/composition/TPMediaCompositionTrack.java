package com.tencent.thumbplayer.composition;

import com.tencent.thumbplayer.api.composition.ITPMediaTrack;
import com.tencent.thumbplayer.api.composition.ITPMediaTrackClip;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class TPMediaCompositionTrack extends TPMediaCommonAsset implements ITPMediaTrack, Serializable {
    private static final String TAG = "TPMediaCompositionTrack";
    private List<ITPMediaTrackClip> mTrackClips;
    private int mTrackId;
    private int mTrackType;

    public TPMediaCompositionTrack(int i16) {
        this.mTrackId = -1;
        this.mTrackType = i16;
        this.mTrackClips = new ArrayList();
    }

    private synchronized void checkClipValid(ITPMediaTrackClip iTPMediaTrackClip) {
        try {
            if (iTPMediaTrackClip == null) {
                throw new IllegalArgumentException("add track clip , clip can not be null");
            }
            if (iTPMediaTrackClip.getMediaType() != this.mTrackType) {
                throw new IllegalArgumentException("add track clip failed, media type is not same");
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized int addTrackClip(ITPMediaTrackClip iTPMediaTrackClip) {
        checkClipValid(iTPMediaTrackClip);
        if (!this.mTrackClips.contains(iTPMediaTrackClip)) {
            this.mTrackClips.add(iTPMediaTrackClip);
            return iTPMediaTrackClip.getClipId();
        }
        TPLogUtil.i(TAG, "add track clip failed, clip already exists : " + iTPMediaTrackClip.getClipId());
        return iTPMediaTrackClip.getClipId();
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized List<ITPMediaTrackClip> getAllTrackClips() {
        return this.mTrackClips;
    }

    @Override // com.tencent.thumbplayer.composition.TPMediaCommonAsset, com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public synchronized int getMediaType() {
        return this.mTrackType;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized long getTimelineDurationMs() {
        long originalDurationMs;
        Iterator<ITPMediaTrackClip> it = this.mTrackClips.iterator();
        originalDurationMs = 0;
        while (it.hasNext()) {
            originalDurationMs += it.next().getOriginalDurationMs();
        }
        return originalDurationMs;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized ITPMediaTrackClip getTrackClip(int i16) {
        for (ITPMediaTrackClip iTPMediaTrackClip : this.mTrackClips) {
            if (iTPMediaTrackClip.getClipId() == i16) {
                return iTPMediaTrackClip;
            }
        }
        return null;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized int getTrackId() {
        return this.mTrackId;
    }

    @Override // com.tencent.thumbplayer.composition.TPMediaCommonAsset, com.tencent.thumbplayer.api.composition.ITPMediaAsset
    public synchronized String getUrl() {
        try {
        } catch (IOException e16) {
            TPLogUtil.e(TAG, e16);
            return null;
        }
        return TPMediaCompositionXmlGenerator.buildXmlPathFromTrackInfo(this.mTrackClips, this.mTrackType);
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized int insertTrackClip(ITPMediaTrackClip iTPMediaTrackClip, int i16) {
        checkClipValid(iTPMediaTrackClip);
        if (this.mTrackClips.contains(iTPMediaTrackClip)) {
            TPLogUtil.i(TAG, "add track clip failed, clip already exists : " + iTPMediaTrackClip.getClipId());
            return iTPMediaTrackClip.getClipId();
        }
        if (i16 == -1) {
            this.mTrackClips.add(0, iTPMediaTrackClip);
            return iTPMediaTrackClip.getClipId();
        }
        int size = this.mTrackClips.size();
        for (int i17 = 0; i17 < size; i17++) {
            if (this.mTrackClips.get(i17).getClipId() == i16) {
                this.mTrackClips.add(i17 + 1, iTPMediaTrackClip);
                return iTPMediaTrackClip.getClipId();
            }
        }
        this.mTrackClips.add(iTPMediaTrackClip);
        TPLogUtil.i(TAG, "insert track clip into the end, coz after clip not found :" + i16);
        return iTPMediaTrackClip.getClipId();
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized void removeAllTrackClips() {
        this.mTrackClips.clear();
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized boolean removeTrackClip(ITPMediaTrackClip iTPMediaTrackClip) {
        if (iTPMediaTrackClip == null) {
            throw new IllegalArgumentException("remove track clip , clip can not be null");
        }
        return this.mTrackClips.remove(iTPMediaTrackClip);
    }

    public void setTrackId(int i16) {
        this.mTrackId = i16;
    }

    @Override // com.tencent.thumbplayer.api.composition.ITPMediaTrack
    public synchronized boolean swapTrackClip(int i16, int i17) {
        if (i16 >= 0) {
            if (i16 < this.mTrackClips.size()) {
                if (i17 >= 0 && i17 < this.mTrackClips.size()) {
                    Collections.swap(this.mTrackClips, i16, i17);
                    return true;
                }
                TPLogUtil.w(TAG, "swap clip failed, to pos invalid , to pos :" + i17);
                return false;
            }
        }
        TPLogUtil.w(TAG, "swap clip failed, from pos invalid , from pos : " + i16);
        return false;
    }

    public TPMediaCompositionTrack(int i16, int i17) {
        this.mTrackId = i16;
        this.mTrackType = i17;
        this.mTrackClips = new ArrayList();
    }
}
