package com.tencent.mm.console;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final /* synthetic */ class o0$$d implements d5 {
    @Override // com.tencent.mm.console.d5
    public final void a(Intent intent) {
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        ArrayList arrayList = new ArrayList();
        vh.d dVar = vh.d.BUFFER;
        arrayList.add(new vh.e(dVar, 0, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 1, "1234", 12356890L, 123L, 11234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 2, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 3, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 4, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 5, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 6, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        arrayList.add(new vh.e(dVar, 7, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1)));
        new u15.l().e(arrayList);
        vh.e eVar = new vh.e(dVar, 8, "1234", 12356890L, 123L, 1234L, 1234L, wh.f.a(0), 0L, wh.b.b("activityInfo"), new AtomicInteger(1));
        vh.h.f381634e.d(eVar);
        arrayList.add(eVar);
        new u15.l().e(arrayList);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final u15.i iVar = u15.i.f368973d;
        Objects.requireNonNull(iVar);
        ((rd5.t0) u0Var).p(new Runnable() { // from class: com.tencent.mm.feature.performance.w1$$d
            @Override // java.lang.Runnable
            public final void run() {
                u15.i iVar2 = iVar;
                iVar2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixMemoryHookResultHelper", "test case", null);
                if (iVar2.e(false)) {
                    ah0.v.V(u15.g.f368971d);
                }
            }
        });
    }
}
