package k9;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* loaded from: classes12.dex */
public final class j implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: h, reason: collision with root package name */
    public static final j f287755h = new j();

    /* renamed from: d, reason: collision with root package name */
    public volatile long f287756d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f287757e;

    /* renamed from: f, reason: collision with root package name */
    public Choreographer f287758f;

    /* renamed from: g, reason: collision with root package name */
    public int f287759g;

    public j() {
        HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f287757e = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        this.f287756d = j16;
        this.f287758f.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 0) {
            this.f287758f = Choreographer.getInstance();
            return true;
        }
        if (i16 == 1) {
            int i17 = this.f287759g + 1;
            this.f287759g = i17;
            if (i17 == 1) {
                this.f287758f.postFrameCallback(this);
            }
            return true;
        }
        if (i16 != 2) {
            return false;
        }
        int i18 = this.f287759g - 1;
        this.f287759g = i18;
        if (i18 == 0) {
            this.f287758f.removeFrameCallback(this);
            this.f287756d = 0L;
        }
        return true;
    }
}
