package v0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class r3 implements x {

    /* renamed from: a, reason: collision with root package name */
    public final List f377601a;

    public r3(v vVar, float f16, float f17) {
        ji5.k kVarL = ji5.p.l(0, vVar.b());
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(new m0(f16, f17, vVar.a(((ph5.x0) it).b())));
        }
        this.f377601a = arrayList;
    }

    @Override // v0.x
    public k0 get(int i16) {
        return (m0) ((ArrayList) this.f377601a).get(i16);
    }
}
