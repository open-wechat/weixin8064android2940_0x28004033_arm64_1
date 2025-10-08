package com.tencent.thumbplayer.utils;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class TPGlobalEventNofication {
    public static final int EVENT_ID_APP_ENTER_BACKGROUND = 100001;
    public static final int EVENT_ID_APP_ENTER_FOREGROUND = 100002;
    public static final int EVENT_ID_UPC_CHANGED = 100003;
    private static final String TAG = "TPGlobalEventNofication";
    private static CopyOnWriteArrayList<OnGlobalEventChangeListener> mListeners = new CopyOnWriteArrayList<>();

    public interface OnGlobalEventChangeListener {
        void onEvent(int i16, int i17, int i18, Object obj);
    }

    public static synchronized void addEventListener(OnGlobalEventChangeListener onGlobalEventChangeListener) {
        CopyOnWriteArrayList<OnGlobalEventChangeListener> copyOnWriteArrayList = mListeners;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.contains(onGlobalEventChangeListener)) {
            mListeners.add(onGlobalEventChangeListener);
            TPLogUtil.i(TAG, "add onNetStatus change listener: " + onGlobalEventChangeListener + ", mListeners: " + mListeners.size());
        }
    }

    public static synchronized void postGlobalEvent(int i16, int i17, int i18, Object obj) {
        Iterator<OnGlobalEventChangeListener> it = mListeners.iterator();
        while (it.hasNext()) {
            it.next().onEvent(i16, i17, i18, obj);
        }
    }

    public static synchronized void removeEventListener(OnGlobalEventChangeListener onGlobalEventChangeListener) {
        CopyOnWriteArrayList<OnGlobalEventChangeListener> copyOnWriteArrayList = mListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(onGlobalEventChangeListener);
            TPLogUtil.i(TAG, "remove netStatusChangeListener, listener: " + onGlobalEventChangeListener + ", mListeners: " + mListeners.size());
        }
    }
}
