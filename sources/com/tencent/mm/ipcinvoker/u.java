package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
class u implements j {
    private u() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("Token");
        String string2 = bundle.getString("Event");
        if (we0.b.f391269b == null) {
            synchronized (we0.b.class) {
                if (we0.b.f391269b == null) {
                    we0.b.f391269b = new we0.b();
                }
            }
        }
        we0.b bVar = we0.b.f391269b;
        t tVar = new t(this, string, rVar);
        bVar.getClass();
        if (string2 == null || string2.length() == 0) {
            return;
        }
        List linkedList = (List) ((ConcurrentHashMap) bVar.f391270a).get(string2);
        if (linkedList == null) {
            linkedList = new LinkedList();
            ((ConcurrentHashMap) bVar.f391270a).put(string2, linkedList);
        }
        if (linkedList.contains(tVar)) {
            return;
        }
        synchronized (linkedList) {
            linkedList.add(tVar);
        }
    }
}
