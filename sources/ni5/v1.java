package ni5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f311787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(y1 y1Var) {
        super(0);
        this.f311787d = y1Var;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchMethodException, SecurityException, ClassNotFoundException {
        Object objJ;
        oi5.j0 b0Var;
        k4 k4Var = k4.f311706a;
        y1 y1Var = this.f311787d;
        t tVarC = k4Var.c(y1Var.l());
        boolean z16 = tVarC instanceof r;
        u1 u1Var = y1Var.f311814m;
        if (z16) {
            if (y1Var.n()) {
                Class clsF = u1Var.f();
                List parameters = y1Var.getParameters();
                ArrayList arrayList = new ArrayList(ph5.d0.q(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((u2) ((ki5.o) it.next())).getName();
                    kotlin.jvm.internal.o.d(name);
                    arrayList.add(name);
                }
                return new oi5.c(clsF, arrayList, oi5.a.f320091e, oi5.b.f320095e, null, 16, null);
            }
            String desc = ((r) tVarC).f311757a.f346666b;
            u1Var.getClass();
            kotlin.jvm.internal.o.g(desc, "desc");
            Class clsF2 = u1Var.f();
            try {
                Class[] clsArr = (Class[]) ((ArrayList) u1Var.q(desc)).toArray(new Class[0]);
                objJ = clsF2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
                objJ = null;
            }
        } else if (tVarC instanceof s) {
            ti5.n0 n0VarL = y1Var.l();
            ti5.m mVarE = n0VarL.e();
            kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
            if (wj5.m.c(mVarE) && (n0VarL instanceof ti5.l) && ((ti5.l) n0VarL).isPrimary()) {
                ti5.n0 n0VarL2 = y1Var.l();
                String str = ((s) tVarC).f311763a.f346666b;
                List listV = y1Var.l().V();
                kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
                return new oi5.q0(n0VarL2, u1Var, str, listV);
            }
            rj5.e eVar = ((s) tVarC).f311763a;
            objJ = u1Var.j(eVar.f346665a, eVar.f346666b);
        } else if (tVarC instanceof q) {
            objJ = ((q) tVarC).f311745a;
        } else {
            if (!(tVarC instanceof p)) {
                if (!(tVarC instanceof n)) {
                    throw new oh5.j();
                }
                Class clsF3 = u1Var.f();
                List list = ((n) tVarC).f311717a;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(((Method) it5.next()).getName());
                }
                return new oi5.c(clsF3, arrayList2, oi5.a.f320091e, oi5.b.f320094d, list);
            }
            objJ = ((p) tVarC).f311736a;
        }
        if (objJ instanceof Constructor) {
            b0Var = y1.p(y1Var, (Constructor) objJ, y1Var.l(), false);
        } else {
            if (!(objJ instanceof Method)) {
                throw new a4("Could not compute caller for function: " + y1Var.l() + " (member = " + objJ + ')');
            }
            Method method = (Method) objJ;
            boolean zIsStatic = Modifier.isStatic(method.getModifiers());
            Object obj = y1Var.f311816o;
            b0Var = !zIsStatic ? y1Var.o() ? new oi5.b0(method, oi5.s0.a(obj, y1Var.l())) : new oi5.f0(method) : ((ui5.b) y1Var.l()).getAnnotations().a(o4.f311735a) != null ? y1Var.o() ? new oi5.c0(method) : new oi5.g0(method) : y1Var.o() ? new oi5.d0(method, oi5.s0.a(obj, y1Var.l())) : new oi5.h0(method);
        }
        return oi5.s0.b(b0Var, y1Var.l(), false);
    }
}
