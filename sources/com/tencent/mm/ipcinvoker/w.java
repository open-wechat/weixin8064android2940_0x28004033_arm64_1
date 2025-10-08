package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
class w implements j {
    private w() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        List list;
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
        v vVar = new v(this, string);
        bVar.getClass();
        if (string2 == null || string2.length() == 0 || (list = (List) ((ConcurrentHashMap) bVar.f391270a).get(string2)) == null) {
            return;
        }
        synchronized (list) {
            list.remove(vVar);
        }
        if (list.isEmpty()) {
            ((ConcurrentHashMap) bVar.f391270a).remove(string2);
        }
    }
}
