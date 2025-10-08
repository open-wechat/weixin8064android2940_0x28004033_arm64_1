package ix0;

import ah0.v;
import android.widget.FrameLayout;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import kotlin.jvm.internal.o;
import p23.m0;
import p23.r0;

@cv4.b
/* loaded from: classes8.dex */
public final class k extends w implements i {

    /* renamed from: d, reason: collision with root package name */
    public gx0.f f274880d;

    public void aa() {
        e0 e0Var;
        m2.j("MagicNewPlayableFeatureService", "pauseBiz", null);
        gx0.f fVar = this.f274880d;
        if (fVar != null) {
            m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "pause manualPause:" + fVar.f256768h, null);
            if (fVar.f256768h || (e0Var = fVar.f256764d) == null) {
                return;
            }
            ((r0) e0Var).r();
        }
    }

    public void da() {
        m2.j("MagicNewPlayableFeatureService", "resumeBiz", null);
        gx0.f fVar = this.f274880d;
        if (fVar != null) {
            m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "resume", null);
            e0 e0Var = fVar.f256764d;
            if (e0Var != null) {
                ((r0) e0Var).v();
            }
        }
    }

    public void fa(String eventName, String eventData) {
        o.g(eventName, "eventName");
        o.g(eventData, "eventData");
        gx0.f fVar = this.f274880d;
        if (fVar != null) {
            if (fVar != null) {
                fVar.F(eventName, eventData);
            }
        } else {
            m2.j("MagicNewPlayableFeatureService", "sendEvent eventName:" + eventName + " biz nil, eventData: " + eventData, null);
        }
    }

    public void ga(boolean z16) {
        m2.j("MagicNewPlayableFeatureService", "setMute isMute:" + z16, null);
        gx0.f fVar = this.f274880d;
        if (fVar != null) {
            m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "muteAudio mute:" + z16, null);
            e0 e0Var = fVar.f256764d;
            if (e0Var != null) {
                r0 r0Var = (r0) e0Var;
                r0Var.w(new m0(r0Var, z16));
            }
        }
    }

    public synchronized void ma(FrameLayout frameLayout, fx0.a aVar) {
        gx0.f fVar;
        gx0.f fVar2;
        StringBuilder sb6 = new StringBuilder("startBiz view null:");
        boolean z16 = true;
        sb6.append(frameLayout == null);
        sb6.append(" callback null:");
        if (aVar != null) {
            z16 = false;
        }
        sb6.append(z16);
        m2.j("MagicNewPlayableFeatureService", sb6.toString(), null);
        if (this.f274880d == null) {
            gx0.f fVar3 = new gx0.f();
            fVar3.f256772o = new j(this);
            this.f274880d = fVar3;
            m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "start", null);
            v.V(new gx0.e(fVar3));
        }
        if (frameLayout != null && (fVar2 = this.f274880d) != null) {
            fVar2.G(frameLayout);
        }
        if (aVar != null && (fVar = this.f274880d) != null) {
            fVar.f256767g = aVar;
        }
    }

    public synchronized void sa() {
        m2.j("MagicNewPlayableFeatureService", "stopBiz", null);
        gx0.f fVar = this.f274880d;
        if (fVar != null) {
            fVar.E();
        }
        this.f274880d = null;
    }
}
