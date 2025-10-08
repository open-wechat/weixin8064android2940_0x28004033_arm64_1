package com.tencent.mm.plugin.appbrand.appcache.predownload;

import h21.l4;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class g1 implements l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f71448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f71449b;

    public g1(List list, di5.a aVar) {
        this.f71448a = list;
        this.f71449b = aVar;
    }

    @Override // h21.k4
    public void a() {
        k1 k1Var = k1.f71462a;
        Iterator it = this.f71448a.iterator();
        while (it.hasNext()) {
            Set setF = k1.f71464c.f((String) it.next());
            if (setF == null) {
                setF = ph5.r0.f327433d;
            }
            Iterator it5 = setF.iterator();
            while (it5.hasNext()) {
                ((di5.a) it5.next()).invoke();
            }
        }
        this.f71449b.invoke();
    }
}
