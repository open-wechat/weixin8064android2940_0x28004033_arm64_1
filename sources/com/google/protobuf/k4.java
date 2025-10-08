package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class k4 extends a {

    /* renamed from: d */
    public final r3 f26874d;

    /* renamed from: f */
    public final b4[] f26876f;

    /* renamed from: e */
    public b5 f26875e = new b5();

    /* renamed from: g */
    public wa f26877g = wa.f27267e;

    public k4(r3 r3Var) {
        this.f26874d = r3Var;
        this.f26876f = new b4[r3Var.f27082d.f()];
        if (r3Var.q().f26845i) {
            for (b4 b4Var : r3Var.n()) {
                if (b4Var.f26530m.f26475d == z3.MESSAGE) {
                    this.f26875e.v(b4Var, l4.d(b4Var.n()));
                } else {
                    this.f26875e.v(b4Var, b4Var.l());
                }
            }
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        e(b4Var);
        b5 b5Var = this.f26875e;
        if (b5Var.f26538b) {
            this.f26875e = b5Var.clone();
        }
        this.f26875e.a(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: b */
    public l4 build() {
        if (isInitialized()) {
            return buildPartial();
        }
        b5 b5Var = this.f26875e;
        b4[] b4VarArr = this.f26876f;
        throw a.newUninitializedMessageException((k8) new l4(this.f26874d, b5Var, (b4[]) Arrays.copyOf(b4VarArr, b4VarArr.length), this.f26877g));
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public l4 buildPartial() {
        this.f26875e.s();
        b5 b5Var = this.f26875e;
        b4[] b4VarArr = this.f26876f;
        return new l4(this.f26874d, b5Var, (b4[]) Arrays.copyOf(b4VarArr, b4VarArr.length), this.f26877g);
    }

    public Object clone() {
        k4 k4Var = new k4(this.f26874d);
        k4Var.f26875e.t(this.f26875e);
        wa waVar = this.f26877g;
        wa waVar2 = k4Var.f26877g;
        sa saVarB = wa.b();
        saVarB.f(waVar2);
        saVarB.f(waVar);
        k4Var.f26877g = saVarB.build();
        b4[] b4VarArr = this.f26876f;
        System.arraycopy(b4VarArr, 0, k4Var.f26876f, 0, b4VarArr.length);
        return k4Var;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    /* renamed from: d */
    public k4 mergeFrom(k8 k8Var) {
        if (!(k8Var instanceof l4)) {
            return (k4) super.mergeFrom(k8Var);
        }
        l4 l4Var = (l4) k8Var;
        if (l4Var.f26902d != this.f26874d) {
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
        }
        b5 b5Var = this.f26875e;
        if (b5Var.f26538b) {
            this.f26875e = b5Var.clone();
        }
        this.f26875e.t(l4Var.f26903e);
        wa waVar = this.f26877g;
        sa saVarB = wa.b();
        saVarB.f(waVar);
        saVarB.f(l4Var.f26905g);
        this.f26877g = saVarB.build();
        int i16 = 0;
        while (true) {
            b4[] b4VarArr = this.f26876f;
            if (i16 >= b4VarArr.length) {
                return this;
            }
            b4 b4Var = b4VarArr[i16];
            b4[] b4VarArr2 = l4Var.f26904f;
            if (b4Var == null) {
                b4VarArr[i16] = b4VarArr2[i16];
            } else {
                b4 b4Var2 = b4VarArr2[i16];
                if (b4Var2 != null && b4Var != b4Var2) {
                    b5 b5Var2 = this.f26875e;
                    ba baVar = b5Var2.f26537a;
                    baVar.remove(b4Var);
                    if (baVar.isEmpty()) {
                        b5Var2.f26539c = false;
                    }
                    b4VarArr[i16] = b4VarArr2[i16];
                }
            }
            i16++;
        }
    }

    public final void e(b4 b4Var) {
        if (b4Var.f26531n != this.f26874d) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    @Override // com.google.protobuf.r8
    public Map getAllFields() {
        return this.f26875e.i();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return l4.d(this.f26874d);
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return this.f26874d;
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        e(b4Var);
        Object objJ = this.f26875e.j(b4Var);
        return objJ == null ? b4Var.l1() ? Collections.emptyList() : b4Var.f26530m.f26475d == z3.MESSAGE ? l4.d(b4Var.n()) : b4Var.l() : objJ;
    }

    @Override // com.google.protobuf.r8
    public wa getUnknownFields() {
        return this.f26877g;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        e(b4Var);
        return this.f26875e.n(b4Var);
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        return l4.e(this.f26874d, this.f26875e);
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        wa waVar2 = this.f26877g;
        sa saVarB = wa.b();
        saVarB.f(waVar2);
        saVarB.f(waVar);
        this.f26877g = saVarB.build();
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 newBuilderForField(b4 b4Var) {
        e(b4Var);
        if (b4Var.f26530m.f26475d == z3.MESSAGE) {
            return new k4(b4Var.n());
        }
        throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        e(b4Var);
        b5 b5Var = this.f26875e;
        if (b5Var.f26538b) {
            this.f26875e = b5Var.clone();
        }
        if (b4Var.f26530m == a4.f26473i) {
            if (b4Var.l1()) {
                for (Object obj2 : (List) obj) {
                    Charset charset = w6.f27264a;
                    obj2.getClass();
                    if (!(obj2 instanceof y3)) {
                        throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                    }
                }
            } else {
                Charset charset2 = w6.f27264a;
                obj.getClass();
                if (!(obj instanceof y3)) {
                    throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                }
            }
        }
        g4 g4Var = b4Var.f26533p;
        if (g4Var == null) {
            if (b4Var.f26527g.m() == c4.PROTO3 && !b4Var.l1() && b4Var.f26530m.f26475d != z3.MESSAGE && obj.equals(b4Var.l())) {
                b5 b5Var2 = this.f26875e;
                ba baVar = b5Var2.f26537a;
                baVar.remove(b4Var);
                if (baVar.isEmpty()) {
                    b5Var2.f26539c = false;
                }
            }
            return this;
        }
        b4[] b4VarArr = this.f26876f;
        int i16 = g4Var.f26743d;
        b4 b4Var2 = b4VarArr[i16];
        if (b4Var2 != null && b4Var2 != b4Var) {
            b5 b5Var3 = this.f26875e;
            ba baVar2 = b5Var3.f26537a;
            baVar2.remove(b4Var2);
            if (baVar2.isEmpty()) {
                b5Var3.f26539c = false;
            }
        }
        b4VarArr[i16] = b4Var;
        this.f26875e.v(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        this.f26877g = waVar;
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return l4.d(this.f26874d);
    }
}
