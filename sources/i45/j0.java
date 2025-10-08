package i45;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class j0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f266911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f266912e;

    public j0(s0 s0Var, di5.l handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f266912e = s0Var;
        this.f266911d = handler;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        List list;
        StringBuilder sb6 = new StringBuilder("onFTSSearchEnd ");
        sb6.append((uVar == null || (list = uVar.f233130e) == null) ? null : Integer.valueOf(list.size()));
        m2.j("MicroMsg.SelectContactCreateChatroomStrictDupUIC", sb6.toString(), null);
        if (uVar != null && kotlin.jvm.internal.o.b(this.f266912e.f266942g, uVar.f233127b) && uVar.f233128c == 0) {
            List resultList = uVar.f233130e;
            kotlin.jvm.internal.o.f(resultList, "resultList");
            ArrayList arrayList = new ArrayList(ph5.d0.q(resultList, 10));
            Iterator it = resultList.iterator();
            while (it.hasNext()) {
                arrayList.add(((fs2.w) it.next()).f233145e);
            }
            this.f266911d.invoke(arrayList);
        }
    }
}
