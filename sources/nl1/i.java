package nl1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ol1.v;
import ol1.x;
import ph5.d0;
import wq4.gp;

/* loaded from: classes7.dex */
public final class i implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f312661d;

    public i(l lVar) {
        this.f312661d = lVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what != 1) {
            return false;
        }
        Object obj = msg.obj;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.protocal.protobuf.BypSyncItem>");
        LinkedList<gp> linkedList = (LinkedList) obj;
        StringBuilder sb6 = new StringBuilder("[WHAT_DISPATCH_SYNC_RESULT] list=");
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((gp) it.next()).f400130d));
        }
        sb6.append(arrayList);
        m2.j("Byp.BypSyncCore", sb6.toString(), null);
        HashMap map = new HashMap();
        for (gp gpVar : linkedList) {
            LinkedList linkedList2 = (LinkedList) map.get(Integer.valueOf(gpVar.f400130d));
            if (linkedList2 == null) {
                linkedList2 = new LinkedList();
                map.put(Integer.valueOf(gpVar.f400130d), linkedList2);
            }
            linkedList2.add(gpVar);
        }
        for (Map.Entry entry : map.entrySet()) {
            v vVar = (v) this.f312661d.f312670a.get(entry.getKey());
            if (vVar != null) {
                ((ol1.c) vVar).Ig((LinkedList) entry.getValue(), msg.arg1 == 1);
            }
            zq.g.c(x.class, entry.getKey(), new h(entry, msg));
        }
        return true;
    }
}
