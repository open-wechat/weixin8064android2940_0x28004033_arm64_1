package qp;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u f338678d = new u();

    public u() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        mv0.g gVarB = lq.t.b(new r6(z7.a("/sdcard/temp/egg.xml")));
        if (gVarB != null) {
            mv0.g gVarK = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).K();
            gVarK.f307229e = gVarB.f307229e;
            LinkedList linkedList = gVarK.f307228d;
            linkedList.clear();
            Iterator it = gVarB.f307228d.iterator();
            while (it.hasNext()) {
                mv0.e eVar = (mv0.e) it.next();
                if (eVar.f307208n <= 13) {
                    linkedList.add(eVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
