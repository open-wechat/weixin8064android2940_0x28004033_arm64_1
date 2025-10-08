package b35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class j implements es2.x {

    /* renamed from: d */
    public final di5.l f11750d;

    /* renamed from: e */
    public final /* synthetic */ r f11751e;

    public j(r rVar, di5.l handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f11751e = rVar;
        this.f11750d = handler;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        List list;
        List list2;
        StringBuilder sb6 = new StringBuilder("onFTSSearchEnd ");
        sb6.append((uVar == null || (list2 = uVar.f233130e) == null) ? null : Integer.valueOf(list2.size()));
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", sb6.toString(), null);
        if (uVar != null) {
            r rVar = this.f11751e;
            if ((kotlin.jvm.internal.o.b(rVar.f11804h, uVar.f233127b) || kotlin.jvm.internal.o.b(rVar.f11805i, uVar.f233127b)) && uVar.f233128c == 0 && (list = uVar.f233130e) != null) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fs2.w) it.next()).f233145e);
                }
                this.f11750d.invoke(arrayList);
            }
        }
    }
}
