package ni5;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public abstract class k0 implements ki5.c, z3 {

    /* renamed from: d */
    public final c4 f311693d = f4.a(new a0(this));

    /* renamed from: e */
    public final c4 f311694e = f4.a(new f0(this));

    /* renamed from: f */
    public final c4 f311695f = f4.a(new h0(this));

    /* renamed from: g */
    public final c4 f311696g = f4.a(new i0(this));

    /* renamed from: h */
    public final c4 f311697h = f4.a(new z(this));

    /* renamed from: i */
    public final oh5.g f311698i = oh5.h.b(oh5.i.f319904e, new j0(this));

    @Override // ki5.c
    public Object call(Object... args) throws li5.a {
        kotlin.jvm.internal.o.g(args, "args");
        try {
            return i().call(args);
        } catch (IllegalAccessException e16) {
            throw new li5.a(e16);
        }
    }

    @Override // ki5.c
    public Object callBy(Map args) throws li5.a, NegativeArraySizeException {
        int i16;
        Object objH;
        kotlin.jvm.internal.o.g(args, "args");
        int i17 = 0;
        if (n()) {
            List<ki5.o> parameters = getParameters();
            ArrayList arrayList = new ArrayList(ph5.d0.q(parameters, 10));
            for (ki5.o oVar : parameters) {
                if (args.containsKey(oVar)) {
                    objH = args.get(oVar);
                    if (objH == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + oVar + ')');
                    }
                } else {
                    u2 u2Var = (u2) oVar;
                    if (u2Var.j()) {
                        objH = null;
                    } else {
                        if (!u2Var.k()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + u2Var);
                        }
                        objH = h(u2Var.i());
                    }
                }
                arrayList.add(objH);
            }
            oi5.k kVarK = k();
            if (kVarK != null) {
                try {
                    return kVarK.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e16) {
                    throw new li5.a(e16);
                }
            }
            throw new a4("This callable does not support a default call: " + l());
        }
        List<ki5.o> parameters2 = getParameters();
        int i18 = 1;
        if (parameters2.isEmpty()) {
            try {
                return i().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e17) {
                throw new li5.a(e17);
            }
        }
        int size = parameters2.size() + (isSuspend() ? 1 : 0);
        Object[] objArr = (Object[]) ((Object[]) this.f311697h.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f311698i.getValue()).booleanValue();
        int i19 = 0;
        for (ki5.o oVar2 : parameters2) {
            int iM = zBooleanValue ? m(oVar2) : i18;
            if (args.containsKey(oVar2)) {
                objArr[((u2) oVar2).f311779e] = args.get(oVar2);
                i16 = i18;
            } else {
                u2 u2Var2 = (u2) oVar2;
                if (u2Var2.j()) {
                    if (zBooleanValue) {
                        int i26 = i19 + iM;
                        int i27 = i19;
                        while (i27 < i26) {
                            int i28 = (i27 / 32) + size;
                            Object obj = objArr[i28];
                            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                            objArr[i28] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i27 % 32)));
                            i27++;
                            i18 = 1;
                        }
                        i16 = i18;
                    } else {
                        int i29 = (i19 / 32) + size;
                        Object obj2 = objArr[i29];
                        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                        i16 = 1;
                        objArr[i29] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i19 % 32)));
                    }
                    i17 = i16;
                } else {
                    i16 = i18;
                    if (!u2Var2.k()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + u2Var2);
                    }
                }
            }
            if (((u2) oVar2).f311780f == ki5.n.f290499f) {
                i19 += iM;
            }
            i18 = i16;
        }
        if (i17 == 0) {
            try {
                oi5.k kVarI = i();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
                return kVarI.call(objArrCopyOf);
            } catch (IllegalAccessException e18) {
                throw new li5.a(e18);
            }
        }
        oi5.k kVarK2 = k();
        if (kVarK2 != null) {
            try {
                return kVarK2.call(objArr);
            } catch (IllegalAccessException e19) {
                throw new li5.a(e19);
            }
        }
        throw new a4("This callable does not support a default call: " + l());
    }

    @Override // ki5.b
    public List getAnnotations() {
        Object objInvoke = this.f311693d.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ki5.c
    public List getParameters() {
        Object objInvoke = this.f311694e.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ki5.c
    public ki5.w getReturnType() {
        Object objInvoke = this.f311695f.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (ki5.w) objInvoke;
    }

    @Override // ki5.c
    public List getTypeParameters() {
        Object objInvoke = this.f311696g.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ki5.c
    public ki5.b0 getVisibility() {
        ti5.g0 visibility = l().getVisibility();
        kotlin.jvm.internal.o.f(visibility, "getVisibility(...)");
        sj5.c cVar = o4.f311735a;
        if (kotlin.jvm.internal.o.b(visibility, ti5.f0.f364869e)) {
            return ki5.b0.f290482d;
        }
        if (kotlin.jvm.internal.o.b(visibility, ti5.f0.f364867c)) {
            return ki5.b0.f290483e;
        }
        if (kotlin.jvm.internal.o.b(visibility, ti5.f0.f364868d)) {
            return ki5.b0.f290484f;
        }
        if (kotlin.jvm.internal.o.b(visibility, ti5.f0.f364865a) ? true : kotlin.jvm.internal.o.b(visibility, ti5.f0.f364866b)) {
            return ki5.b0.f290485g;
        }
        return null;
    }

    public final Object h(ki5.w wVar) throws NegativeArraySizeException {
        Class clsB = ci5.a.b(mi5.b.b(wVar));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            kotlin.jvm.internal.o.f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new a4("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    public abstract oi5.k i();

    @Override // ki5.c
    public boolean isAbstract() {
        return l().f() == ti5.t0.f364912h;
    }

    @Override // ki5.c
    public boolean isFinal() {
        return l().f() == ti5.t0.f364909e;
    }

    @Override // ki5.c
    public boolean isOpen() {
        return l().f() == ti5.t0.f364911g;
    }

    public abstract u1 j();

    public abstract oi5.k k();

    public abstract ti5.d l();

    public final int m(ki5.o oVar) {
        if (!((Boolean) this.f311698i.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
        }
        u2 u2Var = (u2) oVar;
        if (!o4.h(u2Var.i())) {
            return 1;
        }
        List listE = oi5.s0.e(kk5.r2.a(((w3) u2Var.i()).f311800d));
        kotlin.jvm.internal.o.d(listE);
        return ((ArrayList) listE).size();
    }

    public final boolean n() {
        return kotlin.jvm.internal.o.b(getName(), "<init>") && j().f().isAnnotation();
    }

    public abstract boolean o();
}
