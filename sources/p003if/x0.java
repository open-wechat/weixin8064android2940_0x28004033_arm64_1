package p003if;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import kf.e;
import org.json.JSONException;
import org.json.JSONObject;
import t81.b0;
import t81.m0;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269736d;

    public x0(f fVar) {
        this.f269736d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        f fVar = this.f269736d;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerSeekComplete, mp released", null);
            return;
        }
        m2.j(fVar.B(), "onSeekComplete", null);
        if (fVar.U()) {
            e eVar = fVar.f269647i;
            m71.e eVar2 = fVar.f269646h;
            int currentPosition = eVar2 != null ? eVar2.getCurrentPosition() : 0;
            b0 b0Var = (b0) eVar;
            b0Var.f362278g = false;
            e4 e4Var = b0Var.f362276e;
            if (e4Var != null && e4Var.e() && b0Var.f362272a != null) {
                m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onVideoSeekComplete, dispatch onVideoTimeUpdate", null);
                m71.e eVar3 = b0Var.f362272a.f269646h;
                b0Var.h(eVar3 != null ? eVar3.getCurrentPosition() : 0, (int) (b0Var.f362274c * 1000.0d));
            }
            try {
                JSONObject jSONObjectB = b0Var.b();
                jSONObjectB.put("position", currentPosition);
                b0Var.a(new m0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onXWebVideoSeekComplete fail", e16);
            }
        }
        if (fVar.f269661t) {
            m2.j(fVar.B(), "onSeekComplete, start when seek complete", null);
            fVar.f269661t = false;
            fVar.K(false, true);
            return;
        }
        boolean zIsPlaying = fVar.f269646h.isPlaying();
        if (!fVar.f269663u) {
            m2.j(fVar.B(), "onSeekComplete, video not playing before seeking, isCurrentPlaying:%b", Boolean.valueOf(zIsPlaying));
            if (zIsPlaying || !fVar.U()) {
                return;
            }
            m2.j(fVar.B(), "onSeekComplete, dispatch pause again", null);
            ((b0) fVar.f269647i).f(false);
            return;
        }
        long duration = fVar.f269646h.getDuration();
        long currentPosition2 = fVar.f269646h.getCurrentPosition();
        m2.j(fVar.B(), "onSeekComplete, video playing before seeking, isCurrentPlaying:%b, position:%s, duration:%s", Boolean.valueOf(zIsPlaying), Long.valueOf(currentPosition2), Long.valueOf(duration));
        fVar.f269663u = false;
        if (currentPosition2 / 1000 >= duration / 1000) {
            m2.j(fVar.B(), "onSeekComplete, video ends", null);
            fVar.f269646h.pause();
            fVar.f269646h.start();
        } else {
            m2.j(fVar.B(), "onSeekComplete, video not end", null);
            if (zIsPlaying && fVar.U()) {
                m2.j(fVar.B(), "onSeekComplete, dispatch play again", null);
                ((b0) fVar.f269647i).g(false);
            }
        }
    }
}
