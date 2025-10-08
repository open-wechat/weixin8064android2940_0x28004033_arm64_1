package com.tencent.tav.decoder.thread;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0002H$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/tav/decoder/thread/ReActionHandlerThread;", "Landroid/os/HandlerThread;", "Loh5/f0;", "start", "action", "release", "doAction", "", "TAG", "Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "<init>", "(Ljava/lang/String;)V", "tav-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class ReActionHandlerThread extends HandlerThread {
    private final String TAG;
    private Handler handler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReActionHandlerThread(String name) {
        super(name);
        o.g(name, "name");
        this.TAG = "ReHandlerThread-".concat(name);
    }

    public final void action() {
        Logger.v(this.TAG, "action: " + this + ' ' + hashCode());
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.tav.decoder.thread.ReActionHandlerThread.action.1
                @Override // java.lang.Runnable
                public final void run() {
                    ReActionHandlerThread.this.doAction();
                }
            });
        }
    }

    public abstract void doAction();

    public final synchronized void release() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        quitSafely();
    }

    @Override // java.lang.Thread
    public void start() {
        super.start();
        this.handler = new Handler(getLooper());
    }
}
