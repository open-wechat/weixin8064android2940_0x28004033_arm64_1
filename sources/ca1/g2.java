package ca1;

import com.tencent.mm.modelbase.c3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.a43;
import wq4.cg3;
import wq4.dg3;
import wq4.tr5;
import wq4.z33;

/* loaded from: classes4.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f21149e;

    public g2(j2 j2Var, int i16) {
        this.f21149e = j2Var;
        this.f21148d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        j2 j2Var = this.f21149e;
        if (j2Var.f21173f.get() > this.f21148d) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = ((ConcurrentHashMap) j2Var.f21171d).values().iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            e2 e2Var = (e2) it.next();
            if (e2Var.b()) {
                tr5 tr5Var = new tr5();
                tr5Var.f410995e = e2Var.f21135b;
                tr5Var.f410994d = e2Var.f21134a;
                if (e2Var.f21138e == 1) {
                    linkedList2.add(tr5Var);
                } else {
                    linkedList.add(tr5Var);
                }
            }
        }
        j2Var.getClass();
        boolean z17 = false;
        if (!linkedList.isEmpty()) {
            linkedList.size();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 2954;
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getupdatablemsginfo";
            cg3 cg3Var = new cg3();
            cg3Var.f396383d = linkedList;
            lVar.f66574a = cg3Var;
            lVar.f66575b = new dg3();
            c3.d(lVar.a(), new h2(j2Var, linkedList, linkedList2), false);
            z16 = false;
        }
        if (linkedList2.isEmpty()) {
            z17 = z16;
        } else {
            linkedList2.size();
            com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
            lVar2.f66577d = 17438;
            lVar2.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getchattoolmsginfo";
            z33 z33Var = new z33();
            z33Var.f415719d = linkedList2;
            lVar2.f66574a = z33Var;
            lVar2.f66575b = new a43();
            c3.d(lVar2.a(), new i2(j2Var, linkedList, linkedList2), false);
        }
        if (z17) {
            j2Var.h();
        }
    }
}
