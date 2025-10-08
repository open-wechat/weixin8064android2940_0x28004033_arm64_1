package lp3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.oi6;

/* loaded from: classes3.dex */
public abstract class j0 {
    public static final List a(List authItems) {
        kotlin.jvm.internal.o.g(authItems, "authItems");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = authItems.iterator();
        while (it.hasNext()) {
            oi6 oi6Var = (oi6) it.next();
            String str = oi6Var.f406590e;
            if ((str == null || str.length() == 0) || hashSet.contains(oi6Var.f406590e)) {
                m2.s("MicroMsg.SettingsAuthUtils", "filterAuthScopeList scope_desc exist and ignore: " + oi6Var.f406589d + ", " + oi6Var.f406590e, null);
            } else {
                hashSet.add(oi6Var.f406590e);
                arrayList.add(oi6Var);
            }
        }
        m2.j("MicroMsg.SettingsAuthUtils", "filterAuthScopeList final size: " + arrayList.size() + ", origin size: " + authItems.size(), null);
        return arrayList;
    }
}
