package com.tencent.thumbplayer.utils;

import android.os.Looper;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.q0;
import androidx.lifecycle.x;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public class TPProcessLifeCycleEventPublisher implements x {
    public static final int EVENT_PROCESS_LIFE_CYCLE_CREATE = 0;
    public static final int EVENT_PROCESS_LIFE_CYCLE_DESTROY = 5;
    public static final int EVENT_PROCESS_LIFE_CYCLE_PAUSE = 2;
    public static final int EVENT_PROCESS_LIFE_CYCLE_RESUME = 3;
    public static final int EVENT_PROCESS_LIFE_CYCLE_START = 1;
    public static final int EVENT_PROCESS_LIFE_CYCLE_STOP = 4;
    public static final int EVENT_PROCESS_ON_BACKGROUND = 2;
    public static final int EVENT_PROCESS_ON_FOREGROUND = 3;
    private static final int STATE_INITED = 2;
    private static final int STATE_INITING = 1;
    private static final int STATE_UNINITED = 0;
    private static final int STATE_UNINITING = 3;
    private static final String TAG = "TPProcessLifeCycleEventPublisher";
    private static TPProcessLifeCycleEventPublisher mObserver = new TPProcessLifeCycleEventPublisher();
    private static int mState = 0;
    private static CopyOnWriteArraySet<ITPOnProcessLifeCycleChangeListener> mListeners = new CopyOnWriteArraySet<>();

    public interface ITPOnProcessLifeCycleChangeListener {
        void onEvent(int i16);
    }

    @Target({ElementType.LOCAL_VARIABLE, ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TPProcessLiftCycleEventId {
    }

    private TPProcessLifeCycleEventPublisher() {
    }

    public static void addEventListener(ITPOnProcessLifeCycleChangeListener iTPOnProcessLifeCycleChangeListener) {
        if (mListeners.add(iTPOnProcessLifeCycleChangeListener)) {
            TPLogUtil.i(TAG, "add ProcessLifeCycleChangeListener: " + iTPOnProcessLifeCycleChangeListener);
        }
    }

    public static void clearEventListener() {
        mListeners.clear();
        TPLogUtil.i(TAG, "clear ProcessLifeCycleChangeListeners");
    }

    public static synchronized void init() {
        int i16 = mState;
        if (i16 != 2 && i16 != 1) {
            if (i16 == 3) {
                TPLogUtil.i(TAG, "current state is UNINITING, no need to init, just change state to INITED");
                mState = 2;
                return;
            }
            mState = 1;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                q0.f7315o.f7321i.a(mObserver);
                mState = 2;
                TPLogUtil.i(TAG, "init successfully");
            } else {
                TPThreadPool.getInstance().postRunnableOnMainThread(new Runnable() { // from class: com.tencent.thumbplayer.utils.TPProcessLifeCycleEventPublisher.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (TPProcessLifeCycleEventPublisher.class) {
                            if (TPProcessLifeCycleEventPublisher.mState != 1) {
                                TPLogUtil.i(TPProcessLifeCycleEventPublisher.TAG, "stop init, current state:" + TPProcessLifeCycleEventPublisher.mState);
                            } else {
                                q0.f7315o.f7321i.a(TPProcessLifeCycleEventPublisher.mObserver);
                                int unused = TPProcessLifeCycleEventPublisher.mState = 2;
                                TPLogUtil.i(TPProcessLifeCycleEventPublisher.TAG, "init successfully");
                            }
                        }
                    }
                });
            }
            return;
        }
        TPLogUtil.i(TAG, "no need to init, current state:" + mState);
    }

    @l0(m.ON_CREATE)
    private void onCreate() {
        TPLogUtil.i(TAG, "onCreate");
        postEventToAllListeners(0);
    }

    @l0(m.ON_DESTROY)
    private void onDestroy() {
        TPLogUtil.i(TAG, "onDestroy");
        postEventToAllListeners(5);
    }

    @l0(m.ON_PAUSE)
    private void onPause() {
        TPLogUtil.i(TAG, "onPause");
        postEventToAllListeners(2);
    }

    @l0(m.ON_RESUME)
    private void onResume() {
        TPLogUtil.i(TAG, "onResume");
        postEventToAllListeners(3);
    }

    @l0(m.ON_START)
    private void onStart() {
        TPLogUtil.i(TAG, "onStart");
        postEventToAllListeners(1);
    }

    @l0(m.ON_STOP)
    private void onStop() {
        TPLogUtil.i(TAG, "onStop");
        postEventToAllListeners(4);
    }

    private void postEventToAllListeners(int i16) {
        Iterator<ITPOnProcessLifeCycleChangeListener> it = mListeners.iterator();
        while (it.hasNext()) {
            it.next().onEvent(i16);
        }
    }

    public static void removeEventListener(ITPOnProcessLifeCycleChangeListener iTPOnProcessLifeCycleChangeListener) {
        if (mListeners.remove(iTPOnProcessLifeCycleChangeListener)) {
            TPLogUtil.i(TAG, "remove ProcessLifeCycleChangeListener: " + iTPOnProcessLifeCycleChangeListener);
        }
    }

    public static synchronized void uninit() {
        int i16 = mState;
        if (i16 != 0 && i16 != 3) {
            if (i16 == 1) {
                TPLogUtil.i(TAG, "current state is initing, no need to uninit, just change state to uninited");
                mState = 0;
                return;
            }
            mState = 3;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                q0.f7315o.f7321i.c(mObserver);
                mState = 0;
                TPLogUtil.i(TAG, "uninit successfully");
            } else {
                TPThreadPool.getInstance().postRunnableOnMainThread(new Runnable() { // from class: com.tencent.thumbplayer.utils.TPProcessLifeCycleEventPublisher.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (TPProcessLifeCycleEventPublisher.class) {
                            if (TPProcessLifeCycleEventPublisher.mState != 3) {
                                TPLogUtil.i(TPProcessLifeCycleEventPublisher.TAG, "stop uninit, current state:" + TPProcessLifeCycleEventPublisher.mState);
                            } else {
                                q0.f7315o.f7321i.c(TPProcessLifeCycleEventPublisher.mObserver);
                                int unused = TPProcessLifeCycleEventPublisher.mState = 0;
                                TPLogUtil.i(TPProcessLifeCycleEventPublisher.TAG, "uninit successfully");
                            }
                        }
                    }
                });
            }
            return;
        }
        TPLogUtil.i(TAG, "no need to uninit, current state:" + mState);
    }
}
