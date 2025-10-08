package wj5;

import java.util.Collection;
import ph5.n0;
import ti5.e2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f392518a = new f();

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        if (r7.m(r6, r5, null, true).c() == r0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(ti5.m r5, ti5.m r6, boolean r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.f.a(ti5.m, ti5.m, boolean, boolean):boolean");
    }

    public final boolean b(e2 a16, e2 b16, boolean z16, di5.p equivalentCallables) {
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        kotlin.jvm.internal.o.g(equivalentCallables, "equivalentCallables");
        if (kotlin.jvm.internal.o.b(a16, b16)) {
            return true;
        }
        return !kotlin.jvm.internal.o.b(a16.e(), b16.e()) && c(a16, b16, equivalentCallables, z16) && a16.getIndex() == b16.getIndex();
    }

    public final boolean c(ti5.m mVar, ti5.m mVar2, di5.p pVar, boolean z16) {
        ti5.m mVarE = mVar.e();
        ti5.m mVarE2 = mVar2.e();
        return ((mVarE instanceof ti5.d) || (mVarE2 instanceof ti5.d)) ? ((Boolean) pVar.invoke(mVarE, mVarE2)).booleanValue() : a(mVarE, mVarE2, z16, true);
    }

    public final x1 d(ti5.b bVar) {
        while (bVar instanceof ti5.d) {
            ti5.d dVar = (ti5.d) bVar;
            if (dVar.j() != ti5.c.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionI = dVar.i();
            kotlin.jvm.internal.o.f(collectionI, "getOverriddenDescriptors(...)");
            bVar = (ti5.d) n0.y0(collectionI);
            if (bVar == null) {
                return null;
            }
        }
        return bVar.getSource();
    }
}
