package df;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;

/* loaded from: classes8.dex */
public class d implements af.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210876a;

    public d(b bVar) {
        this.f210876a = bVar;
    }

    @Override // af.v
    public void a(Surface surface) {
        m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "onSetPlaybackSurface surface:%d", Integer.valueOf(surface.hashCode()));
        this.f210876a.N(surface);
    }

    @Override // af.v
    public float b() {
        int i16 = this.f210876a.f210839r;
        if (i16 > 0) {
            return r0.f210838q / i16;
        }
        return 1.0f;
    }

    @Override // af.v
    public void c(String str) {
        boolean zEqualsIgnoreCase = AssetExtension.SCENE_PLAY.equalsIgnoreCase(str);
        b bVar = this.f210876a;
        if (zEqualsIgnoreCase) {
            m2.j(bVar.w(), "IVideoPlayerAddOnVideoController operate, play", null);
            bVar.H();
            return;
        }
        if ("stop".equalsIgnoreCase(str)) {
            m2.j(bVar.w(), "IVideoPlayerAddOnVideoController operate, stop", null);
            bVar.C("stop", null);
            return;
        }
        if ("pause".equalsIgnoreCase(str)) {
            m2.j(bVar.w(), "IVideoPlayerAddOnVideoController operate, pause", null);
            bVar.C("pause", null);
        } else if ("resume".equalsIgnoreCase(str)) {
            m2.j(bVar.w(), "IVideoPlayerAddOnVideoController operate, resume", null);
            bVar.C("resume", null);
        } else {
            m2.e("MicroMsg.SameLayer.LivePlayerPluginHandler", "IVideoPlayerAddOnVideoController not support: " + str, null);
        }
    }

    @Override // af.v
    public void f(boolean z16) {
        m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "onBackgroundPlaybackChange playInBackground:%b", Boolean.valueOf(z16));
        b bVar = this.f210876a;
        ef.b bVar2 = bVar.f210835n;
        if (bVar2 != null) {
            ((m81.k) bVar2).b(bVar.f298014d, z16);
        }
    }

    @Override // af.v
    public void i() {
        m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "resetPlayer", null);
    }

    @Override // af.v
    public boolean isPlaying() {
        return this.f210876a.z();
    }

    @Override // af.v
    public void pause() {
        h81.f fVarA;
        b bVar = this.f210876a;
        m2.j(bVar.w(), "pause", null);
        bVar.C("stop", null);
        ze.f fVar = bVar.f210837p;
        if (fVar == null || (fVarA = af.k.a(fVar)) == null || !fVarA.f259790p) {
            return;
        }
        m2.j(bVar.w(), "setPlayingWhenEnterBackground", null);
        bVar.G = null;
    }

    @Override // af.v
    public void start() {
        m2.j(this.f210876a.w(), "start", null);
        this.f210876a.H();
        if (b.f210827p0 && this.f210876a.z()) {
            this.f210876a.C("resume", null);
        }
    }
}
