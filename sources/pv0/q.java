package pv0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import r53.i3;
import rg0.j1;
import wq4.j50;
import wq4.nr;
import wq4.t4;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f331087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f331088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, di5.l lVar) {
        super(1);
        this.f331087d = rVar;
        this.f331088e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.UploadCardImgCgi", "cgi request finished", null);
        di5.l lVar = this.f331088e;
        if (fVar != null) {
            int i16 = fVar.f66520a;
            int i17 = fVar.f66521b;
            p pVar = new p(lVar, fVar);
            r rVar = this.f331087d;
            rVar.getClass();
            if (i16 == 0 && i17 == 0) {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(rVar.f331089a, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                    j50 j50Var = new j50();
                    LinkedList linkedList = rVar.f331090b;
                    if (!linkedList.isEmpty()) {
                        LinkedList linkedList2 = new LinkedList();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            nr nrVar = (nr) it.next();
                            t4 t4Var = new t4();
                            t4Var.f410450d = nrVar.getString(0);
                            t4Var.f410451e = nrVar.getString(1);
                            linkedList2.add(t4Var);
                        }
                        if (j50Var.f402101d == null) {
                            j50Var.f402101d = new LinkedList();
                        }
                        j50Var.f402101d.addAll(linkedList2);
                        d3VarN.R2(j50Var);
                        ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarN);
                    } else if (rVar.f331091c == 0) {
                        d3VarN.R2(null);
                        ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarN);
                    }
                }
                pVar.invoke();
            } else {
                m2.e("MicroMsg.UploadCardImgCgi", "upload card img error", null);
                pVar.invoke();
            }
        } else {
            lVar.invoke(fVar);
        }
        return f0.f319900a;
    }
}
