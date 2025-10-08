package oi5;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.r2;
import kk5.z0;
import ni5.o4;
import ni5.u1;
import ti5.l1;

/* loaded from: classes14.dex */
public final class q0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Method f320132a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f320133b;

    /* renamed from: c, reason: collision with root package name */
    public final List f320134c;

    /* renamed from: d, reason: collision with root package name */
    public final List f320135d;

    /* renamed from: e, reason: collision with root package name */
    public final List f320136e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    public q0(ti5.n0 descriptor, u1 container, String constructorDesc, List originalParameters) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ?? C;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(constructorDesc, "constructorDesc");
        kotlin.jvm.internal.o.g(originalParameters, "originalParameters");
        Method methodJ = container.j("constructor-impl", constructorDesc);
        kotlin.jvm.internal.o.d(methodJ);
        this.f320132a = methodJ;
        Method methodJ2 = container.j("box-impl", wk5.n0.W(constructorDesc, ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + zi5.i.b(container.f()));
        kotlin.jvm.internal.o.d(methodJ2);
        this.f320133b = methodJ2;
        ArrayList arrayList = new ArrayList(ph5.d0.q(originalParameters, 10));
        Iterator it = originalParameters.iterator();
        while (true) {
            List listC = null;
            if (!it.hasNext()) {
                break;
            }
            kk5.o0 type = ((l1) it.next()).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            z0 z0VarA = r2.a(type);
            List listE = s0.e(z0VarA);
            if (listE == null) {
                Class clsG = s0.g(z0VarA);
                if (clsG != null) {
                    listC = ph5.b0.c(s0.d(clsG, descriptor));
                }
            } else {
                listC = listE;
            }
            arrayList.add(listC);
        }
        this.f320134c = arrayList;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(originalParameters, 10));
        int i16 = 0;
        for (Object obj : originalParameters) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ti5.j jVarI = ((l1) obj).getType().w0().i();
            kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            ti5.g gVar = (ti5.g) jVarI;
            List list = (List) ((ArrayList) this.f320134c).get(i16);
            if (list != null) {
                C = new ArrayList(ph5.d0.q(list, 10));
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    C.add(((Method) it5.next()).getReturnType());
                }
            } else {
                Class clsK = o4.k(gVar);
                kotlin.jvm.internal.o.d(clsK);
                C = ph5.b0.c(clsK);
            }
            arrayList2.add(C);
            i16 = i17;
        }
        this.f320135d = arrayList2;
        this.f320136e = ph5.d0.r(arrayList2);
    }

    @Override // oi5.k
    public List a() {
        return this.f320136e;
    }

    @Override // oi5.k
    public /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // oi5.k
    public Object call(Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Collection collectionC;
        kotlin.jvm.internal.o.g(args, "args");
        List other = this.f320134c;
        kotlin.jvm.internal.o.g(other, "other");
        int length = args.length;
        ArrayList<oh5.l> arrayList = new ArrayList(Math.min(ph5.d0.q(other, 10), length));
        int i16 = 0;
        for (Object obj : other) {
            if (i16 >= length) {
                break;
            }
            arrayList.add(new oh5.l(args[i16], obj));
            i16++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (oh5.l lVar : arrayList) {
            Object obj2 = lVar.f319907d;
            List list = (List) lVar.f319908e;
            if (list != null) {
                collectionC = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    collectionC.add(((Method) it.next()).invoke(obj2, new Object[0]));
                }
            } else {
                collectionC = ph5.b0.c(obj2);
            }
            ph5.h0.u(arrayList2, collectionC);
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        this.f320132a.invoke(null, Arrays.copyOf(array, array.length));
        return this.f320133b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // oi5.k
    public Type getReturnType() {
        Class<?> returnType = this.f320133b.getReturnType();
        kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
        return returnType;
    }
}
