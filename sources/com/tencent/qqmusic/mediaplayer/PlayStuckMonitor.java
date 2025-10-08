package com.tencent.qqmusic.mediaplayer;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.midas.data.APMidasPluginInfo;
import di5.p;
import di5.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b!\u0010\"J\u0006\u0010\u0003\u001a\u00020\u0002J,\u0010\t\u001a\u00020\u00022$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0004J&\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0007J \u0010\u0010\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001a\u0010\u0019R4\u0010\u001b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001f\u0010 \u00a8\u0006#"}, d2 = {"Lcom/tencent/qqmusic/mediaplayer/PlayStuckMonitor;", "", "Loh5/f0;", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "Lkotlin/Function4;", "", "", "", "callback", "setOnPlayStuckListener", "decodeTime", "playTime", "continuous", "underrunCount", "onPlayStuck", "Lkotlin/Function2;", "setAudioTrackFlushListener", "writeCount", "bufferSize", "onAudioTrackFlush", "Landroid/os/HandlerThread;", "mHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "mHandlerForFlush", "mCallback", "Ldi5/r;", "mAudioTrackFlushCallback", "Ldi5/p;", "mEnable", "Z", "<init>", "()V", "player_qqmusic_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class PlayStuckMonitor {
    public static final PlayStuckMonitor INSTANCE = new PlayStuckMonitor();
    private static p mAudioTrackFlushCallback;
    private static r mCallback;
    private static boolean mEnable;
    private static Handler mHandler;
    private static Handler mHandlerForFlush;
    private static HandlerThread mHandlerThread;

    static {
        HandlerThread handlerThread = new HandlerThread("AudioTrackFlushMonitor");
        handlerThread.start();
        mHandlerForFlush = new Handler(handlerThread.getLooper());
    }

    private PlayStuckMonitor() {
    }

    public static final /* synthetic */ r access$getMCallback$p(PlayStuckMonitor playStuckMonitor) {
        r rVar = mCallback;
        if (rVar != null) {
            return rVar;
        }
        o.o("mCallback");
        throw null;
    }

    public final void init() {
        HandlerThread handlerThread = new HandlerThread("PlayStuckMonitor");
        mHandlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = mHandlerThread;
        if (handlerThread2 != null) {
            mHandler = new Handler(handlerThread2.getLooper());
        } else {
            o.o("mHandlerThread");
            throw null;
        }
    }

    public final void onAudioTrackFlush(final int i16, final int i17) {
        Handler handler;
        final p pVar = mAudioTrackFlushCallback;
        if (pVar == null || (handler = mHandlerForFlush) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.PlayStuckMonitor$onAudioTrackFlush$$inlined$apply$lambda$1
            @Override // java.lang.Runnable
            public final void run() {
                pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
            }
        });
    }

    public final void onPlayStuck(final long j16, final long j17, final boolean z16, final int i16) {
        if (mEnable) {
            Handler handler = mHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.tencent.qqmusic.mediaplayer.PlayStuckMonitor.onPlayStuck.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayStuckMonitor.access$getMCallback$p(PlayStuckMonitor.INSTANCE).E(Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(z16), Integer.valueOf(i16));
                    }
                });
            } else {
                o.o("mHandler");
                throw null;
            }
        }
    }

    public final void setAudioTrackFlushListener(p callback) {
        o.h(callback, "callback");
        mAudioTrackFlushCallback = callback;
    }

    public final void setOnPlayStuckListener(r callback) {
        o.h(callback, "callback");
        mCallback = callback;
        mEnable = true;
    }
}
