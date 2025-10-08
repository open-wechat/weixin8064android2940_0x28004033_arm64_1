package qb2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class d9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f334267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f334268e;

    public d9(List list, p9 p9Var) {
        this.f334267d = list;
        this.f334268e = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f334267d;
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("notifyCmdIds ");
        p9 p9Var = this.f334268e;
        sb6.append(p9Var.d(list));
        sb6.append(' ');
        sb6.append(p9Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (!((LinkedList) p9Var.f334790e).contains(Integer.valueOf(iIntValue))) {
                ((LinkedList) p9Var.f334790e).add(Integer.valueOf(iIntValue));
            }
            p9Var.g(iIntValue, false, true);
        }
        p9.b(p9Var);
    }
}
