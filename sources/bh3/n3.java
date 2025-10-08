package bh3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class n3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f16060d;

    public n3(d4 d4Var) {
        this.f16060d = d4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d4 d4Var = this.f16060d;
        ReadMailUI readMailUI = d4Var.f15971d;
        readMailUI.f145726w.setMailId(readMailUI.f145713g.f423394a);
        ReadMailUI readMailUI2 = d4Var.f15971d;
        xg3.b0 b0Var = readMailUI2.f145713g;
        if (b0Var != null) {
            readMailUI2.f145722s.setText(b0Var.f423396c);
            readMailUI2.f145723t.setText(readMailUI2.f145713g.f423395b);
            readMailUI2.f145724u.setEnabled(true);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = readMailUI2.f145713g.f423397d.iterator();
            while (it.hasNext()) {
                Bundle bundle = (Bundle) it.next();
                xg3.u uVar = new xg3.u();
                uVar.f423518e = bundle.getString(oa.b.ITEM_NAME, "");
                uVar.f423519f = bundle.getString("item_addr", "");
                arrayList.add(uVar);
            }
            readMailUI2.f145717n.c(arrayList, true);
            Iterator it5 = readMailUI2.f145713g.f423398e.iterator();
            while (it5.hasNext()) {
                Bundle bundle2 = (Bundle) it5.next();
                xg3.u uVar2 = new xg3.u();
                uVar2.f423518e = bundle2.getString(oa.b.ITEM_NAME, "");
                uVar2.f423519f = bundle2.getString("item_addr", "");
                arrayList2.add(uVar2);
            }
            readMailUI2.f145719p.c(arrayList2, true);
            Iterator it6 = readMailUI2.f145713g.f423399f.iterator();
            while (it6.hasNext()) {
                Bundle bundle3 = (Bundle) it6.next();
                xg3.u uVar3 = new xg3.u();
                uVar3.f423518e = bundle3.getString(oa.b.ITEM_NAME, "");
                uVar3.f423519f = bundle3.getString("item_addr", "");
                arrayList3.add(uVar3);
            }
            if (arrayList3.isEmpty()) {
                readMailUI2.f145718o.setVisibility(8);
            } else {
                readMailUI2.f145718o.c(arrayList3, true);
            }
        }
        readMailUI2.f145715i.setVisibility(0);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(readMailUI2.f145713g.f423394a), wg3.h.class, new g4(readMailUI2));
    }
}
