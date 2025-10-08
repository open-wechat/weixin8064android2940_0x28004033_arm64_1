package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class a extends e implements j8 {
    public static pa newUninitializedMessageException(k8 k8Var) {
        ArrayList arrayList = new ArrayList();
        w8.b(k8Var, "", arrayList);
        return new pa(arrayList);
    }

    void dispose() {
        throw new IllegalStateException("Should be overridden by subclasses.");
    }

    public List<String> findInitializationErrors() {
        ArrayList arrayList = new ArrayList();
        w8.b(this, "", arrayList);
        return arrayList;
    }

    public String getInitializationErrorString() {
        return w8.a(findInitializationErrors());
    }

    public void markClean() {
        throw new IllegalStateException("Should be overridden by subclasses.");
    }

    @Override // com.google.protobuf.e
    public boolean mergeDelimitedFrom(InputStream inputStream) {
        return super.mergeDelimitedFrom(inputStream);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo14mergeFrom(d0 d0Var) {
        return mergeFrom(d0Var, (t4) q4.f27062e);
    }

    /* renamed from: mergeUnknownFields */
    public a m66mergeUnknownFields(wa waVar) {
        wa unknownFields = getUnknownFields();
        sa saVarB = wa.b();
        saVarB.f(unknownFields);
        saVarB.f(waVar);
        setUnknownFields(saVarB.build());
        return this;
    }

    public String toString() {
        Logger logger = ia.f26817a;
        ga gaVar = ga.f26759b;
        gaVar.getClass();
        try {
            StringBuilder sb6 = new StringBuilder();
            gaVar.a(this, new ha(sb6, false, null));
            return sb6.toString();
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e
    public a internalMergeFrom(f fVar) {
        return mergeFrom((k8) fVar);
    }

    @Override // com.google.protobuf.e
    public boolean mergeDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return super.mergeDelimitedFrom(inputStream, t4Var);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a m12mergeFrom(byte[] bArr, int i16, int i17) throws y6 {
        try {
            d0 d0VarI = d0.i(bArr, i16, i17, false);
            mo14mergeFrom(d0VarI);
            d0VarI.a(0);
            return this;
        } catch (y6 e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException(a("byte array"), e17);
        }
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a m13mergeFrom(byte[] bArr, int i16, int i17, t4 t4Var) throws y6 {
        try {
            d0 d0VarI = d0.i(bArr, i16, i17, false);
            mergeFrom(d0VarI, t4Var);
            d0VarI.a(0);
            return this;
        } catch (y6 e16) {
            throw e16;
        } catch (IOException e17) {
            throw new RuntimeException(a("byte array"), e17);
        }
    }

    public a mergeFrom(k8 k8Var) {
        return mergeFrom(k8Var, (Map<b4, Object>) k8Var.getAllFields());
    }

    public a mergeFrom(k8 k8Var, Map<b4, Object> map) {
        if (k8Var.getDescriptorForType() == getDescriptorForType()) {
            for (Map.Entry<b4, Object> entry : map.entrySet()) {
                b4 key = entry.getKey();
                if (key.l1()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        addRepeatedField(key, it.next());
                    }
                } else if (key.f26530m.f26475d == z3.MESSAGE) {
                    k8 k8Var2 = (k8) getField(key);
                    if (k8Var2 == k8Var2.getDefaultInstanceForType()) {
                        setField(key, entry.getValue());
                    } else {
                        setField(key, k8Var2.newBuilderForType().mergeFrom(k8Var2).mergeFrom((k8) entry.getValue()).build());
                    }
                } else {
                    setField(key, entry.getValue());
                }
            }
            m66mergeUnknownFields(k8Var.getUnknownFields());
            return this;
        }
        throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
    }

    @Override // com.google.protobuf.n8
    public a mergeFrom(d0 d0Var, t4 t4Var) {
        int iF;
        d0Var.getClass();
        wa unknownFields = getUnknownFields();
        sa saVarB = wa.b();
        saVarB.f(unknownFields);
        do {
            iF = d0Var.F();
            if (iF == 0) {
                break;
            }
        } while (w8.c(d0Var, saVarB, t4Var, getDescriptorForType(), new s8(this), iF));
        setUnknownFields(saVarB.build());
        return this;
    }

    @Override // com.google.protobuf.e, com.google.protobuf.j8
    public a mergeFrom(y yVar) {
        return (a) super.mergeFrom(yVar);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo15mergeFrom(y yVar, t4 t4Var) {
        return (a) super.mo15mergeFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo18mergeFrom(byte[] bArr) {
        return (a) super.mo18mergeFrom(bArr);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo19mergeFrom(byte[] bArr, t4 t4Var) {
        return (a) super.mo19mergeFrom(bArr, t4Var);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo16mergeFrom(InputStream inputStream) {
        return (a) super.mo16mergeFrom(inputStream);
    }

    @Override // com.google.protobuf.e
    /* renamed from: mergeFrom */
    public a mo17mergeFrom(InputStream inputStream, t4 t4Var) {
        return (a) super.mo17mergeFrom(inputStream, t4Var);
    }
}
