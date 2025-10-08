package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class x0 extends l6 implements r8 {

    /* renamed from: s */
    public static final x0 f27269s = new x0();

    /* renamed from: t */
    public static final e9 f27270t = new p0();

    /* renamed from: d */
    public int f27271d;

    /* renamed from: e */
    public volatile Object f27272e;

    /* renamed from: f */
    public List f27273f;

    /* renamed from: g */
    public List f27274g;

    /* renamed from: h */
    public List f27275h;

    /* renamed from: i */
    public List f27276i;

    /* renamed from: m */
    public List f27277m;

    /* renamed from: n */
    public List f27278n;

    /* renamed from: o */
    public j2 f27279o;

    /* renamed from: p */
    public List f27280p;

    /* renamed from: q */
    public g7 f27281q;

    /* renamed from: r */
    public byte f27282r;

    public x0(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27282r = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return super.equals(obj);
        }
        x0 x0Var = (x0) obj;
        int i16 = this.f27271d;
        if (((i16 & 1) != 0) != ((x0Var.f27271d & 1) != 0)) {
            return false;
        }
        if ((!((i16 & 1) != 0) || getName().equals(x0Var.getName())) && this.f27273f.equals(x0Var.f27273f) && this.f27274g.equals(x0Var.f27274g) && this.f27275h.equals(x0Var.f27275h) && this.f27276i.equals(x0Var.f27276i) && this.f27277m.equals(x0Var.f27277m) && this.f27278n.equals(x0Var.f27278n) && h() == x0Var.h()) {
            return (!h() || g().equals(x0Var.g())) && this.f27280p.equals(x0Var.f27280p) && this.f27281q.equals(x0Var.f27281q) && this.unknownFields.equals(x0Var.unknownFields);
        }
        return false;
    }

    public int f() {
        return this.f27278n.size();
    }

    public j2 g() {
        j2 j2Var = this.f27279o;
        return j2Var == null ? j2.f26839o : j2Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27269s;
    }

    public String getName() {
        Object obj = this.f27272e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f27272e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f27271d & 1) != 0 ? l6.computeStringSize(1, this.f27272e) + 0 : 0;
        for (int i17 = 0; i17 < this.f27273f.size(); i17++) {
            iComputeStringSize += k0.n(2, (o8) this.f27273f.get(i17));
        }
        for (int i18 = 0; i18 < this.f27275h.size(); i18++) {
            iComputeStringSize += k0.n(3, (o8) this.f27275h.get(i18));
        }
        for (int i19 = 0; i19 < this.f27276i.size(); i19++) {
            iComputeStringSize += k0.n(4, (o8) this.f27276i.get(i19));
        }
        for (int i26 = 0; i26 < this.f27277m.size(); i26++) {
            iComputeStringSize += k0.n(5, (o8) this.f27277m.get(i26));
        }
        for (int i27 = 0; i27 < this.f27274g.size(); i27++) {
            iComputeStringSize += k0.n(6, (o8) this.f27274g.get(i27));
        }
        if ((this.f27271d & 2) != 0) {
            iComputeStringSize += k0.n(7, g());
        }
        for (int i28 = 0; i28 < this.f27278n.size(); i28++) {
            iComputeStringSize += k0.n(8, (o8) this.f27278n.get(i28));
        }
        for (int i29 = 0; i29 < this.f27280p.size(); i29++) {
            iComputeStringSize += k0.n(9, (o8) this.f27280p.get(i29));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i36 = 0; i36 < this.f27281q.size(); i36++) {
            iComputeStringSizeNoTag += l6.computeStringSizeNoTag(this.f27281q.getRaw(i36));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (this.f27281q.size() * 1) + this.unknownFields.getSerializedSize();
        this.memoizedSize = size;
        return size;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return (this.f27271d & 2) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27000c.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27271d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if (this.f27273f.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f27273f.hashCode();
        }
        if (this.f27274g.size() > 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + this.f27274g.hashCode();
        }
        if (this.f27275h.size() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f27275h.hashCode();
        }
        if (this.f27276i.size() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f27276i.hashCode();
        }
        if (this.f27277m.size() > 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + this.f27277m.hashCode();
        }
        if (f() > 0) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + this.f27278n.hashCode();
        }
        if (h()) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + g().hashCode();
        }
        if (this.f27280p.size() > 0) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + this.f27280p.hashCode();
        }
        if (this.f27281q.size() > 0) {
            iHashCode = (((iHashCode * 37) + 10) * 53) + this.f27281q.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i */
    public q0 toBuilder() {
        if (this == f27269s) {
            return new q0(null);
        }
        q0 q0Var = new q0(null);
        q0Var.l(this);
        return q0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27001d;
        j6Var.c(x0.class, q0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27282r;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f27273f.size(); i16++) {
            if (!((u1) this.f27273f.get(i16)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f27274g.size(); i17++) {
            if (!((u1) this.f27274g.get(i17)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f27275h.size(); i18++) {
            if (!((x0) this.f27275h.get(i18)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < this.f27276i.size(); i19++) {
            if (!((d1) this.f27276i.get(i19)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        for (int i26 = 0; i26 < this.f27277m.size(); i26++) {
            if (!((t0) this.f27277m.get(i26)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        for (int i27 = 0; i27 < f(); i27++) {
            if (!((t2) this.f27278n.get(i27)).isInitialized()) {
                this.f27282r = (byte) 0;
                return false;
            }
        }
        if (!h() || g().isInitialized()) {
            this.f27282r = (byte) 1;
            return true;
        }
        this.f27282r = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27269s.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new x0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27271d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f27272e);
        }
        for (int i16 = 0; i16 < this.f27273f.size(); i16++) {
            k0Var.J(2, (o8) this.f27273f.get(i16));
        }
        for (int i17 = 0; i17 < this.f27275h.size(); i17++) {
            k0Var.J(3, (o8) this.f27275h.get(i17));
        }
        for (int i18 = 0; i18 < this.f27276i.size(); i18++) {
            k0Var.J(4, (o8) this.f27276i.get(i18));
        }
        for (int i19 = 0; i19 < this.f27277m.size(); i19++) {
            k0Var.J(5, (o8) this.f27277m.get(i19));
        }
        for (int i26 = 0; i26 < this.f27274g.size(); i26++) {
            k0Var.J(6, (o8) this.f27274g.get(i26));
        }
        if ((this.f27271d & 2) != 0) {
            k0Var.J(7, g());
        }
        for (int i27 = 0; i27 < this.f27278n.size(); i27++) {
            k0Var.J(8, (o8) this.f27278n.get(i27));
        }
        for (int i28 = 0; i28 < this.f27280p.size(); i28++) {
            k0Var.J(9, (o8) this.f27280p.get(i28));
        }
        for (int i29 = 0; i29 < this.f27281q.size(); i29++) {
            l6.writeString(k0Var, 10, this.f27281q.getRaw(i29));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27269s;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27269s.toBuilder();
    }

    public x0() {
        this.f27282r = (byte) -1;
        this.f27272e = "";
        this.f27273f = Collections.emptyList();
        this.f27274g = Collections.emptyList();
        this.f27275h = Collections.emptyList();
        this.f27276i = Collections.emptyList();
        this.f27277m = Collections.emptyList();
        this.f27278n = Collections.emptyList();
        this.f27280p = Collections.emptyList();
        this.f27281q = f7.f26702f;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new q0(r5Var, null);
    }
}
