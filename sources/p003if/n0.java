package p003if;

import af.k;
import af.v;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import kf.e;
import t81.b0;
import ze.f;

/* loaded from: classes8.dex */
public class n0 implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269709a;

    public n0(f fVar) {
        this.f269709a = fVar;
    }

    @Override // af.v
    public void a(Surface surface) {
        if (surface != null) {
            m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onSetPlaybackSurface surface:%d", Integer.valueOf(surface.hashCode()));
        } else {
            m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onSetPlaybackSurface surface null", null);
        }
        this.f269709a.T(surface);
    }

    @Override // af.v
    public float b() {
        f fVar = this.f269709a;
        if (fVar.C() <= 0) {
            return 1.0f;
        }
        return (fVar.f269646h != null ? r1.getVideoWidth() : 0) / fVar.C();
    }

    @Override // af.v
    public void c(String str) {
        boolean zEqualsIgnoreCase = AssetExtension.SCENE_PLAY.equalsIgnoreCase(str);
        f fVar = this.f269709a;
        if (zEqualsIgnoreCase) {
            m2.j(fVar.B(), "IVideoPlayerAddOnVideoController operate, play", null);
            fVar.W = true;
            fVar.Q(new t(fVar));
        } else if ("stop".equalsIgnoreCase(str)) {
            m2.j(fVar.B(), "IVideoPlayerAddOnVideoController operate, stop", null);
            fVar.Q(new f$$b(fVar));
        } else if ("pause".equalsIgnoreCase(str)) {
            m2.j(fVar.B(), "IVideoPlayerAddOnVideoController operate, pause", null);
            fVar.Q(new f$$c(fVar, false));
        } else {
            m2.e("MicroMsg.SameLayer.VideoPluginHandler", "IVideoPlayerAddOnVideoController not support: " + str, null);
        }
    }

    @Override // af.v
    public void f(boolean z16) {
        m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onBackgroundPlaybackChange playInBackground:%b", Boolean.valueOf(z16));
        e eVar = this.f269709a.f269647i;
        if (eVar != null) {
            ((b0) eVar).d(z16);
        }
    }

    @Override // af.v
    public void i() {
        f fVar = this.f269709a;
        fVar.B();
        f fVar2 = fVar.f269659s;
        if (fVar2 != null) {
            fVar.P(fVar2);
        }
    }

    @Override // af.v
    public boolean isPlaying() {
        return this.f269709a.G();
    }

    @Override // af.v
    public void pause() {
        h81.f fVarA;
        f fVar = this.f269709a;
        m2.j(fVar.B(), "pause", null);
        fVar.Q(new f$$c(fVar, false));
        f fVar2 = fVar.f269659s;
        if (fVar2 == null || (fVarA = k.a(fVar2)) == null || !fVarA.f259790p) {
            return;
        }
        m2.j(fVar.B(), "setPlayingWhenEnterBackground", null);
        fVar.U = null;
    }

    @Override // af.v
    public void start() {
        f fVar = this.f269709a;
        m2.j(fVar.B(), "start", null);
        fVar.W = true;
        fVar.Q(new t(fVar));
    }
}
