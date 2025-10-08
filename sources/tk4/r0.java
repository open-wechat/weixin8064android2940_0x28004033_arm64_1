package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365290d;

    public r0(z0 z0Var) {
        this.f365290d = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        q qVar;
        z0 z0Var = this.f365290d;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerSeekComplete, mp released", null);
            return;
        }
        q qVar2 = z0Var.U;
        if (qVar2 != null) {
            try {
                qVar2.a("onVideoSeekEnd", qVar2.c());
            } catch (JSONException e16) {
                m2.e(qVar2.f365272a, "onVideoSeedEnd fail", e16);
            }
        }
        m2.j(z0Var.x(), "onSeekComplete", null);
        if (z0Var.f365317p) {
            if (z0Var.M && z0Var.N) {
                m2.e(z0Var.x(), "onSeekComplete, background not allow play", null);
                return;
            }
            m2.j(z0Var.x(), "onSeekComplete, start when seek complete", null);
            z0Var.f365317p = false;
            z0Var.A(false, true);
            return;
        }
        m71.e eVar = z0Var.f365315n;
        kotlin.jvm.internal.o.d(eVar);
        boolean zIsPlaying = eVar.isPlaying();
        if (!z0Var.f365319q || (z0Var.M && z0Var.N)) {
            m2.j(z0Var.x(), "onSeekComplete, video not playing before seeking, isCurrentPlaying:%b", Boolean.valueOf(zIsPlaying));
            if (!zIsPlaying && z0Var.J()) {
                m2.j(z0Var.x(), "onSeekComplete, dispatch pause again", null);
                q qVar3 = z0Var.U;
                if (qVar3 != null) {
                    qVar3.e(false);
                }
            }
            if (zIsPlaying && z0Var.M && z0Var.N) {
                z0Var.Y = new AtomicBoolean(true);
                z0Var.z();
                return;
            }
            return;
        }
        m71.e eVar2 = z0Var.f365315n;
        kotlin.jvm.internal.o.d(eVar2);
        long duration = eVar2.getDuration();
        m71.e eVar3 = z0Var.f365315n;
        kotlin.jvm.internal.o.d(eVar3);
        long currentPosition = eVar3.getCurrentPosition();
        m2.j(z0Var.x(), "onSeekComplete, video playing before seeking, isCurrentPlaying:%b, position:%s, duration:%s", Boolean.valueOf(zIsPlaying), Long.valueOf(currentPosition), Long.valueOf(duration));
        z0Var.f365319q = false;
        long j16 = 1000;
        if (currentPosition / j16 < duration / j16) {
            m2.j(z0Var.x(), "onSeekComplete, video not end", null);
            if (zIsPlaying && z0Var.J()) {
                m2.j(z0Var.x(), "onSeekComplete, dispatch play again", null);
                q qVar4 = z0Var.U;
                if (qVar4 != null) {
                    qVar4.f(false);
                    return;
                }
                return;
            }
            return;
        }
        m2.j(z0Var.x(), "onSeekComplete, video ends", null);
        m71.e eVar4 = z0Var.f365315n;
        if (eVar4 != null) {
            eVar4.pause();
        }
        if (z0Var.J() && (qVar = z0Var.U) != null) {
            qVar.f(false);
        }
        m71.e eVar5 = z0Var.f365315n;
        if (eVar5 != null) {
            eVar5.start();
        }
    }
}
