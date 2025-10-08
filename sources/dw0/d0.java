package dw0;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public class d0 implements AudioTrack.OnPlaybackPositionUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ Future f216565a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f216566b;

    /* renamed from: c */
    public final /* synthetic */ b0 f216567c;

    public d0(b0 b0Var, Future future, Runnable runnable) {
        this.f216567c = b0Var;
        this.f216565a = future;
        this.f216566b = runnable;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
        m2.j("MicroMsg.SilkPlayer", "onMarkerReached: ", null);
        Future future = this.f216565a;
        if (future != null && !future.cancel(false)) {
            m2.e("MicroMsg.SilkPlayer", "onMarkerReached: reached too late", null);
            return;
        }
        Future future2 = this.f216567c.f216559e.G;
        if (future2 != null && !future2.isDone()) {
            m2.e("MicroMsg.SilkPlayer", "has uncomplete task", null);
        }
        this.f216567c.f216559e.C = null;
        this.f216567c.f216559e.B = false;
        this.f216567c.f216559e.G = ((rd5.t0) rd5.t0.f344539d).g(this.f216566b);
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
    }
}
