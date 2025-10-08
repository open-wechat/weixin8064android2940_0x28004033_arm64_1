package jq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gg0;
import wq4.pb3;
import yy0.j1;

/* loaded from: classes4.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f281915a;

    public c(d dVar) {
        this.f281915a = dVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList linkedList;
        LinkedList linkedList2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        d dVar = this.f281915a;
        dVar.getClass();
        m2.j("MicroMsg.EmojiDesignerTask", "getNext: " + i16 + ", " + i17, null);
        pb3 pb3Var = (pb3) fVar.f66523d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        LinkedList linkedList3 = dVar.f281920d;
        if (i16 == 0 && i17 == 0) {
            if (pb3Var != null && (linkedList2 = pb3Var.f407263i) != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    linkedList3.add(((gg0) it.next()).f399871d);
                }
            }
            d.a(dVar);
        } else if (i16 == 4 && i17 == 2) {
            if (pb3Var != null && (linkedList = pb3Var.f407263i) != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    linkedList3.add(((gg0) it5.next()).f399871d);
                }
            }
            byte[] bArrD = j1.d(pb3Var != null ? pb3Var.f407264m : null);
            dVar.f281919c = bArrD;
            if (bArrD == null) {
                d.a(dVar);
            } else {
                dVar.b();
            }
        } else {
            di5.l lVar = dVar.f281918b;
            if (lVar == null) {
                return null;
            }
            lVar.invoke(Boolean.FALSE);
        }
        return f0Var;
    }
}
