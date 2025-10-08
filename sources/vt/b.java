package vt;

import android.os.Bundle;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.v4;
import gf5.ad0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nt0.w1;
import pa0.m4;
import pa0.z2;
import vj.i9;
import vj.k9;
import vj.q8;

@cv4.b
/* loaded from: classes9.dex */
public final class b extends bv4.w implements wt.z {

    /* renamed from: d */
    public final SparseArray f385916d;

    /* renamed from: e */
    public final SparseArray f385917e;

    /* renamed from: f */
    public final ArrayList f385918f;

    /* renamed from: g */
    public boolean f385919g;

    public b() {
        SparseArray sparseArray = new SparseArray();
        this.f385916d = sparseArray;
        this.f385917e = new SparseArray();
        this.f385918f = new ArrayList();
        a aVar = new a(this);
        m2.j("MicroMsg.AudioPanelFeatureService", "init AudioPanelFeatureService", null);
        this.f385919g = ((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode();
        ci1.c cVar = new ci1.c();
        synchronized (sparseArray) {
            HashSet hashSet = (HashSet) sparseArray.get(1);
            if (hashSet == null) {
                hashSet = new HashSet();
                sparseArray.put(1, hashSet);
            }
            hashSet.add(cVar);
        }
        if (!((z2) ((q8) bv4.n0.c(q8.class))).Fa()) {
            bi1.a aVar2 = bi1.a.f16231a;
            da(1, (zh1.s) ((oh5.n) bi1.a.f16232b.f16233J).getValue());
        }
        bi1.a aVar3 = bi1.a.f16231a;
        bi1.a0 a0Var = bi1.a.f16232b;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "initAudioPanelFloatBallHelper %s", Integer.valueOf(a0Var.hashCode()));
        ((i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().a0(36, (bi1.g) ((oh5.n) a0Var.I).getValue());
        a0Var.f16245y = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(aVar);
    }

    public void Ba(gi1.b bVar) {
        if (bVar == null) {
            return;
        }
        m2.j("MicroMsg.AudioPanelFeatureService", "updateAudioPlayInfo " + bVar, null);
        Set set = (Set) this.f385917e.get(bVar.f394651d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.s) it.next()).t(bVar);
            }
        }
    }

    @Override // zh1.o
    public void M1(gi1.b playInfo) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        m2.j("MicroMsg.AudioPanelFeatureService", "onAudioHistoryStop bizType: " + playInfo.f394651d, null);
        Set set = (Set) this.f385916d.get(playInfo.f394651d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.o) it.next()).M1(playInfo);
            }
        }
    }

    @Override // zh1.o
    public void O0(gi1.b playInfo, int i16, int i17) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        m2.j("MicroMsg.AudioPanelFeatureService", "onAudioHistoryPlay bizType: " + playInfo.f394651d, null);
        Set set = (Set) this.f385916d.get(playInfo.f394651d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.o) it.next()).O0(playInfo, i16, i17);
            }
        }
    }

    public void aa(gi1.b bVar) {
        if (bVar == null) {
            return;
        }
        m2.j("MicroMsg.AudioPanelFeatureService", "addAudioPlayingInfo " + bVar, null);
        Set set = (Set) this.f385917e.get(bVar.f394651d);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.s) it.next()).j0(bVar);
            }
        }
    }

    public void da(int i16, zh1.s sVar) {
        if (sVar != null) {
            synchronized (this.f385917e) {
                HashSet hashSet = (HashSet) this.f385917e.get(i16);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f385917e.put(i16, hashSet);
                }
                hashSet.add(sVar);
            }
        }
    }

    public wt.a0 fa() {
        bi1.a.f16231a.getClass();
        return bi1.a.f16232b;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int ga() {
        /*
            r7 = this;
            bi1.f0 r0 = bi1.f0.f16256a
            oh5.g r1 = bi1.f0.f16258c
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            r0.a()
            boolean r0 = r0.a()
            r2 = 1
            r3 = 0
            r4 = 2
            if (r0 == 0) goto L57
            java.lang.Class<vj.j9> r0 = vj.j9.class
            bv4.m r0 = bv4.n0.c(r0)
            vj.j9 r0 = (vj.j9) r0
            pa0.e4 r0 = (pa0.e4) r0
            r0.getClass()
            y84.a r0 = y84.a.f432916a
            java.lang.String r5 = "key_recommend_loaded"
            boolean r0 = r0.a(r5, r3)
            if (r0 != 0) goto L69
            java.lang.String r0 = "getAudioPanelShowStyle taskbar data not loaded"
            r5 = 0
            java.lang.String r6 = "MicroMsg.AudioPanelTaskBarConfig"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r0, r5)
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r4
            if (r0 == 0) goto L67
            goto L68
        L57:
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r4
            if (r0 == 0) goto L67
            goto L68
        L67:
            r2 = r3
        L68:
            r4 = r2
        L69:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vt.b.ga():int");
    }

    @Override // zh1.o
    public void k7(int i16, gi1.b bVar, int i17, Bundle bundle, zh1.n nVar) {
        m2.j("MicroMsg.AudioPanelFeatureService", "onAudioHistoryEnterCurrentTask bizType: " + i16, null);
        Set set = (Set) this.f385916d.get(i16);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.o) it.next()).k7(i16, bVar, i17, bundle, nVar);
            }
        }
    }

    @Override // zh1.o
    public void m1(gi1.b playInfo) {
        kotlin.jvm.internal.o.g(playInfo, "playInfo");
        Set set = (Set) this.f385916d.get(playInfo.f394651d);
        String str = "onAudioHistoryPause bizType: " + playInfo.f394651d + ", listeners: %s";
        Object[] objArr = new Object[1];
        objArr[0] = set != null ? Integer.valueOf(set.size()) : null;
        m2.j("MicroMsg.AudioPanelFeatureService", str, objArr);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.o) it.next()).m1(playInfo);
            }
        }
    }

    public gi1.b ma() {
        do5.j jVarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
        ad0 ad0VarJ0 = jVarNa != null ? ((do5.k) jVarNa).j0() : null;
        ((m4) ((k9) bv4.n0.c(k9.class))).getClass();
        if (ad0VarJ0 != null) {
            return v4.h(ad0VarJ0);
        }
        return null;
    }

    public boolean sa() {
        return ((Boolean) ((oh5.n) bi1.f0.f16260e).getValue()).booleanValue();
    }

    public boolean ya() {
        if (!bi1.s0.f16298d || ((z2) ((q8) bv4.n0.c(q8.class))).Ka()) {
            return false;
        }
        return (((w1.j() & 268435456) > 0L ? 1 : ((w1.j() & 268435456) == 0L ? 0 : -1)) == 0) && !((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode();
    }
}
