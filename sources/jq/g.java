package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import java.util.LinkedList;
import wq4.yd;

/* loaded from: classes10.dex */
public final class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f281926a;

    public g(h hVar) {
        this.f281926a = hVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        yd ydVar = (yd) fVar.f66523d;
        h hVar = this.f281926a;
        m2.j(hVar.f281932d, "requestNext: " + i16 + ", " + i17, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.p pVar = hVar.f281931c;
        if (i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.d(ydVar);
            LinkedList linkedList = ydVar.f415114g;
            if (linkedList != null) {
                r4.f().c().I3(linkedList);
            }
            if (hVar.f281934f < hVar.f281929a.size()) {
                hVar.a();
            } else if (pVar != null) {
                pVar.invoke(Boolean.TRUE, Integer.valueOf(hVar.f281934f));
            }
        } else {
            if (pVar == null) {
                return null;
            }
            pVar.invoke(Boolean.FALSE, Integer.valueOf(hVar.f281933e));
        }
        return f0Var;
    }
}
