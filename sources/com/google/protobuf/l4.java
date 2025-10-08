package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public final class l4 extends c {

    /* renamed from: d, reason: collision with root package name */
    public final r3 f26902d;

    /* renamed from: e, reason: collision with root package name */
    public final b5 f26903e;

    /* renamed from: f, reason: collision with root package name */
    public final b4[] f26904f;

    /* renamed from: g, reason: collision with root package name */
    public final wa f26905g;

    /* renamed from: h, reason: collision with root package name */
    public int f26906h = -1;

    public l4(r3 r3Var, b5 b5Var, b4[] b4VarArr, wa waVar) {
        this.f26902d = r3Var;
        this.f26903e = b5Var;
        this.f26904f = b4VarArr;
        this.f26905g = waVar;
    }

    public static l4 d(r3 r3Var) {
        return new l4(r3Var, b5.f26536d, new b4[r3Var.f27082d.f()], wa.f27267e);
    }

    public static boolean e(r3 r3Var, b5 b5Var) {
        for (b4 b4Var : r3Var.n()) {
            if (b4Var.r() && !b5Var.n(b4Var)) {
                return false;
            }
        }
        return b5Var.o();
    }

    @Override // com.google.protobuf.r8
    public Map getAllFields() {
        return this.f26903e.i();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return d(this.f26902d);
    }

    @Override // com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return this.f26902d;
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        if (b4Var.f26531n != this.f26902d) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        Object objJ = this.f26903e.j(b4Var);
        return objJ == null ? b4Var.l1() ? Collections.emptyList() : b4Var.f26530m.f26475d == z3.MESSAGE ? d(b4Var.n()) : b4Var.l() : objJ;
    }

    @Override // com.google.protobuf.o8
    public int getSerializedSize() {
        int iM;
        int serializedSize;
        int i16 = this.f26906h;
        if (i16 != -1) {
            return i16;
        }
        boolean z16 = this.f26902d.q().f26842f;
        wa waVar = this.f26905g;
        b5 b5Var = this.f26903e;
        if (z16) {
            iM = b5Var.k();
            serializedSize = waVar.a();
        } else {
            iM = b5Var.m();
            serializedSize = waVar.getSerializedSize();
        }
        int i17 = iM + serializedSize;
        this.f26906h = i17;
        return i17;
    }

    @Override // com.google.protobuf.r8
    public wa getUnknownFields() {
        return this.f26905g;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        if (b4Var.f26531n == this.f26902d) {
            return this.f26903e.n(b4Var);
        }
        throw new IllegalArgumentException("FieldDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        return e(this.f26902d, this.f26903e);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return new k4(this.f26902d);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 toBuilder() {
        return new k4(this.f26902d).mergeFrom(this);
    }

    @Override // com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        ba baVar;
        ba baVar2;
        boolean z16 = this.f26902d.q().f26842f;
        wa waVar = this.f26905g;
        int i16 = 0;
        b5 b5Var = this.f26903e;
        if (z16) {
            while (true) {
                baVar2 = b5Var.f26537a;
                if (i16 >= baVar2.d()) {
                    break;
                }
                b5Var.z(baVar2.c(i16), k0Var);
                i16++;
            }
            Iterator it = baVar2.e().iterator();
            while (it.hasNext()) {
                b5Var.z((Map.Entry) it.next(), k0Var);
            }
            waVar.c(k0Var);
            return;
        }
        while (true) {
            baVar = b5Var.f26537a;
            if (i16 >= baVar.d()) {
                break;
            }
            Map.Entry entryC = baVar.c(i16);
            b5.y((a5) entryC.getKey(), entryC.getValue(), k0Var);
            i16++;
        }
        for (Map.Entry entry : baVar.e()) {
            b5.y((a5) entry.getKey(), entry.getValue(), k0Var);
        }
        waVar.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return d(this.f26902d);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return new k4(this.f26902d);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 toBuilder() {
        return new k4(this.f26902d).mergeFrom(this);
    }
}
