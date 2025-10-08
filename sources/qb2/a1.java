package qb2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.ij1;
import wq4.jo1;
import wq4.lj1;

/* loaded from: classes3.dex */
public final class a1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f334146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f334147b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e4 f334148c;

    public a1(di5.p pVar, int i16, e4 e4Var) {
        this.f334146a = pVar;
        this.f334147b = i16;
        this.f334148c = e4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (list = ((lj1) fVar.f66523d).getList(1)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LinkedList<jo1> list2 = ((ij1) it.next()).getList(4);
                if (list2 != null) {
                    for (jo1 jo1Var : list2) {
                        z52.f fVar2 = z52.h.J1;
                        kotlin.jvm.internal.o.d(jo1Var);
                        z52.h hVarB = fVar2.b(jo1Var);
                        hVarB.field_flag |= 2;
                        ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().O0(hVarB);
                        com.tencent.mm.sdk.platformtools.m2.j(this.f334148c.f334293d, "dumpRemoteGift " + rb2.r.f344038y.a(jo1Var), null);
                        w6.f335063a.a(hVarB);
                    }
                }
            }
        }
        di5.p pVar = this.f334146a;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(Boolean.TRUE, Integer.valueOf(this.f334147b));
        return oh5.f0.f319900a;
    }
}
