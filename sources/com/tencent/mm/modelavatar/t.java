package com.tencent.mm.modelavatar;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class t implements rt.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f66434d;

    public t(y yVar) {
        this.f66434d = yVar;
    }

    @Override // rt.e0
    public void U(String str) {
        ((ArrayList) this.f66434d.f66470b).size();
        ((ArrayList) this.f66434d.f66470b).size();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f66434d.f66470b) {
            Iterator it = ((ArrayList) this.f66434d.f66470b).iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference != null) {
                    rt.e0 e0Var = (rt.e0) weakReference.get();
                    if (e0Var != null) {
                        arrayList.add(e0Var);
                    } else {
                        it.remove();
                    }
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((rt.e0) it5.next()).U(str);
        }
    }
}
