package o2;

import j1.d5;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class a2 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d5 f315961a;

    public a2(d5 d5Var) {
        this.f315961a = d5Var;
    }

    @Override // j1.z1
    public void dispose() {
        p0 p0VarA = ((i2) this.f315961a.getValue()).a();
        q2.w wVar = p0VarA.f316028a;
        wVar.f332492q = true;
        LinkedHashMap linkedHashMap = (LinkedHashMap) p0VarA.f316032e;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            j1.f1 f1Var = ((j0) it.next()).f315996c;
            if (f1Var != null) {
                f1Var.dispose();
            }
        }
        wVar.E();
        wVar.f332492q = false;
        linkedHashMap.clear();
        ((LinkedHashMap) p0VarA.f316033f).clear();
        p0VarA.f316038k = 0;
        p0VarA.f316037j = 0;
        ((LinkedHashMap) p0VarA.f316035h).clear();
        p0VarA.b();
    }
}
