package p003if;

import android.util.Size;
import bf1.t;
import c71.x1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;
import kf.b;
import kf.f;
import m71.e;
import org.json.JSONException;
import t81.b0;
import t81.q0;
import t81.u;
import t81.z;
import w81.a;
import w81.c;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269687d;

    public h(f fVar) {
        this.f269687d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        e eVar;
        f fVar = this.f269687d;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerPrepared, mp released", null);
            return;
        }
        m2.j(fVar.B(), "onPrepared", null);
        b bVar = fVar.f269655q;
        if (bVar != null) {
            e eVar2 = fVar.f269646h;
            long duration = eVar2 != null ? eVar2.getDuration() : 0;
            z zVar = (z) bVar;
            f fVarB = zVar.b();
            a aVar = zVar.f362352c;
            aVar.getClass();
            if (eVar2 != null && fVarB != null) {
                c cVar = aVar.f389792a;
                if (cVar.f389799f <= 0) {
                    m2.e("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoPrepareEnd, but has not call onMediaPlayerVideoPrepareStart, why?", null);
                } else {
                    if (cVar.f389800g <= 0) {
                        boolean z16 = x8.f182599a;
                        cVar.f389800g = System.currentTimeMillis();
                        q0 q0Var = (q0) fVarB;
                        q0Var.a(1234L, 21L, 1L, false);
                        long j16 = cVar.f389800g - cVar.f389799f;
                        cVar.f389801h = j16;
                        q0Var.a(1234L, 23L, j16, false);
                        m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoPrepareEnd, prepareTime:%s", Long.valueOf(j16));
                        if (x1.c(eVar2)) {
                            q0Var.a(1234L, 46L, 1L, false);
                            q0Var.a(1234L, 48L, j16, false);
                        } else if (aVar.b(eVar2)) {
                            q0Var.a(1234L, 93L, 1L, false);
                            q0Var.a(1234L, 95L, j16, false);
                        } else if (x1.d(eVar2)) {
                            q0Var.a(1234L, 41L, 1L, false);
                            q0Var.a(1234L, 43L, j16, false);
                        }
                    }
                    if (cVar.f389798e <= 0 && duration > 0) {
                        long j17 = (long) ((duration * 1.0d) / 1000.0d);
                        cVar.f389798e = j17;
                        ((q0) fVarB).a(1234L, 35L, 1L, false);
                        m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoPrepareEnd, duration:%s", Long.valueOf(j17));
                    }
                }
            }
        }
        fVar.f269675z = true;
        fVar.r(false);
        if (fVar.U() && (eVar = fVar.f269646h) != null) {
            kf.e eVar3 = fVar.f269647i;
            int videoWidth = eVar != null ? eVar.getVideoWidth() : 0;
            int iC = fVar.C();
            e eVar4 = fVar.f269646h;
            ((b0) eVar3).e(videoWidth, iC, eVar4 != null ? eVar4.getDuration() : 0);
        }
        a aVar2 = fVar.f269668w1;
        if (aVar2 != null) {
            e eVar5 = fVar.f269646h;
            Size size = new Size(eVar5 != null ? eVar5.getVideoWidth() : 0, fVar.C());
            t tVar = (t) aVar2;
            size.toString();
            tVar.f15042e = size;
            tVar.a();
        }
        long j18 = fVar.f269669x;
        if (j18 > 0) {
            fVar.R(j18);
            fVar.f269669x = 0L;
        }
        boolean zA = !fVar.S;
        if (fVar.f269659s.l() instanceof p5) {
            zA = com.tencent.mm.plugin.appbrand.extendplugin.f.a(fVar.f269659s);
        } else {
            m2.s(fVar.B(), "onPrepared, component is not page view", null);
        }
        if (!zA && !fVar.B1.a(fVar.f269659s) && !fVar.W) {
            m2.j(fVar.B(), "onPrepared, stop video auto play when webview in background", null);
            fVar.U = new AtomicBoolean(fVar.f269672y || fVar.f269667w);
            return;
        }
        fVar.W = false;
        if (!fVar.f269672y && !fVar.f269667w) {
            m2.j(fVar.B(), "onPrepared, not set start play when prepared", null);
            return;
        }
        m2.j(fVar.B(), "onPrepared, start play when prepared, mStartWhenPrepared:%s, mControlStartWhenPrepared:%s", Boolean.valueOf(fVar.f269672y), Boolean.valueOf(fVar.f269667w));
        if (fVar.f269657r != null) {
            u uVar = fVar.f269657r;
            if (((Boolean) ((gi5.b) uVar.f362332h).a(uVar, u.f362324m[1])).booleanValue()) {
                m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onMediaPlayerPreparedInternal: castMediaPresent, avoid play when prepared", null);
                return;
            }
        }
        fVar.K(fVar.f269672y, true);
    }
}
