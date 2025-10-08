package com.tencent.thumbplayer.core.drm;

import android.media.MediaDrmException;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.drm.reuse.TPReuseMediaDrm;
import java.util.UUID;

/* loaded from: classes15.dex */
public final class TPMediaDrmPool {
    private static final String TAG = "TPMediaDrmManager";
    private static final TPMediaDrmPool sInstance = new TPMediaDrmPool();
    private boolean mIsMediaDrmReuse = false;

    private TPMediaDrmPool() {
    }

    public static TPMediaDrmPool getInstance() {
        return sInstance;
    }

    public ITPMediaDrm createTPDirectMediaDrm(UUID uuid) {
        return new TPDirectMediaDrm(uuid);
    }

    public ITPMediaDrm createTPMediaDrm(UUID uuid) {
        if (this.mIsMediaDrmReuse) {
            try {
                return new TPReuseMediaDrm(uuid);
            } catch (MediaDrmException | TPMediaDrmFatalException e16) {
                TPNativeLog.printLog(4, TAG, "reset error:" + e16);
            }
        }
        return new TPDirectMediaDrm(uuid);
    }

    public void preload() {
        TPReuseMediaDrm.preloadAsync();
    }

    public void setMediaDrmReuseEnable(boolean z16) {
        this.mIsMediaDrmReuse = z16;
        if (z16) {
            preload();
        }
    }
}
