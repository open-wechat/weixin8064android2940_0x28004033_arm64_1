package io0;

import do0.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import oh5.l;
import wq4.o34;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f271478a = new ConcurrentHashMap();

    public final List a() {
        Object obj;
        Object obj2;
        o34 o34Var;
        Collection collectionValues = this.f271478a.values();
        o.f(collectionValues, "<get-values>(...)");
        l lVar = new l(Boolean.TRUE, new ArrayList());
        Iterator it = collectionValues.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            obj = lVar.f319908e;
            obj2 = lVar.f319907d;
            if (!zHasNext) {
                break;
            }
            e eVar = (e) it.next();
            List list = (List) obj;
            boolean z16 = ((Boolean) obj2).booleanValue() && eVar.f271477c;
            if (eVar.f271477c && (o34Var = eVar.f271476b) != null) {
                list.add(o34Var);
            }
            lVar = new l(Boolean.valueOf(z16), list);
        }
        if (((Boolean) obj2).booleanValue()) {
            return (List) obj;
        }
        return null;
    }

    public final void b(String groupID, o34 o34Var, boolean z16, di5.l lVar) {
        o.g(groupID, "groupID");
        ConcurrentHashMap concurrentHashMap = this.f271478a;
        e eVar = (e) concurrentHashMap.get(groupID);
        if (eVar != null) {
            h uniqueHexKey = eVar.f271475a;
            o.g(uniqueHexKey, "uniqueHexKey");
            e eVar2 = new e(uniqueHexKey, o34Var, z16);
            concurrentHashMap.put(groupID, eVar2);
            if (lVar != null) {
                lVar.invoke(eVar2.f271475a);
            }
        }
    }
}
