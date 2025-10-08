package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.x1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class c1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f271500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f271501e;

    public c1(g1 g1Var, HashMap map) {
        this.f271500d = g1Var;
        this.f271501e = map;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        m2.j("MicroMsg.ReportStorageDetailedTask", "getCollectFsFutureTask fsName = image2", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        q2 q2VarB = ((r5) a3.f199467a.a()).b("image2");
        Iterable iterableO = q2VarB != null ? e8.o(q2VarB, "", false, null) : null;
        long j16 = 0;
        if (iterableO != null) {
            Iterator it = ((j65.b) iterableO).iterator();
            while (true) {
                j65.c cVar = (j65.c) it;
                if (!cVar.hasNext()) {
                    break;
                }
                x1 x1Var = (x1) cVar.next();
                j16 += x1Var.f199920d;
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                boolean zW = wk5.i0.w(name, "th_", false);
                HashMap map = this.f271501e;
                g1 g1Var = this.f271500d;
                long j17 = x1Var.f199920d;
                if (!zW) {
                    g1Var.a(map, "image2_not_thumb", j17);
                } else if (wk5.i0.l(name, "hd", false)) {
                    g1Var.a(map, "image2_thumb_hd", j17);
                } else {
                    g1Var.a(map, "image2_thumb", j17);
                }
            }
        }
        m2.j("MicroMsg.ReportStorageDetailedTask", "getCollectFsFutureTask fsName = image2, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return Long.valueOf(j16);
    }
}
