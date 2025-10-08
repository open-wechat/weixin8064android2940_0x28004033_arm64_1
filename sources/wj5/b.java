package wj5;

import ik5.p0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kk5.o0;
import ti5.d2;

/* loaded from: classes14.dex */
public abstract class b extends d0 {
    public static final void a(ti5.g gVar, LinkedHashSet linkedHashSet, dk5.s sVar, boolean z16) {
        boolean z17;
        for (ti5.m mVar : dk5.v.a(sVar, dk5.i.f212238o, null, 2, null)) {
            if (mVar instanceof ti5.g) {
                ti5.g gVarS0 = (ti5.g) mVar;
                if (gVarS0.k0()) {
                    sj5.g name = gVarS0.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    ti5.j jVarA = sVar.a(name, bj5.d.f16554g);
                    gVarS0 = jVarA instanceof ti5.g ? (ti5.g) jVarA : jVarA instanceof d2 ? ((p0) ((d2) jVarA)).s0() : null;
                }
                if (gVarS0 == null) {
                    continue;
                } else {
                    if (gVar == null) {
                        i.a(27);
                        throw null;
                    }
                    int i16 = i.f392520a;
                    Iterator it = gVarS0.g().a().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (i.q((o0) it.next(), gVar.a())) {
                                z17 = true;
                                break;
                            }
                        } else {
                            z17 = false;
                            break;
                        }
                    }
                    if (z17) {
                        linkedHashSet.add(gVarS0);
                    }
                    if (z16) {
                        dk5.s sVarA = gVarS0.A();
                        kotlin.jvm.internal.o.f(sVarA, "getUnsubstitutedInnerClassesScope(...)");
                        a(gVar, linkedHashSet, sVarA, z16);
                    }
                }
            }
        }
    }
}
