package a63;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.pe;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p53.j1;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: d */
    public final WeakReference f1447d;

    public n(m mVar) {
        this.f1447d = null;
        nh5.a.d(null, mVar);
        this.f1447d = new WeakReference(mVar);
        j1 j1Var = (j1) n0.c(j1.class);
        String strA = a();
        k kVar = new k(this);
        HashMap map = (HashMap) ((e) j1Var).f1418d;
        if (!map.containsKey(strA)) {
            map.put(strA, new LinkedList());
        }
        List list = (List) map.get(strA);
        m2.j("MicroMsg.SysMsgTemplateImp", "hy: adding template listener: %s list=%s", strA, list);
        if (list == null || list.contains(kVar)) {
            return;
        }
        ((LinkedList) map.get(strA)).add(kVar);
    }

    public abstract String a();

    public abstract CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2);

    public void c() {
        j1 j1Var = (j1) n0.c(j1.class);
        String strA = a();
        e eVar = (e) j1Var;
        eVar.getClass();
        m2.j("MicroMsg.SysMsgTemplateImp", "hy: removing template listener: %s", strA);
        HashMap map = (HashMap) eVar.f1418d;
        if (!map.containsKey(strA)) {
            m2.s("MicroMsg.SysMsgTemplateImp", "[removeTemplateListener] mHandleListener is not contains this linkName:%s", strA);
        }
        LinkedList linkedList = (LinkedList) map.get(strA);
        if (linkedList == null) {
            m2.e("MicroMsg.SysMsgTemplateImp", "list is null!", null);
            return;
        }
        m2.j("MicroMsg.SysMsgTemplateImp", "[removeTemplateListener] linkName(%s) list size:%s", strA, Integer.valueOf(linkedList.size()));
        if (linkedList.size() > 0) {
            linkedList.removeLast();
        }
    }

    public void d(long j16, LinkedList linkedList, int i16) {
        WeakReference weakReference = this.f1447d;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        pe peVar = (pe) ((m) weakReference.get());
        peVar.getClass();
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        peVar.k0(j16, linkedList, i16);
    }
}
