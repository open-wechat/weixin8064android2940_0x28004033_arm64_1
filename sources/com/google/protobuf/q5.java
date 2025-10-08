package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public abstract class q5 extends a {
    private r5 builderParent;
    private boolean isClean;
    private p5 meAsParent;
    private wa unknownFields = wa.f27267e;

    public q5(r5 r5Var) {
        this.builderParent = r5Var;
    }

    @Override // com.google.protobuf.j8
    public q5 addRepeatedField(b4 b4Var, Object obj) {
        j6.b(internalGetFieldAccessorTable(), b4Var).d(this, obj);
        return this;
    }

    public final Map b() {
        TreeMap treeMap = new TreeMap();
        List listN = internalGetFieldAccessorTable().f26856a.n();
        int i16 = 0;
        while (i16 < listN.size()) {
            b4 oneofFieldDescriptor = (b4) listN.get(i16);
            g4 g4Var = oneofFieldDescriptor.f26533p;
            if (g4Var != null) {
                i16 += g4Var.f26748i - 1;
                if (hasOneof(g4Var)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(g4Var);
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
            } else if (oneofFieldDescriptor.l1()) {
                List list = (List) getField(oneofFieldDescriptor);
                if (!list.isEmpty()) {
                    treeMap.put(oneofFieldDescriptor, list);
                }
            } else if (hasField(oneofFieldDescriptor)) {
                treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
            }
            i16++;
        }
        return treeMap;
    }

    /* renamed from: clear */
    public q5 m60clear() {
        this.unknownFields = wa.f27267e;
        onChanged();
        return this;
    }

    public q5 clearField(b4 b4Var) {
        j6.b(internalGetFieldAccessorTable(), b4Var).k(this);
        return this;
    }

    /* renamed from: clearOneof */
    public q5 m61clearOneof(g4 g4Var) {
        l6.access$1100(j6.a(internalGetFieldAccessorTable(), g4Var).f27298d, this, new Object[0]);
        return this;
    }

    /* renamed from: clone */
    public q5 m65clone() {
        q5 q5Var = (q5) getDefaultInstanceForType().newBuilderForType();
        q5Var.mergeFrom(buildPartial());
        return q5Var;
    }

    @Override // com.google.protobuf.a
    void dispose() {
        this.builderParent = null;
    }

    @Override // com.google.protobuf.r8
    public Map<b4, Object> getAllFields() {
        return Collections.unmodifiableMap(b());
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        Object objN = j6.b(internalGetFieldAccessorTable(), b4Var).n(this);
        return b4Var.l1() ? Collections.unmodifiableList((List) objN) : objN;
    }

    public j8 getFieldBuilder(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).l(this);
    }

    public b4 getOneofFieldDescriptor(g4 g4Var) {
        x5 x5VarA = j6.a(internalGetFieldAccessorTable(), g4Var);
        b4 b4Var = x5VarA.f27299e;
        if (b4Var != null) {
            if (!hasField(b4Var)) {
                b4Var = null;
            }
            return b4Var;
        }
        int number = ((p6) l6.access$1100(x5VarA.f27297c, this, new Object[0])).getNumber();
        if (number > 0) {
            return x5VarA.f27295a.m(number);
        }
        return null;
    }

    public r5 getParentForChildren() {
        if (this.meAsParent == null) {
            this.meAsParent = new p5(this, null);
        }
        return this.meAsParent;
    }

    public Object getRepeatedField(b4 b4Var, int i16) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).g(this, i16);
    }

    public j8 getRepeatedFieldBuilder(b4 b4Var, int i16) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).i(this, i16);
    }

    public int getRepeatedFieldCount(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).j(this);
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).h(this);
    }

    public boolean hasOneof(g4 g4Var) {
        x5 x5VarA = j6.a(internalGetFieldAccessorTable(), g4Var);
        b4 b4Var = x5VarA.f27299e;
        if (b4Var != null) {
            return hasField(b4Var);
        }
        return ((p6) l6.access$1100(x5VarA.f27297c, this, new Object[0])).getNumber() != 0;
    }

    public abstract j6 internalGetFieldAccessorTable();

    public d8 internalGetMapField(int i16) {
        String name = getClass().getName();
        throw new RuntimeException(name.length() != 0 ? "No map fields found in ".concat(name) : new String("No map fields found in "));
    }

    public d8 internalGetMutableMapField(int i16) {
        String name = getClass().getName();
        throw new RuntimeException(name.length() != 0 ? "No map fields found in ".concat(name) : new String("No map fields found in "));
    }

    public boolean isClean() {
        return this.isClean;
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        for (b4 b4Var : getDescriptorForType().n()) {
            if (b4Var.r() && !hasField(b4Var)) {
                return false;
            }
            if (b4Var.f26530m.f26475d == z3.MESSAGE) {
                if (b4Var.l1()) {
                    Iterator it = ((List) getField(b4Var)).iterator();
                    while (it.hasNext()) {
                        if (!((k8) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(b4Var) && !((k8) getField(b4Var)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.google.protobuf.a
    public void markClean() {
        this.isClean = true;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public q5 m66mergeUnknownFields(wa waVar) {
        wa waVar2 = this.unknownFields;
        sa saVarB = wa.b();
        saVarB.f(waVar2);
        saVarB.f(waVar);
        return setUnknownFields(saVarB.build());
    }

    @Override // com.google.protobuf.j8
    public j8 newBuilderForField(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).newBuilder();
    }

    public void onBuilt() {
        if (this.builderParent != null) {
            markClean();
        }
    }

    public final void onChanged() {
        r5 r5Var;
        if (!this.isClean || (r5Var = this.builderParent) == null) {
            return;
        }
        r5Var.a();
        this.isClean = false;
    }

    @Override // com.google.protobuf.j8
    public q5 setField(b4 b4Var, Object obj) {
        j6.b(internalGetFieldAccessorTable(), b4Var).c(this, obj);
        return this;
    }

    public q5 setRepeatedField(b4 b4Var, int i16, Object obj) {
        j6.b(internalGetFieldAccessorTable(), b4Var).f(this, i16, obj);
        return this;
    }

    public q5 setUnknownFields(wa waVar) {
        this.unknownFields = waVar;
        onChanged();
        return this;
    }

    public q5 setUnknownFieldsProto3(wa waVar) {
        this.unknownFields = waVar;
        onChanged();
        return this;
    }
}
