package as2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yr2.c f8941e;

    public h1(l1 l1Var, yr2.c cVar) {
        this.f8940d = l1Var;
        this.f8941e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        c2 adapter;
        l1 l1Var = this.f8940d;
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(l1Var.b())) {
            m2.j("ForceNotify.MsgWindow", "updateMsgItem no permission, return", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("updateMsgItem called, id=");
        yr2.c cVar = this.f8941e;
        sb6.append(cVar.f438946d);
        m2.j("ForceNotify.MsgWindow", sb6.toString(), null);
        ArrayList arrayList = l1Var.f8960q;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            str = cVar.f438946d;
            if (!zHasNext) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((yr2.c) it.next()).f438946d, str)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 == -1) {
            m2.j("ForceNotify.MsgWindow", "updateMsgItem item id=" + str + " doesn't exist, skip update", null);
            return;
        }
        if (i16 < arrayList.size()) {
            arrayList.set(i16, cVar);
            RecyclerView recyclerView = l1Var.f8957n;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemChanged(i16);
            }
            cVar.p();
        }
        m2.j("ForceNotify.MsgWindow", "updateMsgItem item id=" + str + " exists, update it", null);
    }
}
