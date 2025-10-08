package ru1;

import gf5.f7;
import java.util.Iterator;
import wq4.af0;
import wq4.gg0;
import wq4.ur4;

/* loaded from: classes10.dex */
public abstract class j {
    public static final gg0 a(f7 item) {
        kotlin.jvm.internal.o.g(item, "item");
        gg0 gg0Var = new gg0();
        gg0Var.f399885u = "";
        gg0Var.f399875h = "";
        gg0Var.f399886v = "";
        gg0Var.f399887w = "";
        gg0Var.f399871d = item.f239852d;
        gg0Var.f399872e = item.f239853e;
        gg0Var.f399873f = item.f239854f;
        gg0Var.f399874g = item.f239855g;
        gg0Var.f399877m = item.f239856h;
        gg0Var.f399878n = item.f239857i;
        gg0Var.f399879o = item.f239858m;
        gg0Var.f399880p = item.f239859n;
        gg0Var.f399881q = item.f239860o;
        gg0Var.f399882r = item.f239861p;
        gg0Var.f399883s = item.f239862q;
        gg0Var.f399888x = item.f239863r;
        gg0Var.f399889y = item.f239864s;
        gg0Var.f399890z = item.f239865t;
        int i16 = item.f239866u;
        gg0Var.B = i16;
        gg0Var.A = i16;
        gg0Var.C = item.f239867v;
        gg0Var.f399876i = item.H;
        gg0Var.f399884t = item.I;
        gg0Var.D = item.C;
        gg0Var.G = item.S;
        Iterator it = item.G.iterator();
        while (it.hasNext()) {
            af0 af0Var = (af0) it.next();
            ur4 ur4Var = new ur4();
            ur4Var.f411903f = af0Var.f394713d;
            ur4Var.f411905h = af0Var.f394714e;
            ur4Var.f411906i = af0Var.f394715f;
            ur4Var.f411907m = af0Var.f394717h;
            ur4Var.f411904g = af0Var.f394718i;
            ur4Var.f411908n = af0Var.f394720n;
            ur4Var.f411909o = af0Var.f394721o;
            ur4Var.f411910p = af0Var.f394722p;
            gg0Var.E.add(ur4Var);
        }
        gg0Var.F = item.E;
        return gg0Var;
    }
}
