package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class u5 extends l6 implements r8 {

    /* renamed from: d */
    public final b5 f27194d;

    public u5() {
        this.f27194d = new b5();
    }

    private void j(b4 b4Var) {
        if (b4Var.f26531n != getDescriptorForType()) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    public boolean f() {
        return this.f27194d.o();
    }

    public int g() {
        return this.f27194d.m();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.r8
    public Map getAllFields() {
        Map mapD = d(false);
        mapD.putAll(h());
        return Collections.unmodifiableMap(mapD);
    }

    @Override // com.google.protobuf.l6
    public Map getAllFieldsRaw() {
        Map mapD = d(false);
        mapD.putAll(h());
        return Collections.unmodifiableMap(mapD);
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        if (!b4Var.o()) {
            return super.getField(b4Var);
        }
        j(b4Var);
        Object objJ = this.f27194d.j(b4Var);
        return objJ == null ? b4Var.l1() ? Collections.emptyList() : b4Var.f26530m.f26475d == z3.MESSAGE ? l4.d(b4Var.n()) : b4Var.l() : objJ;
    }

    @Override // com.google.protobuf.l6
    public Object getRepeatedField(b4 b4Var, int i16) {
        if (!b4Var.o()) {
            return super.getRepeatedField(b4Var, i16);
        }
        j(b4Var);
        b5 b5Var = this.f27194d;
        b5Var.getClass();
        if (!b4Var.l1()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objJ = b5Var.j(b4Var);
        if (objJ != null) {
            return ((List) objJ).get(i16);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.protobuf.l6
    public int getRepeatedFieldCount(b4 b4Var) {
        if (!b4Var.o()) {
            return super.getRepeatedFieldCount(b4Var);
        }
        j(b4Var);
        b5 b5Var = this.f27194d;
        b5Var.getClass();
        if (!b4Var.l1()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objJ = b5Var.j(b4Var);
        if (objJ == null) {
            return 0;
        }
        return ((List) objJ).size();
    }

    public Map h() {
        return this.f27194d.i();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        if (!b4Var.o()) {
            return super.hasField(b4Var);
        }
        j(b4Var);
        return this.f27194d.n(b4Var);
    }

    public t5 i() {
        return new t5(this, false, null);
    }

    @Override // com.google.protobuf.l6
    public void makeExtensionsImmutable() {
        this.f27194d.s();
    }

    @Override // com.google.protobuf.l6
    public boolean parseUnknownField(d0 d0Var, sa saVar, t4 t4Var, int i16) {
        d0Var.getClass();
        return w8.c(d0Var, saVar, t4Var, getDescriptorForType(), new t8(this.f27194d), i16);
    }

    @Override // com.google.protobuf.l6
    public boolean parseUnknownFieldProto3(d0 d0Var, sa saVar, t4 t4Var, int i16) {
        return parseUnknownField(d0Var, saVar, t4Var, i16);
    }

    public u5(s5 s5Var) {
        b5 b5Var;
        super(s5Var);
        z4 z4Var = s5Var.f27110d;
        if (z4Var == null || z4Var.f27403a.isEmpty()) {
            b5Var = b5.f26536d;
        } else {
            z4Var.f27405c = false;
            ba baVarC = z4Var.f27403a;
            if (z4Var.f27406d) {
                baVarC = b5.c(baVarC, false);
                z4.g(baVarC);
            }
            b5 b5Var2 = new b5(baVarC);
            b5Var2.f26539c = z4Var.f27404b;
            b5Var = b5Var2;
        }
        this.f27194d = b5Var;
    }
}
