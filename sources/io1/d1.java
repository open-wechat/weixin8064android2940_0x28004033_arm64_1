package io1;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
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
public final class d1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f271506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f271507e;

    public d1(g1 g1Var, HashMap map) {
        this.f271506d = g1Var;
        this.f271507e = map;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        m2.j("MicroMsg.ReportStorageDetailedTask", "getCollectFsFutureTask fsName = video", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        q2 q2VarB = ((r5) a3.f199467a.a()).b("video");
        Iterable iterableO = q2VarB != null ? e8.o(q2VarB, "", false, null) : null;
        long j16 = 0;
        if (iterableO != null) {
            j65.b bVar = (j65.b) iterableO;
            Iterator it = bVar.iterator();
            while (true) {
                j65.c cVar = (j65.c) it;
                if (!cVar.hasNext()) {
                    break;
                }
                j16 += ((x1) cVar.next()).f199920d;
                Iterator it5 = bVar.iterator();
                while (true) {
                    j65.c cVar2 = (j65.c) it5;
                    if (cVar2.hasNext()) {
                        x1 x1Var = (x1) cVar2.next();
                        j16 += x1Var.f199920d;
                        String name = x1Var.f199918b;
                        kotlin.jvm.internal.o.f(name, "name");
                        boolean zL = wk5.i0.l(name, ".mp4", false);
                        HashMap map = this.f271507e;
                        g1 g1Var = this.f271506d;
                        long j17 = jCurrentTimeMillis;
                        long j18 = x1Var.f199920d;
                        if (zL) {
                            g1Var.a(map, "video_video", j18);
                        } else if (wk5.i0.l(name, ResourcesUtils.JPG, false)) {
                            g1Var.a(map, "video_thumb", j18);
                        } else {
                            g1Var.a(map, "video_unknown", j18);
                        }
                        jCurrentTimeMillis = j17;
                    }
                }
            }
        }
        m2.j("MicroMsg.ReportStorageDetailedTask", "getCollectFsFutureTask fsName = video, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return Long.valueOf(j16);
    }
}
