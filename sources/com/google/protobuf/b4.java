package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class b4 extends e4 implements Comparable, a5 {

    /* renamed from: s */
    public static final ub[] f26523s = ub.values();

    /* renamed from: d */
    public final int f26524d;

    /* renamed from: e */
    public final u1 f26525e;

    /* renamed from: f */
    public final String f26526f;

    /* renamed from: g */
    public final d4 f26527g;

    /* renamed from: h */
    public final r3 f26528h;

    /* renamed from: i */
    public final boolean f26529i;

    /* renamed from: m */
    public a4 f26530m;

    /* renamed from: n */
    public r3 f26531n;

    /* renamed from: o */
    public r3 f26532o;

    /* renamed from: p */
    public final g4 f26533p;

    /* renamed from: q */
    public x3 f26534q;

    /* renamed from: r */
    public Object f26535r;

    static {
        if (a4.values().length != t1.values().length) {
            throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
        }
    }

    public b4(u1 u1Var, d4 d4Var, r3 r3Var, int i16, boolean z16, q3 q3Var) throws w3 {
        super(null);
        this.f26524d = i16;
        this.f26525e = u1Var;
        this.f26526f = i4.a(d4Var, r3Var, u1Var.getName());
        this.f26527g = d4Var;
        if (u1Var.m()) {
            u1Var.h();
        } else {
            String name = u1Var.getName();
            int length = name.length();
            new StringBuilder(length);
            boolean z17 = false;
            for (int i17 = 0; i17 < length; i17++) {
                if (name.charAt(i17) == '_') {
                    z17 = true;
                } else if (z17) {
                    z17 = false;
                }
            }
        }
        if (u1Var.p()) {
            this.f26530m = a4.values()[(t1.a(u1Var.f27181h) == null ? t1.TYPE_DOUBLE : r11).f27149d - 1];
        }
        this.f26529i = u1Var.f27188r;
        if (this.f26525e.f27179f <= 0) {
            throw new w3(this, "Field numbers must be positive integers.");
        }
        if (z16) {
            if (!u1Var.l()) {
                throw new w3(this, "FieldDescriptorProto.extendee not set for extension field.");
            }
            this.f26531n = null;
            if (r3Var != null) {
                this.f26528h = r3Var;
            } else {
                this.f26528h = null;
            }
            if (u1Var.n()) {
                throw new w3(this, "FieldDescriptorProto.oneof_index set for extension field.");
            }
            this.f26533p = null;
        } else {
            if (u1Var.l()) {
                throw new w3(this, "FieldDescriptorProto.extendee set for non-extension field.");
            }
            this.f26531n = r3Var;
            if (u1Var.n()) {
                int i18 = u1Var.f27185o;
                if (i18 < 0 || i18 >= r3Var.f27082d.f()) {
                    String strValueOf = String.valueOf(r3Var.getName());
                    throw new w3(this, strValueOf.length() != 0 ? "FieldDescriptorProto.oneof_index is out of range for type ".concat(strValueOf) : new String("FieldDescriptorProto.oneof_index is out of range for type "));
                }
                g4 g4Var = (g4) r3Var.p().get(u1Var.f27185o);
                this.f26533p = g4Var;
                g4Var.f26748i++;
            } else {
                this.f26533p = null;
            }
            this.f26528h = null;
        }
        d4Var.f26626m.b(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void k(b4 b4Var) {
        u1 u1Var = b4Var.f26525e;
        boolean zL = u1Var.l();
        u3 u3Var = u3.TYPES_ONLY;
        d4 d4Var = b4Var.f26527g;
        if (zL) {
            e4 e4VarE = d4Var.f26626m.e(u1Var.g(), b4Var, u3Var);
            if (!(e4VarE instanceof r3)) {
                String strG = u1Var.g();
                StringBuilder sb6 = new StringBuilder(String.valueOf(strG).length() + 25);
                sb6.append('\"');
                sb6.append(strG);
                sb6.append("\" is not a message type.");
                throw new w3(b4Var, sb6.toString());
            }
            r3 r3Var = (r3) e4VarE;
            b4Var.f26531n = r3Var;
            if (!r3Var.r(u1Var.f27179f)) {
                String str = b4Var.f26531n.f27083e;
                int i16 = u1Var.f27179f;
                StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 55);
                sb7.append('\"');
                sb7.append(str);
                sb7.append("\" does not declare ");
                sb7.append(i16);
                sb7.append(" as an extension number.");
                throw new w3(b4Var, sb7.toString());
            }
        }
        if (u1Var.q()) {
            e4 e4VarE2 = d4Var.f26626m.e(u1Var.j(), b4Var, u3Var);
            if (!u1Var.p()) {
                if (e4VarE2 instanceof r3) {
                    b4Var.f26530m = a4.f26471g;
                } else {
                    if (!(e4VarE2 instanceof x3)) {
                        String strJ = u1Var.j();
                        StringBuilder sb8 = new StringBuilder(String.valueOf(strJ).length() + 17);
                        sb8.append('\"');
                        sb8.append(strJ);
                        sb8.append("\" is not a type.");
                        throw new w3(b4Var, sb8.toString());
                    }
                    b4Var.f26530m = a4.f26473i;
                }
            }
            z3 z3Var = b4Var.f26530m.f26475d;
            if (z3Var == z3.MESSAGE) {
                if (!(e4VarE2 instanceof r3)) {
                    String strJ2 = u1Var.j();
                    StringBuilder sb9 = new StringBuilder(String.valueOf(strJ2).length() + 25);
                    sb9.append('\"');
                    sb9.append(strJ2);
                    sb9.append("\" is not a message type.");
                    throw new w3(b4Var, sb9.toString());
                }
                b4Var.f26532o = (r3) e4VarE2;
                if (u1Var.k()) {
                    throw new w3(b4Var, "Messages can't have default values.");
                }
            } else {
                if (z3Var != z3.ENUM) {
                    throw new w3(b4Var, "Field with primitive type has type_name.");
                }
                if (!(e4VarE2 instanceof x3)) {
                    String strJ3 = u1Var.j();
                    StringBuilder sb10 = new StringBuilder(String.valueOf(strJ3).length() + 23);
                    sb10.append('\"');
                    sb10.append(strJ3);
                    sb10.append("\" is not an enum type.");
                    throw new w3(b4Var, sb10.toString());
                }
                b4Var.f26534q = (x3) e4VarE2;
            }
        } else {
            z3 z3Var2 = b4Var.f26530m.f26475d;
            if (z3Var2 == z3.MESSAGE || z3Var2 == z3.ENUM) {
                throw new w3(b4Var, "Field with message or enum type missing type_name.");
            }
        }
        if (u1Var.i().f27378g && !b4Var.q()) {
            throw new w3(b4Var, "[packed = true] can only be specified for repeated primitive fields.");
        }
        if (u1Var.k()) {
            if (b4Var.l1()) {
                throw new w3(b4Var, "Repeated fields cannot have default values.");
            }
            try {
                switch (b4Var.f26530m.ordinal()) {
                    case 0:
                        if (!u1Var.f().equals("inf")) {
                            if (!u1Var.f().equals("-inf")) {
                                if (!u1Var.f().equals("nan")) {
                                    b4Var.f26535r = Double.valueOf(u1Var.f());
                                    break;
                                } else {
                                    b4Var.f26535r = Double.valueOf(Double.NaN);
                                    break;
                                }
                            } else {
                                b4Var.f26535r = Double.valueOf(Double.NEGATIVE_INFINITY);
                                break;
                            }
                        } else {
                            b4Var.f26535r = Double.valueOf(Double.POSITIVE_INFINITY);
                            break;
                        }
                    case 1:
                        if (!u1Var.f().equals("inf")) {
                            if (!u1Var.f().equals("-inf")) {
                                if (!u1Var.f().equals("nan")) {
                                    b4Var.f26535r = Float.valueOf(u1Var.f());
                                    break;
                                } else {
                                    b4Var.f26535r = Float.valueOf(Float.NaN);
                                    break;
                                }
                            } else {
                                b4Var.f26535r = Float.valueOf(Float.NEGATIVE_INFINITY);
                                break;
                            }
                        } else {
                            b4Var.f26535r = Float.valueOf(Float.POSITIVE_INFINITY);
                            break;
                        }
                    case 2:
                    case 15:
                    case 17:
                        b4Var.f26535r = Long.valueOf(ia.b(u1Var.f(), true, true));
                        break;
                    case 3:
                    case 5:
                        b4Var.f26535r = Long.valueOf(ia.b(u1Var.f(), false, true));
                        break;
                    case 4:
                    case 14:
                    case 16:
                        b4Var.f26535r = Integer.valueOf((int) ia.b(u1Var.f(), true, false));
                        break;
                    case 6:
                    case 12:
                        b4Var.f26535r = Integer.valueOf((int) ia.b(u1Var.f(), false, false));
                        break;
                    case 7:
                        b4Var.f26535r = Boolean.valueOf(u1Var.f());
                        break;
                    case 8:
                        b4Var.f26535r = u1Var.f();
                        break;
                    case 9:
                    case 10:
                        throw new w3(b4Var, "Message type had default value.");
                    case 11:
                        try {
                            b4Var.f26535r = ia.c(u1Var.f());
                            break;
                        } catch (ea e16) {
                            String strValueOf = String.valueOf(e16.getMessage());
                            w3 w3Var = new w3(b4Var, strValueOf.length() != 0 ? "Couldn't parse default value: ".concat(strValueOf) : new String("Couldn't parse default value: "));
                            w3Var.initCause(e16);
                            throw w3Var;
                        }
                    case 13:
                        y3 y3VarK = b4Var.f26534q.k(u1Var.f());
                        b4Var.f26535r = y3VarK;
                        if (y3VarK == null) {
                            String strF = u1Var.f();
                            StringBuilder sb11 = new StringBuilder(String.valueOf(strF).length() + 30);
                            sb11.append("Unknown enum default value: \"");
                            sb11.append(strF);
                            sb11.append('\"');
                            throw new w3(b4Var, sb11.toString());
                        }
                        break;
                }
            } catch (NumberFormatException e17) {
                String strF2 = u1Var.f();
                StringBuilder sb12 = new StringBuilder(String.valueOf(strF2).length() + 33);
                sb12.append("Could not parse default value: \"");
                sb12.append(strF2);
                sb12.append('\"');
                w3 w3Var2 = new w3(b4Var, sb12.toString());
                w3Var2.initCause(e17);
                throw w3Var2;
            }
        } else if (b4Var.l1()) {
            b4Var.f26535r = Collections.emptyList();
        } else {
            int iOrdinal = b4Var.f26530m.f26475d.ordinal();
            if (iOrdinal == 7) {
                b4Var.f26535r = Collections.unmodifiableList(Arrays.asList(b4Var.f26534q.f27291g)).get(0);
            } else if (iOrdinal != 8) {
                b4Var.f26535r = b4Var.f26530m.f26475d.f27402d;
            } else {
                b4Var.f26535r = null;
            }
        }
        if (!b4Var.o()) {
            v3 v3Var = d4Var.f26626m;
            v3Var.getClass();
            s3 s3Var = new s3(b4Var.f26531n, u1Var.f27179f);
            HashMap map = (HashMap) v3Var.f27224d;
            b4 b4Var2 = (b4) map.put(s3Var, b4Var);
            if (b4Var2 != null) {
                map.put(s3Var, b4Var2);
                int i17 = u1Var.f27179f;
                String str2 = b4Var.f26531n.f27083e;
                String name = b4Var2.getName();
                StringBuilder sb13 = new StringBuilder(String.valueOf(str2).length() + 65 + String.valueOf(name).length());
                sb13.append("Field number ");
                sb13.append(i17);
                sb13.append(" has already been used in \"");
                sb13.append(str2);
                sb13.append("\" by field \"");
                sb13.append(name);
                sb13.append("\".");
                throw new w3(b4Var, sb13.toString());
            }
        }
        r3 r3Var2 = b4Var.f26531n;
        if (r3Var2 == null || !r3Var2.q().f26842f) {
            return;
        }
        if (!b4Var.o()) {
            throw new w3(b4Var, "MessageSets cannot have fields, only extensions.");
        }
        s1 s1VarA = s1.a(b4Var.f26525e.f27180g);
        if (s1VarA == null) {
            s1VarA = s1.LABEL_OPTIONAL;
        }
        if (!(s1VarA == s1.LABEL_OPTIONAL) || b4Var.f26530m != a4.f26471g) {
            throw new w3(b4Var, "Extensions of MessageSets must be optional messages.");
        }
    }

    @Override // com.google.protobuf.a5
    public boolean J1() {
        if (!q()) {
            return false;
        }
        c4 c4VarM = this.f26527g.m();
        c4 c4Var = c4.PROTO2;
        u1 u1Var = this.f26525e;
        return c4VarM == c4Var ? u1Var.i().f27378g : !u1Var.i().k() || u1Var.i().f27378g;
    }

    @Override // com.google.protobuf.a5
    public ub K() {
        return f26523s[this.f26530m.ordinal()];
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        b4 b4Var = (b4) obj;
        if (b4Var.f26531n == this.f26531n) {
            return this.f26525e.f27179f - b4Var.f26525e.f27179f;
        }
        throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
    }

    @Override // com.google.protobuf.a5
    public n8 f(n8 n8Var, o8 o8Var) {
        return ((j8) n8Var).mergeFrom((k8) o8Var);
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f26525e.getName();
    }

    @Override // com.google.protobuf.a5
    public int getNumber() {
        return this.f26525e.f27179f;
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f26527g;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f26526f;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f26525e;
    }

    public Object l() {
        if (this.f26530m.f26475d != z3.MESSAGE) {
            return this.f26535r;
        }
        throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
    }

    @Override // com.google.protobuf.a5
    public boolean l1() {
        s1 s1VarA = s1.a(this.f26525e.f27180g);
        if (s1VarA == null) {
            s1VarA = s1.LABEL_OPTIONAL;
        }
        return s1VarA == s1.LABEL_REPEATED;
    }

    public x3 m() {
        if (this.f26530m.f26475d == z3.ENUM) {
            return this.f26534q;
        }
        throw new UnsupportedOperationException(String.format("This field is not of enum type. (%s)", this.f26526f));
    }

    public r3 n() {
        if (this.f26530m.f26475d == z3.MESSAGE) {
            return this.f26532o;
        }
        throw new UnsupportedOperationException(String.format("This field is not of message type. (%s)", this.f26526f));
    }

    public boolean o() {
        return this.f26525e.l();
    }

    public boolean p() {
        return this.f26530m == a4.f26471g && l1() && n().q().f26845i;
    }

    public boolean q() {
        return l1() && K().h();
    }

    public boolean r() {
        s1 s1VarA = s1.a(this.f26525e.f27180g);
        if (s1VarA == null) {
            s1VarA = s1.LABEL_OPTIONAL;
        }
        return s1VarA == s1.LABEL_REQUIRED;
    }

    public boolean s() {
        if (this.f26530m != a4.f26469e) {
            return false;
        }
        if (this.f26531n.q().f26845i) {
            return true;
        }
        d4 d4Var = this.f26527g;
        if (d4Var.m() == c4.PROTO3) {
            return true;
        }
        return d4Var.f26620d.f().f26723m;
    }

    @Override // com.google.protobuf.a5
    public vb s0() {
        return K().f27213d;
    }

    public String toString() {
        return this.f26526f;
    }
}
