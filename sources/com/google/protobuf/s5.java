package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class s5 extends q5 implements r8 {

    /* renamed from: d */
    public z4 f27110d;

    public s5() {
        super(null);
    }

    private void h(b4 b4Var) {
        if (b4Var.f26531n != getDescriptorForType()) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    public s5 c(b4 b4Var, Object obj) {
        List arrayList;
        if (!b4Var.o()) {
            addRepeatedField(b4Var, obj);
            return this;
        }
        h(b4Var);
        d();
        z4 z4Var = this.f27110d;
        z4Var.a();
        if (!b4Var.l1()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z4Var.f27406d = z4Var.f27406d || (obj instanceof n8);
        z4.i(b4Var.K(), obj);
        Object objB = z4Var.b(b4Var);
        if (objB == null) {
            arrayList = new ArrayList();
            z4Var.f27403a.h(b4Var, arrayList);
        } else {
            arrayList = (List) objB;
        }
        arrayList.add(obj);
        onChanged();
        return this;
    }

    public final void d() {
        if (this.f27110d == null) {
            b5 b5Var = b5.f26536d;
            this.f27110d = new z4(null);
        }
    }

    public boolean e() {
        z4 z4Var = this.f27110d;
        if (z4Var == null) {
            return true;
        }
        int i16 = 0;
        while (true) {
            if (i16 >= z4Var.f27403a.d()) {
                Iterator it = z4Var.f27403a.e().iterator();
                while (it.hasNext()) {
                    if (!b5.p((Map.Entry) it.next())) {
                    }
                }
                return true;
            }
            if (!b5.p(z4Var.f27403a.c(i16))) {
                break;
            }
            i16++;
        }
        return false;
    }

    public final void f(u5 u5Var) {
        ba baVar;
        if (u5Var.f27194d != null) {
            d();
            z4 z4Var = this.f27110d;
            b5 b5Var = u5Var.f27194d;
            z4Var.a();
            int i16 = 0;
            while (true) {
                int iD = b5Var.f26537a.d();
                baVar = b5Var.f26537a;
                if (i16 >= iD) {
                    break;
                }
                z4Var.e(baVar.c(i16));
                i16++;
            }
            Iterator it = baVar.e().iterator();
            while (it.hasNext()) {
                z4Var.e((Map.Entry) it.next());
            }
            onChanged();
        }
    }

    public s5 g(b4 b4Var, Object obj) {
        if (!b4Var.o()) {
            setField(b4Var, obj);
            return this;
        }
        h(b4Var);
        d();
        this.f27110d.h(b4Var, obj);
        onChanged();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
    @Override // com.google.protobuf.q5, com.google.protobuf.r8
    public Map getAllFields() {
        ba baVarC;
        Map mapB = b();
        z4 z4Var = this.f27110d;
        if (z4Var != null) {
            if (z4Var.f27404b) {
                baVarC = b5.c(z4Var.f27403a, false);
                if (z4Var.f27403a.f26549g) {
                    baVarC.g();
                } else {
                    z4.g(baVarC);
                }
            } else {
                ba baVar = z4Var.f27403a;
                boolean z16 = baVar.f26549g;
                ba baVarUnmodifiableMap = baVar;
                if (!z16) {
                    baVarUnmodifiableMap = Collections.unmodifiableMap(baVar);
                }
                baVarC = baVarUnmodifiableMap;
            }
            mapB.putAll(baVarC);
        }
        return Collections.unmodifiableMap(mapB);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        if (!b4Var.o()) {
            return super.getField(b4Var);
        }
        h(b4Var);
        z4 z4Var = this.f27110d;
        Object objB = z4Var == null ? null : z4Var.b(b4Var);
        return objB == null ? b4Var.f26530m.f26475d == z3.MESSAGE ? l4.d(b4Var.n()) : b4Var.l() : objB;
    }

    @Override // com.google.protobuf.q5
    public j8 getFieldBuilder(b4 b4Var) {
        if (!b4Var.o()) {
            return super.getFieldBuilder(b4Var);
        }
        h(b4Var);
        if (b4Var.f26530m.f26475d != z3.MESSAGE) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
        }
        d();
        Object objC = this.f27110d.c(b4Var);
        if (objC == null) {
            k4 k4Var = new k4(b4Var.n());
            this.f27110d.h(b4Var, k4Var);
            onChanged();
            return k4Var;
        }
        if (objC instanceof j8) {
            return (j8) objC;
        }
        if (!(objC instanceof k8)) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
        }
        j8 builder = ((k8) objC).toBuilder();
        this.f27110d.h(b4Var, builder);
        onChanged();
        return builder;
    }

    @Override // com.google.protobuf.q5
    public Object getRepeatedField(b4 b4Var, int i16) {
        if (!b4Var.o()) {
            return super.getRepeatedField(b4Var, i16);
        }
        h(b4Var);
        z4 z4Var = this.f27110d;
        if (z4Var == null) {
            throw new IndexOutOfBoundsException();
        }
        if (z4Var.f27406d) {
            z4Var.a();
        }
        Object objD = z4Var.d(b4Var, i16);
        return objD instanceof n8 ? ((n8) objD).build() : objD;
    }

    @Override // com.google.protobuf.q5
    public j8 getRepeatedFieldBuilder(b4 b4Var, int i16) {
        if (!b4Var.o()) {
            return super.getRepeatedFieldBuilder(b4Var, i16);
        }
        h(b4Var);
        d();
        if (b4Var.f26530m.f26475d != z3.MESSAGE) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
        }
        Object objD = this.f27110d.d(b4Var, i16);
        if (objD instanceof j8) {
            return (j8) objD;
        }
        if (!(objD instanceof k8)) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
        }
        j8 builder = ((k8) objD).toBuilder();
        z4 z4Var = this.f27110d;
        z4Var.a();
        if (!b4Var.l1()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        z4Var.f27406d = z4Var.f27406d || (builder instanceof n8);
        Object objB = z4Var.b(b4Var);
        if (objB == null) {
            throw new IndexOutOfBoundsException();
        }
        z4.i(b4Var.K(), builder);
        ((List) objB).set(i16, builder);
        onChanged();
        return builder;
    }

    @Override // com.google.protobuf.q5
    public int getRepeatedFieldCount(b4 b4Var) {
        if (!b4Var.o()) {
            return super.getRepeatedFieldCount(b4Var);
        }
        h(b4Var);
        z4 z4Var = this.f27110d;
        if (z4Var == null) {
            return 0;
        }
        z4Var.getClass();
        if (!b4Var.l1()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objB = z4Var.b(b4Var);
        if (objB == null) {
            return 0;
        }
        return ((List) objB).size();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        if (!b4Var.o()) {
            return super.hasField(b4Var);
        }
        h(b4Var);
        z4 z4Var = this.f27110d;
        if (z4Var == null) {
            return false;
        }
        z4Var.getClass();
        if (b4Var.l1()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return z4Var.f27403a.get(b4Var) != null;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public j8 newBuilderForField(b4 b4Var) {
        return b4Var.o() ? new k4(b4Var.n()) : super.newBuilderForField(b4Var);
    }
}
