package com.tencent.tmassistantsdk.downloadservice;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class DownloadListenerManager {
    protected static DownloadListenerManager mDownloadListenerManager;
    protected final ArrayList<IDownloadManagerListener> mListeners = new ArrayList<>();

    public static DownloadListenerManager getInstance() {
        if (mDownloadListenerManager == null) {
            mDownloadListenerManager = new DownloadListenerManager();
        }
        return mDownloadListenerManager;
    }

    public synchronized void Add(IDownloadManagerListener iDownloadManagerListener) {
        if (!this.mListeners.contains(iDownloadManagerListener)) {
            this.mListeners.add(iDownloadManagerListener);
        }
    }

    public synchronized void OnDownloadProgressChanged(String str, long j16, long j17) {
        Iterator<IDownloadManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().OnDownloadProgressChanged(str, j16, j17);
        }
    }

    public synchronized void OnDownloadStateChanged(String str, int i16, int i17, String str2, boolean z16, boolean z17) {
        Iterator<IDownloadManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().OnDownloadStateChanged(str, i16, i17, str2, z16, z17);
        }
    }

    public synchronized void Remove(IDownloadManagerListener iDownloadManagerListener) {
        this.mListeners.remove(iDownloadManagerListener);
    }
}
