package li5;

import java.util.ArrayList;
import java.util.List;
import ki5.a0;
import ki5.w;
import ki5.z;
import kk5.c2;
import kk5.d3;
import kk5.g1;
import kk5.n2;
import kk5.o0;
import kk5.r0;
import kk5.r1;
import kotlin.jvm.internal.o;
import ni5.a4;
import ni5.l1;
import ni5.w3;
import nk5.l;
import ph5.c0;
import ph5.d0;
import ti5.e2;
import ti5.j;

/* loaded from: classes14.dex */
public abstract class h {
    public static final w a(ki5.e eVar, List arguments, boolean z16, List annotations) {
        j jVarH;
        r1 r1Var;
        l g1Var;
        o.g(eVar, "<this>");
        o.g(arguments, "arguments");
        o.g(annotations, "annotations");
        l1 l1Var = eVar instanceof l1 ? (l1) eVar : null;
        if (l1Var == null || (jVarH = l1Var.h()) == null) {
            throw new a4("Cannot create type for an unsupported classifier: " + eVar + " (" + eVar.getClass() + ')');
        }
        c2 c2VarG = jVarH.g();
        o.f(c2VarG, "getTypeConstructor(...)");
        List parameters = c2VarG.getParameters();
        o.f(parameters, "getParameters(...)");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            r1.f291205e.getClass();
            r1Var = r1.f291206f;
        } else {
            r1.f291205e.getClass();
            r1Var = r1.f291206f;
        }
        List parameters2 = c2VarG.getParameters();
        o.f(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(d0.q(arguments, 10));
        int i16 = 0;
        for (Object obj : arguments) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            z zVar = (z) obj;
            w3 w3Var = (w3) zVar.f290504b;
            o0 o0Var = w3Var != null ? w3Var.f311800d : null;
            a0 a0Var = zVar.f290503a;
            int i18 = a0Var == null ? -1 : g.f298324a[a0Var.ordinal()];
            if (i18 == -1) {
                Object obj2 = parameters2.get(i16);
                o.f(obj2, "get(...)");
                g1Var = new g1((e2) obj2);
            } else if (i18 == 1) {
                d3 d3Var = d3.f291134f;
                o.d(o0Var);
                g1Var = new n2(d3Var, o0Var);
            } else if (i18 == 2) {
                d3 d3Var2 = d3.f291135g;
                o.d(o0Var);
                g1Var = new n2(d3Var2, o0Var);
            } else {
                if (i18 != 3) {
                    throw new oh5.j();
                }
                d3 d3Var3 = d3.f291136h;
                o.d(o0Var);
                g1Var = new n2(d3Var3, o0Var);
            }
            arrayList.add(g1Var);
            i16 = i17;
        }
        return new w3(r0.d(r1Var, c2VarG, arrayList, z16, null), null);
    }
}
