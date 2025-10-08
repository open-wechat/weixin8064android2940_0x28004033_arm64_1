package com.google.protobuf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class z4 {

    /* renamed from: a, reason: collision with root package name */
    public ba f27403a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f27404b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f27405c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f27406d;

    public z4(y4 y4Var) {
        int i16 = ba.f26545m;
        this.f27403a = new u9(16);
        this.f27405c = true;
    }

    public static Object f(a5 a5Var, Object obj) {
        if (obj == null || a5Var.s0() != vb.MESSAGE) {
            return obj;
        }
        if (!a5Var.l1()) {
            return obj instanceof n8 ? ((n8) obj).build() : obj;
        }
        if (!(obj instanceof List)) {
            String strValueOf = String.valueOf(obj.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 66);
            sb6.append("Repeated field should contains a List but actually contains type: ");
            sb6.append(strValueOf);
            throw new IllegalStateException(sb6.toString());
        }
        List arrayList = (List) obj;
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            Object obj2 = arrayList.get(i16);
            Object objBuild = obj2 instanceof n8 ? ((n8) obj2).build() : obj2;
            if (objBuild != obj2) {
                if (arrayList == obj) {
                    arrayList = new ArrayList(arrayList);
                }
                arrayList.set(i16, objBuild);
            }
        }
        return arrayList;
    }

    public static void g(ba baVar) {
        for (int i16 = 0; i16 < baVar.d(); i16++) {
            Map.Entry entryC = baVar.c(i16);
            entryC.setValue(f((a5) entryC.getKey(), entryC.getValue()));
        }
        for (Map.Entry entry : baVar.e()) {
            entry.setValue(f((a5) entry.getKey(), entry.getValue()));
        }
    }

    public static void i(ub ubVar, Object obj) {
        if (b5.q(ubVar, obj)) {
            return;
        }
        if (ubVar.f27213d != vb.MESSAGE || !(obj instanceof n8)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public final void a() {
        if (this.f27405c) {
            return;
        }
        this.f27403a = b5.c(this.f27403a, true);
        this.f27405c = true;
    }

    public Object b(a5 a5Var) {
        return f(a5Var, c(a5Var));
    }

    public Object c(a5 a5Var) {
        Object obj = this.f27403a.get(a5Var);
        return obj instanceof d7 ? ((d7) obj).a() : obj;
    }

    public Object d(a5 a5Var, int i16) {
        if (!a5Var.l1()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objC = c(a5Var);
        if (objC != null) {
            return ((List) objC).get(i16);
        }
        throw new IndexOutOfBoundsException();
    }

    public final void e(Map.Entry entry) {
        a5 a5Var = (a5) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof d7) {
            value = ((d7) value).a();
        }
        if (a5Var.l1()) {
            Object objB = b(a5Var);
            if (objB == null) {
                objB = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objB).add(b5.e(it.next()));
            }
            this.f27403a.h(a5Var, objB);
            return;
        }
        if (a5Var.s0() != vb.MESSAGE) {
            this.f27403a.h(a5Var, b5.e(value));
            return;
        }
        Object objB2 = b(a5Var);
        if (objB2 == null) {
            this.f27403a.h(a5Var, b5.e(value));
        } else if (objB2 instanceof n8) {
            a5Var.f((n8) objB2, (o8) value);
        } else {
            this.f27403a.h(a5Var, a5Var.f(((o8) objB2).toBuilder(), (o8) value).build());
        }
    }

    public void h(a5 a5Var, Object obj) {
        a();
        if (!a5Var.l1()) {
            i(a5Var.K(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                i(a5Var.K(), next);
                this.f27406d = this.f27406d || (next instanceof n8);
            }
            obj = arrayList;
        }
        if (obj instanceof d7) {
            this.f27404b = true;
        }
        this.f27406d = this.f27406d || (obj instanceof n8);
        this.f27403a.h(a5Var, obj);
    }
}
