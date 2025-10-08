package s72;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f353172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f353173e;

    public n6(List list, x6 x6Var) {
        this.f353172d = list;
        this.f353173e = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f353172d;
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("notifyCmdIds ");
        x6 x6Var = this.f353173e;
        sb6.append(x6Var.e(list));
        sb6.append(' ');
        sb6.append(x6Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", sb6.toString(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (!((LinkedList) x6Var.f353484e).contains(Integer.valueOf(iIntValue))) {
                ((LinkedList) x6Var.f353484e).add(Integer.valueOf(iIntValue));
            }
            x6Var.f(iIntValue, false, true);
        }
        x6.b(x6Var);
    }
}
