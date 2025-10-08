package com.google.protobuf;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class wa implements o8 {

    /* renamed from: e */
    public static final wa f27267e = new wa(Collections.emptyMap(), Collections.emptyMap());

    /* renamed from: d */
    public final Map f27268d;

    static {
        new va();
    }

    public wa(Map map, Map map2) {
        this.f27268d = map;
    }

    public static sa b() {
        sa saVar = new sa();
        saVar.f27118d = Collections.emptyMap();
        saVar.f27119e = 0;
        saVar.f27120f = null;
        return saVar;
    }

    public int a() {
        int i16 = 0;
        for (Map.Entry entry : this.f27268d.entrySet()) {
            ua uaVar = (ua) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = uaVar.f27205d.iterator();
            int iP = 0;
            while (it.hasNext()) {
                iP += (k0.p(1) * 2) + k0.q(2, iIntValue) + k0.c(3, (y) it.next());
            }
            i16 += iP;
        }
        return i16;
    }

    public void c(k0 k0Var) {
        for (Map.Entry entry : this.f27268d.entrySet()) {
            ua uaVar = (ua) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = uaVar.f27205d.iterator();
            while (it.hasNext()) {
                k0Var.N(iIntValue, (y) it.next());
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wa) {
            if (this.f27268d.equals(((wa) obj).f27268d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27267e;
    }

    @Override // com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = 0;
        for (Map.Entry entry : this.f27268d.entrySet()) {
            ua uaVar = (ua) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = uaVar.f27202a.iterator();
            int iP = 0;
            while (it.hasNext()) {
                iP += k0.s(iIntValue, ((Long) it.next()).longValue());
            }
            Iterator it5 = uaVar.f27203b.iterator();
            while (it5.hasNext()) {
                iP += k0.g(iIntValue, ((Integer) it5.next()).intValue());
            }
            Iterator it6 = uaVar.f27204c.iterator();
            while (it6.hasNext()) {
                iP += k0.h(iIntValue, ((Long) it6.next()).longValue());
            }
            Iterator it7 = uaVar.f27205d.iterator();
            while (it7.hasNext()) {
                iP += k0.c(iIntValue, (y) it7.next());
            }
            Iterator it8 = uaVar.f27206e.iterator();
            while (it8.hasNext()) {
                iP += (k0.p(iIntValue) * 2) + ((wa) it8.next()).getSerializedSize();
            }
            i16 += iP;
        }
        return i16;
    }

    public int hashCode() {
        return this.f27268d.hashCode();
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return b();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 toBuilder() {
        sa saVarB = b();
        saVarB.f(this);
        return saVarB;
    }

    @Override // com.google.protobuf.o8
    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = k0.f26862b;
            h0 h0Var = new h0(bArr, 0, serializedSize);
            writeTo(h0Var);
            if (h0Var.v() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e16) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e16);
        }
    }

    public String toString() {
        Logger logger = ia.f26817a;
        ga.f26759b.getClass();
        try {
            StringBuilder sb6 = new StringBuilder();
            ga.d(this, new ha(sb6, false, null));
            return sb6.toString();
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }

    @Override // com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        for (Map.Entry entry : this.f27268d.entrySet()) {
            ua uaVar = (ua) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = uaVar.f27202a.iterator();
            while (it.hasNext()) {
                k0Var.T(iIntValue, ((Long) it.next()).longValue());
            }
            Iterator it5 = uaVar.f27203b.iterator();
            while (it5.hasNext()) {
                k0Var.C(iIntValue, ((Integer) it5.next()).intValue());
            }
            Iterator it6 = uaVar.f27204c.iterator();
            while (it6.hasNext()) {
                k0Var.E(iIntValue, ((Long) it6.next()).longValue());
            }
            Iterator it7 = uaVar.f27205d.iterator();
            while (it7.hasNext()) {
                k0Var.z(iIntValue, (y) it7.next());
            }
            for (wa waVar : uaVar.f27206e) {
                k0Var.Q(iIntValue, 3);
                waVar.writeTo(k0Var);
                k0Var.Q(iIntValue, 4);
            }
        }
    }
}
