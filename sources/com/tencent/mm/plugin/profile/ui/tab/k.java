package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.t5;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f145255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f145256e;

    public k(d dVar, ArrayList arrayList) {
        this.f145255d = dVar;
        this.f145256e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList messages = this.f145256e;
        kotlin.jvm.internal.o.f(messages, "$messages");
        hg3.o oVar = (hg3.o) this.f145255d;
        oVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = messages.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            BizProfileDataFetcher bizProfileDataFetcher = oVar.f261492a;
            if (!zHasNext) {
                zc1.k0.b(new hg3.n(bizProfileDataFetcher, arrayList));
                return;
            } else {
                t5 t5Var = (t5) it.next();
                arrayList.add(new hg3.h(t5Var.f410501d, bizProfileDataFetcher.a(t5Var.f410502e.f411335d)));
            }
        }
    }
}
