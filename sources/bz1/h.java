package bz1;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderNearBy;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import rt.a0;
import wq4.pv3;

/* loaded from: classes9.dex */
public class h implements u0 {

    /* renamed from: d */
    public final /* synthetic */ ExtControlProviderNearBy f18708d;

    public h(ExtControlProviderNearBy extControlProviderNearBy) {
        this.f18708d = extControlProviderNearBy;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof sb3.f) {
            ExtControlProviderNearBy extControlProviderNearBy = this.f18708d;
            if (extControlProviderNearBy.f94364t == null) {
                return;
            }
            sb3.f fVar = (sb3.f) n1Var;
            m2.j("MicroMsg.ExtControlProviderNearBy", "get lbsfriend errcode: " + i17 + ", errType: " + i16, null);
            if (i16 == 0 && i17 == 0) {
                extControlProviderNearBy.f94360p = fVar.K();
                List list = extControlProviderNearBy.f94360p;
                if (list == null || list.size() == 0) {
                    m2.e("MicroMsg.ExtControlProviderNearBy", "get lbsfriend list size:0", null);
                    extControlProviderNearBy.f94364t.countDown();
                } else {
                    if (extControlProviderNearBy.f94360p.size() > 10) {
                        m2.j("MicroMsg.ExtControlProviderNearBy", "get lbsfriend size > 10," + extControlProviderNearBy.f94360p.size(), null);
                        List list2 = extControlProviderNearBy.f94360p;
                        list2.subList(10, list2.size()).clear();
                    }
                    extControlProviderNearBy.f94365u = new CountDownLatch(extControlProviderNearBy.f94360p.size());
                    extControlProviderNearBy.f94364t.countDown();
                    extControlProviderNearBy.getClass();
                    ((w) ((a0) n0.c(a0.class))).getClass();
                    b1.da().a(extControlProviderNearBy);
                    if (extControlProviderNearBy.f94362r == null) {
                        extControlProviderNearBy.f94362r = new xu4.e(ExtControlProviderNearBy.f94358z);
                    }
                    Iterator it = extControlProviderNearBy.f94360p.iterator();
                    while (it.hasNext()) {
                        extControlProviderNearBy.o((pv3) it.next());
                    }
                    extControlProviderNearBy.f94365u.countDown();
                }
            } else {
                m2.e("MicroMsg.ExtControlProviderNearBy", "get lbsfriend failed: errCode = " + i17 + ", errType=" + i16, null);
                extControlProviderNearBy.f94364t.countDown();
            }
            ExtControlProviderNearBy.n(extControlProviderNearBy);
        }
    }
}
