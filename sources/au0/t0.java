package au0;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import nt0.z9;

/* loaded from: classes10.dex */
public final class t0 {

    /* renamed from: a */
    public static final t0 f9252a;

    /* renamed from: b */
    public static final oh5.g f9253b;

    /* renamed from: c */
    public static final t0 f9254c;

    /* renamed from: d */
    public static final oh5.g f9255d;

    /* renamed from: e */
    public static final oh5.g f9256e;

    static {
        t0 t0Var = new t0();
        f9252a = t0Var;
        oh5.i iVar = oh5.i.f319903d;
        f9253b = oh5.h.b(iVar, s0.f9250d);
        f9254c = t0Var;
        f9255d = oh5.h.b(iVar, r0.f9244d);
        f9256e = oh5.h.b(iVar, q0.f9242d);
    }

    public final String a(n1 n1Var) {
        kotlin.jvm.internal.o.g(n1Var, "<this>");
        if (n1Var.getType() != 0) {
            return n1Var.getType() + '-' + e(n1Var);
        }
        if (n1Var instanceof z9) {
            return "0-local";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(n1Var.getType());
        sb6.append('-');
        String strE = e(n1Var);
        if (strE == null) {
            strE = n1Var.getClass().getName();
        }
        sb6.append(strE);
        return sb6.toString();
    }

    public final boolean b() {
        return ((Boolean) f9253b.getValue()).booleanValue();
    }

    public final l0 c(n1 n1Var) {
        synchronized (f9254c) {
            int iHashCode = n1Var.hashCode();
            Integer numValueOf = Integer.valueOf(iHashCode);
            oh5.g gVar = f9255d;
            if (((Map) gVar.getValue()).containsKey(numValueOf)) {
                Object obj = ((Map) gVar.getValue()).get(Integer.valueOf(iHashCode));
                kotlin.jvm.internal.o.d(obj);
                return (l0) obj;
            }
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            oh5.g gVar2 = f9256e;
            if (!((Map) gVar2.getValue()).containsKey(numValueOf2)) {
                return new l0(n1Var);
            }
            Object obj2 = ((Map) gVar2.getValue()).get(Integer.valueOf(iHashCode));
            kotlin.jvm.internal.o.d(obj2);
            return (l0) obj2;
        }
    }

    public final void d(n1 netScene) {
        kotlin.jvm.internal.o.g(netScene, "netScene");
        if (b()) {
            netScene.trackState().g(300);
            synchronized (f9254c) {
                int iHashCode = netScene.hashCode();
                l0 l0Var = (l0) ((Map) f9256e.getValue()).remove(Integer.valueOf(iHashCode));
                m2.j("MicroMsg.NetSceneTracker", "#onRemoveNetScene: " + l0Var + '@' + iHashCode, null);
                if (l0Var != null) {
                    kl0.k0 k0Var = (kl0.k0) ((j0) bv4.n0.c(j0.class));
                    k0Var.getClass();
                    ((rd5.t0) rd5.t0.f344539d).h(new kl0.h0(k0Var, l0Var, SystemClock.uptimeMillis() - l0Var.f9221c), "MicroMsg.NetSceneTrackFeatureService");
                }
            }
        }
    }

    public final String e(n1 n1Var) {
        String uri;
        kotlin.jvm.internal.o.g(n1Var, "<this>");
        com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
        if (reqResp == null || (uri = reqResp.getUri()) == null) {
            return null;
        }
        if (!wk5.n0.y(uri, "/", false)) {
            return uri;
        }
        String strSubstring = uri.substring(wk5.n0.M(uri, "/", 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
