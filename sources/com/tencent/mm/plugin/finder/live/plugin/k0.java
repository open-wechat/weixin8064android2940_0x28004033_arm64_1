package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.d62;
import wq4.h52;

/* loaded from: classes3.dex */
public final class k0 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ n0 f107117b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var, Class cls) {
        super(cls);
        this.f107117b = n0Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        h52 result = (h52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        if (result.getList(0).size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "startPolling poll no ad video", null);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = ((zd2.w) this.f107117b.P0(zd2.w.class)).f444279g;
        LinkedList<d62> list = result.getList(0);
        kotlin.jvm.internal.o.f(list, "getAd_infos(...)");
        for (d62 d62Var : list) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "startPolling onPollingSuccess live_ad_id:" + d62Var.getString(0) + " startTime:" + d62Var.getLong(1) + " duration:" + d62Var.getLong(2), null);
            Iterator it = copyOnWriteArrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                zd2.j jVar = (zd2.j) it.next();
                if (kotlin.jvm.internal.o.b(jVar.f443847b.getString(0), d62Var.getString(0)) && jVar.f443847b.getLong(1) == d62Var.getLong(1)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 == -1) {
                copyOnWriteArrayList.add(new zd2.j(zd2.l.f443890d, d62Var));
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "startPolling add live_ad_id:" + d62Var.getString(0) + " startTime:" + d62Var.getLong(1) + " size:" + copyOnWriteArrayList.size(), null);
            }
        }
    }
}
