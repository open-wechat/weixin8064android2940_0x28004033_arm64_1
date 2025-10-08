package uj5;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class r {

    /* renamed from: a */
    public final Iterator f373510a;

    /* renamed from: b */
    public Map.Entry f373511b;

    /* renamed from: c */
    public final boolean f373512c;

    public r(s sVar, boolean z16, o oVar) {
        n nVar = sVar.f373513d;
        boolean z17 = nVar.f373496c;
        w0 w0Var = nVar.f373494a;
        Iterator a0Var = z17 ? new a0(((v0) w0Var.entrySet()).iterator()) : ((v0) w0Var.entrySet()).iterator();
        this.f373510a = a0Var;
        if (a0Var.hasNext()) {
            this.f373511b = (Map.Entry) a0Var.next();
        }
        this.f373512c = z16;
    }

    public void a(int i16, j jVar) {
        while (true) {
            Map.Entry entry = this.f373511b;
            if (entry == null || ((t) entry.getKey()).f373516d >= i16) {
                return;
            }
            t tVar = (t) this.f373511b.getKey();
            int iC = 0;
            if (this.f373512c && tVar.f373517e.f373460d == h1.MESSAGE && !tVar.f373518f) {
                h0 h0Var = (h0) this.f373511b.getValue();
                jVar.x(1, 3);
                jVar.x(2, 0);
                jVar.v(tVar.f373516d);
                jVar.o(3, h0Var);
                jVar.x(1, 4);
            } else {
                Object value = this.f373511b.getValue();
                n nVar = n.f373493d;
                g1 g1Var = tVar.f373517e;
                int i17 = tVar.f373516d;
                if (tVar.f373518f) {
                    List list = (List) value;
                    if (tVar.f373519g) {
                        jVar.x(i17, 2);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            iC += n.c(g1Var, it.next());
                        }
                        jVar.v(iC);
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            n.m(jVar, g1Var, it5.next());
                        }
                    } else {
                        Iterator it6 = list.iterator();
                        while (it6.hasNext()) {
                            n.l(jVar, g1Var, i17, it6.next());
                        }
                    }
                } else {
                    n.l(jVar, g1Var, i17, value);
                }
            }
            Iterator it7 = this.f373510a;
            if (it7.hasNext()) {
                this.f373511b = (Map.Entry) it7.next();
            } else {
                this.f373511b = null;
            }
        }
    }
}
