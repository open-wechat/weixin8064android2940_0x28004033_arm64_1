package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class o extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f345568d;

    public o(y yVar) {
        this.f345568d = yVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        try {
            for (zq.q qVar : ((zq.c) zq.g.f(sg0.w.class)).all()) {
                if (zq.g.d(zq.g.f446839c, qVar)) {
                    ((sg0.w) ((zq.n) qVar.get())).onNetworkChange(i16);
                }
            }
            HashSet hashSet = new HashSet();
            synchronized (this.f345568d.f345593c) {
                hashSet.addAll(this.f345568d.f345593c);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.network.s0) it.next()).onNetworkChange(i16);
            }
        } catch (Exception e16) {
            m2.n("MMKernel.CoreNetwork", e16, "onNetworkChange caught crash", new Object[0]);
        }
    }
}
