package oi5;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.r2;
import kk5.z0;
import kk5.z2;
import ni5.a4;
import ni5.o4;
import ti5.j2;
import ti5.m2;
import ti5.o1;
import ti5.r1;
import ti5.w0;

/* loaded from: classes14.dex */
public abstract class s0 {
    public static final Object a(Object obj, ti5.d descriptor) {
        kk5.o0 o0VarC;
        Class clsG;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        return (((descriptor instanceof o1) && wj5.m.d((m2) descriptor)) || (o0VarC = c(descriptor)) == null || (clsG = g(o0VarC)) == null) ? obj : d(clsG, descriptor).invoke(obj, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oi5.k b(oi5.k r5, ti5.d r6, boolean r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = wj5.m.a(r6)
            r1 = 1
            if (r0 != 0) goto Lac
            java.util.List r0 = r6.p0()
            java.lang.String r2 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            boolean r2 = r0.isEmpty()
            r3 = 0
            java.lang.String r4 = "getType(...)"
            if (r2 == 0) goto L24
            goto L45
        L24:
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L45
            java.lang.Object r2 = r0.next()
            ti5.r1 r2 = (ti5.r1) r2
            wi5.g r2 = (wi5.g) r2
            kk5.o0 r2 = r2.getType()
            kotlin.jvm.internal.o.f(r2, r4)
            boolean r2 = wj5.m.f(r2)
            if (r2 == 0) goto L28
            r0 = r1
            goto L46
        L45:
            r0 = r3
        L46:
            if (r0 != 0) goto Lac
            java.util.List r0 = r6.V()
            java.lang.String r2 = "getValueParameters(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L58
            goto L79
        L58:
            java.util.Iterator r0 = r0.iterator()
        L5c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r0.next()
            ti5.l2 r2 = (ti5.l2) r2
            wi5.t1 r2 = (wi5.t1) r2
            kk5.o0 r2 = r2.getType()
            kotlin.jvm.internal.o.f(r2, r4)
            boolean r2 = wj5.m.f(r2)
            if (r2 == 0) goto L5c
            r0 = r1
            goto L7a
        L79:
            r0 = r3
        L7a:
            if (r0 != 0) goto Lac
            kk5.o0 r0 = r6.getReturnType()
            if (r0 == 0) goto L96
            kk5.c2 r0 = r0.w0()
            ti5.j r0 = r0.i()
            if (r0 == 0) goto L91
            boolean r0 = wj5.m.b(r0)
            goto L92
        L91:
            r0 = r3
        L92:
            if (r0 != r1) goto L96
            r0 = r1
            goto L97
        L96:
            r0 = r3
        L97:
            if (r0 != 0) goto Lac
            kk5.o0 r0 = c(r6)
            if (r0 == 0) goto La7
            boolean r0 = wj5.m.f(r0)
            if (r0 != r1) goto La7
            r0 = r1
            goto La8
        La7:
            r0 = r3
        La8:
            if (r0 == 0) goto Lab
            goto Lac
        Lab:
            r1 = r3
        Lac:
            if (r1 == 0) goto Lb4
            oi5.r0 r0 = new oi5.r0
            r0.<init>(r6, r5, r7)
            r5 = r0
        Lb4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oi5.s0.b(oi5.k, ti5.d, boolean):oi5.k");
    }

    public static final kk5.o0 c(ti5.d dVar) {
        r1 r1VarA0 = dVar.a0();
        r1 r1VarY = dVar.Y();
        if (r1VarA0 != null) {
            return ((wi5.g) r1VarA0).getType();
        }
        if (r1VarY != null) {
            if (dVar instanceof ti5.l) {
                return ((wi5.g) r1VarY).getType();
            }
            ti5.m mVarE = dVar.e();
            ti5.g gVar = mVarE instanceof ti5.g ? (ti5.g) mVarE : null;
            if (gVar != null) {
                return gVar.k();
            }
        }
        return null;
    }

    public static final Method d(Class cls, ti5.d descriptor) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", new Class[0]);
            kotlin.jvm.internal.o.d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new a4("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final List e(z0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        List listF = f(r2.a(type));
        if (listF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ti5.j jVarI = type.w0().i();
        kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsK = o4.k((ti5.g) jVarI);
        kotlin.jvm.internal.o.d(clsK);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it5.next(), new Class[0]));
        }
        return arrayList2;
    }

    public static final List f(z0 z0Var) {
        Collection collectionC;
        if (!wj5.m.g(z0Var)) {
            return null;
        }
        ti5.j jVarI = z0Var.w0().i();
        kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i16 = ak5.f.f4105a;
        j2 j2VarB0 = ((ti5.g) jVarI).b0();
        w0 w0Var = j2VarB0 instanceof w0 ? (w0) j2VarB0 : null;
        kotlin.jvm.internal.o.d(w0Var);
        ArrayList arrayList = new ArrayList();
        for (oh5.l lVar : w0Var.f364925a) {
            sj5.g gVar = (sj5.g) lVar.f319907d;
            List listF = f((z0) lVar.f319908e);
            if (listF != null) {
                collectionC = new ArrayList(ph5.d0.q(listF, 10));
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    collectionC.add(gVar.i() + '-' + ((String) it.next()));
                }
            } else {
                collectionC = ph5.b0.c(gVar.i());
            }
            ph5.h0.u(arrayList, collectionC);
        }
        return arrayList;
    }

    public static final Class g(kk5.o0 o0Var) {
        Class clsH = h(o0Var.w0().i());
        if (clsH == null) {
            return null;
        }
        if (!z2.f(o0Var)) {
            return clsH;
        }
        kk5.o0 o0VarH = wj5.m.h(o0Var);
        if (o0VarH == null || z2.f(o0VarH) || qi5.o.H(o0VarH)) {
            return null;
        }
        return clsH;
    }

    public static final Class h(ti5.m mVar) {
        if (!(mVar instanceof ti5.g) || !wj5.m.b(mVar)) {
            return null;
        }
        ti5.g gVar = (ti5.g) mVar;
        Class clsK = o4.k(gVar);
        if (clsK != null) {
            return clsK;
        }
        throw new a4("Class object for the class " + gVar.getName() + " cannot be found (classId=" + ak5.f.f((ti5.j) mVar) + ')');
    }
}
