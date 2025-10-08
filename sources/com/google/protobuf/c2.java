package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class c2 extends l6 implements r8 {

    /* renamed from: u, reason: collision with root package name */
    public static final c2 f26567u = new c2();

    /* renamed from: v, reason: collision with root package name */
    public static final e9 f26568v = new a2();

    /* renamed from: d, reason: collision with root package name */
    public int f26569d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f26570e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f26571f;

    /* renamed from: g, reason: collision with root package name */
    public g7 f26572g;

    /* renamed from: h, reason: collision with root package name */
    public t6 f26573h;

    /* renamed from: i, reason: collision with root package name */
    public t6 f26574i;

    /* renamed from: m, reason: collision with root package name */
    public List f26575m;

    /* renamed from: n, reason: collision with root package name */
    public List f26576n;

    /* renamed from: o, reason: collision with root package name */
    public List f26577o;

    /* renamed from: p, reason: collision with root package name */
    public List f26578p;

    /* renamed from: q, reason: collision with root package name */
    public g2 f26579q;

    /* renamed from: r, reason: collision with root package name */
    public i3 f26580r;

    /* renamed from: s, reason: collision with root package name */
    public volatile Object f26581s;

    /* renamed from: t, reason: collision with root package name */
    public byte f26582t;

    public c2(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26582t = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return super.equals(obj);
        }
        c2 c2Var = (c2) obj;
        int i16 = this.f26569d;
        if (((i16 & 1) != 0) != ((c2Var.f26569d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !getName().equals(c2Var.getName())) {
            return false;
        }
        int i17 = this.f26569d;
        if (((i17 & 2) != 0) != ((c2Var.f26569d & 2) != 0)) {
            return false;
        }
        if ((((i17 & 2) != 0) && !g().equals(c2Var.g())) || !this.f26572g.equals(c2Var.f26572g)) {
            return false;
        }
        if (!((m6) this.f26573h).equals(c2Var.f26573h)) {
            return false;
        }
        if (!((m6) this.f26574i).equals(c2Var.f26574i) || !this.f26575m.equals(c2Var.f26575m) || !this.f26576n.equals(c2Var.f26576n) || !this.f26577o.equals(c2Var.f26577o) || !this.f26578p.equals(c2Var.f26578p) || j() != c2Var.j()) {
            return false;
        }
        if (j() && !f().equals(c2Var.f())) {
            return false;
        }
        int i18 = this.f26569d;
        if (((i18 & 8) != 0) != ((c2Var.f26569d & 8) != 0)) {
            return false;
        }
        if (((i18 & 8) != 0) && !h().equals(c2Var.h())) {
            return false;
        }
        int i19 = this.f26569d;
        if (((i19 & 16) != 0) != ((c2Var.f26569d & 16) != 0)) {
            return false;
        }
        return (!((i19 & 16) != 0) || i().equals(c2Var.i())) && this.unknownFields.equals(c2Var.unknownFields);
    }

    public g2 f() {
        g2 g2Var = this.f26579q;
        return g2Var == null ? g2.E : g2Var;
    }

    public String g() {
        Object obj = this.f26571f;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26571f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26567u;
    }

    public String getName() {
        Object obj = this.f26570e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26570e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        t6 t6Var;
        t6 t6Var2;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int i17 = 0;
        int iComputeStringSize = (this.f26569d & 1) != 0 ? l6.computeStringSize(1, this.f26570e) + 0 : 0;
        if ((this.f26569d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f26571f);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i18 = 0; i18 < this.f26572g.size(); i18++) {
            iComputeStringSizeNoTag += l6.computeStringSizeNoTag(this.f26572g.getRaw(i18));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (this.f26572g.size() * 1);
        for (int i19 = 0; i19 < this.f26575m.size(); i19++) {
            size += k0.n(4, (o8) this.f26575m.get(i19));
        }
        for (int i26 = 0; i26 < this.f26576n.size(); i26++) {
            size += k0.n(5, (o8) this.f26576n.get(i26));
        }
        for (int i27 = 0; i27 < this.f26577o.size(); i27++) {
            size += k0.n(6, (o8) this.f26577o.get(i27));
        }
        for (int i28 = 0; i28 < this.f26578p.size(); i28++) {
            size += k0.n(7, (o8) this.f26578p.get(i28));
        }
        if ((this.f26569d & 4) != 0) {
            size += k0.n(8, f());
        }
        if ((this.f26569d & 8) != 0) {
            size += k0.n(9, h());
        }
        int i29 = 0;
        int iL = 0;
        while (true) {
            t6Var = this.f26573h;
            if (i29 >= ((m6) t6Var).f26945f) {
                break;
            }
            iL += k0.l(((m6) t6Var).h(i29));
            i29++;
        }
        int i36 = size + iL + (((m6) t6Var).f26945f * 1);
        int iL2 = 0;
        while (true) {
            t6Var2 = this.f26574i;
            if (i17 >= ((m6) t6Var2).f26945f) {
                break;
            }
            iL2 += k0.l(((m6) t6Var2).h(i17));
            i17++;
        }
        int iComputeStringSize2 = i36 + iL2 + (((m6) t6Var2).f26945f * 1);
        if ((this.f26569d & 16) != 0) {
            iComputeStringSize2 += l6.computeStringSize(12, this.f26581s);
        }
        int serializedSize = iComputeStringSize2 + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public i3 h() {
        i3 i3Var = this.f26580r;
        return i3Var == null ? i3.f26803f : i3Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f26998a.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26569d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if ((this.f26569d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + g().hashCode();
        }
        if (this.f26572g.size() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f26572g.hashCode();
        }
        t6 t6Var = this.f26573h;
        if (((m6) t6Var).f26945f > 0) {
            iHashCode = (((iHashCode * 37) + 10) * 53) + ((m6) t6Var).hashCode();
        }
        t6 t6Var2 = this.f26574i;
        if (((m6) t6Var2).f26945f > 0) {
            iHashCode = (((iHashCode * 37) + 11) * 53) + ((m6) t6Var2).hashCode();
        }
        if (this.f26575m.size() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f26575m.hashCode();
        }
        if (this.f26576n.size() > 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + this.f26576n.hashCode();
        }
        if (this.f26577o.size() > 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + this.f26577o.hashCode();
        }
        if (this.f26578p.size() > 0) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + this.f26578p.hashCode();
        }
        if (j()) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + f().hashCode();
        }
        if ((this.f26569d & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + h().hashCode();
        }
        if ((this.f26569d & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 12) * 53) + i().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public String i() {
        Object obj = this.f26581s;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26581s = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f26999b;
        j6Var.c(c2.class, b2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26582t;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26575m.size(); i16++) {
            if (!((x0) this.f26575m.get(i16)).isInitialized()) {
                this.f26582t = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f26576n.size(); i17++) {
            if (!((d1) this.f26576n.get(i17)).isInitialized()) {
                this.f26582t = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f26577o.size(); i18++) {
            if (!((z2) this.f26577o.get(i18)).isInitialized()) {
                this.f26582t = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < this.f26578p.size(); i19++) {
            if (!((u1) this.f26578p.get(i19)).isInitialized()) {
                this.f26582t = (byte) 0;
                return false;
            }
        }
        if (!j() || f().isInitialized()) {
            this.f26582t = (byte) 1;
            return true;
        }
        this.f26582t = (byte) 0;
        return false;
    }

    public boolean j() {
        return (this.f26569d & 4) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public b2 toBuilder() {
        if (this == f26567u) {
            return new b2(null);
        }
        b2 b2Var = new b2(null);
        b2Var.i(this);
        return b2Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26567u.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new c2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26569d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26570e);
        }
        if ((this.f26569d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f26571f);
        }
        int i16 = 0;
        for (int i17 = 0; i17 < this.f26572g.size(); i17++) {
            l6.writeString(k0Var, 3, this.f26572g.getRaw(i17));
        }
        for (int i18 = 0; i18 < this.f26575m.size(); i18++) {
            k0Var.J(4, (o8) this.f26575m.get(i18));
        }
        for (int i19 = 0; i19 < this.f26576n.size(); i19++) {
            k0Var.J(5, (o8) this.f26576n.get(i19));
        }
        for (int i26 = 0; i26 < this.f26577o.size(); i26++) {
            k0Var.J(6, (o8) this.f26577o.get(i26));
        }
        for (int i27 = 0; i27 < this.f26578p.size(); i27++) {
            k0Var.J(7, (o8) this.f26578p.get(i27));
        }
        if ((this.f26569d & 4) != 0) {
            k0Var.J(8, f());
        }
        if ((this.f26569d & 8) != 0) {
            k0Var.J(9, h());
        }
        int i28 = 0;
        while (true) {
            t6 t6Var = this.f26573h;
            if (i28 >= ((m6) t6Var).f26945f) {
                break;
            }
            k0Var.H(10, ((m6) t6Var).h(i28));
            i28++;
        }
        while (true) {
            t6 t6Var2 = this.f26574i;
            if (i16 >= ((m6) t6Var2).f26945f) {
                break;
            }
            k0Var.H(11, ((m6) t6Var2).h(i16));
            i16++;
        }
        if ((this.f26569d & 16) != 0) {
            l6.writeString(k0Var, 12, this.f26581s);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26567u;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26567u.toBuilder();
    }

    public c2() {
        this.f26582t = (byte) -1;
        this.f26570e = "";
        this.f26571f = "";
        this.f26572g = f7.f26702f;
        this.f26573h = l6.emptyIntList();
        this.f26574i = l6.emptyIntList();
        this.f26575m = Collections.emptyList();
        this.f26576n = Collections.emptyList();
        this.f26577o = Collections.emptyList();
        this.f26578p = Collections.emptyList();
        this.f26581s = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new b2(r5Var, null);
    }
}
