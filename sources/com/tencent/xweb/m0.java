package com.tencent.xweb;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public class m0 extends i0 {
    @Override // com.tencent.xweb.i0
    public void a(e0 e0Var, Executor executor, Runnable runnable) {
        List listUnmodifiableList = Collections.unmodifiableList(e0Var.f204244a);
        List listUnmodifiableList2 = Collections.unmodifiableList(e0Var.f204245b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < listUnmodifiableList.size(); i16++) {
            if (((d0) listUnmodifiableList.get(i16)).f204226a.equals("http")) {
                arrayList.add(new r5.c("http", ((d0) listUnmodifiableList.get(i16)).f204227b));
            }
            if (((d0) listUnmodifiableList.get(i16)).f204226a.equals("https")) {
                arrayList.add(new r5.c("https", ((d0) listUnmodifiableList.get(i16)).f204227b));
            }
            if (((d0) listUnmodifiableList.get(i16)).f204226a.equals("*")) {
                arrayList.add(new r5.c("*", ((d0) listUnmodifiableList.get(i16)).f204227b));
            }
        }
        for (int i17 = 0; i17 < listUnmodifiableList2.size(); i17++) {
            arrayList2.add((String) listUnmodifiableList2.get(i17));
        }
        if (!r5.n.a("PROXY_OVERRIDE")) {
            throw new UnsupportedOperationException("Proxy override not supported");
        }
        s5.v vVar = (s5.v) r5.d.f342041a;
        s5.d dVar = s5.e0.f351880d;
        s5.d dVar2 = s5.e0.f351882f;
        List listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, listUnmodifiableList3.size(), 2);
        for (int i18 = 0; i18 < listUnmodifiableList3.size(); i18++) {
            strArr[i18][0] = ((r5.c) listUnmodifiableList3.get(i18)).f342039a;
            strArr[i18][1] = ((r5.c) listUnmodifiableList3.get(i18)).f342040b;
        }
        String[] strArr2 = (String[]) Collections.unmodifiableList(arrayList2).toArray(new String[0]);
        if (dVar.b()) {
            if (vVar.f351895a == null) {
                vVar.f351895a = s5.g0.f351885a.getProxyController();
            }
            vVar.f351895a.setProxyOverride(strArr, strArr2, runnable, executor);
        } else {
            if (!dVar.b() || !dVar2.b()) {
                throw s5.e0.a();
            }
            if (vVar.f351895a == null) {
                vVar.f351895a = s5.g0.f351885a.getProxyController();
            }
            vVar.f351895a.setProxyOverride(strArr, strArr2, runnable, executor, false);
        }
    }
}
