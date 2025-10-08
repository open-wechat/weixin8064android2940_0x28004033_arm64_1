package com.google.protobuf;

/* loaded from: classes14.dex */
public class ub extends Enum {

    /* renamed from: f */
    public static final ub f27207f;

    /* renamed from: g */
    public static final ub f27208g;

    /* renamed from: h */
    public static final ub f27209h;

    /* renamed from: i */
    public static final ub f27210i;

    /* renamed from: m */
    public static final ub f27211m;

    /* renamed from: n */
    public static final /* synthetic */ ub[] f27212n;

    /* renamed from: d */
    public final vb f27213d;

    /* renamed from: e */
    public final int f27214e;
    ub EF0;
    ub EF1;
    ub EF2;

    static {
        ub ubVar = new ub("DOUBLE", 0, vb.DOUBLE, 1);
        ub ubVar2 = new ub("FLOAT", 1, vb.FLOAT, 5);
        vb vbVar = vb.LONG;
        ub ubVar3 = new ub("INT64", 2, vbVar, 0);
        final int i16 = 3;
        ub ubVar4 = new ub("UINT64", 3, vbVar, 0);
        vb vbVar2 = vb.INT;
        ub ubVar5 = new ub("INT32", 4, vbVar2, 0);
        ub ubVar6 = new ub("FIXED64", 5, vbVar, 1);
        ub ubVar7 = new ub("FIXED32", 6, vbVar2, 5);
        ub ubVar8 = new ub("BOOL", 7, vb.BOOLEAN, 0);
        qb qbVar = new qb("STRING", 8, vb.STRING, 2);
        f27207f = qbVar;
        final vb vbVar3 = vb.MESSAGE;
        final String str = "GROUP";
        final int i17 = 9;
        ub ubVar9 = new ub(str, i17, vbVar3, i16) { // from class: com.google.protobuf.rb
            @Override // com.google.protobuf.ub
            public boolean h() {
                return false;
            }
        };
        f27208g = ubVar9;
        final String str2 = "MESSAGE";
        final int i18 = 10;
        final int i19 = 2;
        ub ubVar10 = new ub(str2, i18, vbVar3, i19) { // from class: com.google.protobuf.sb
            @Override // com.google.protobuf.ub
            public boolean h() {
                return false;
            }
        };
        f27209h = ubVar10;
        final vb vbVar4 = vb.BYTE_STRING;
        final String str3 = "BYTES";
        final int i26 = 11;
        ub ubVar11 = new ub(str3, i26, vbVar4, i19) { // from class: com.google.protobuf.tb
            @Override // com.google.protobuf.ub
            public boolean h() {
                return false;
            }
        };
        f27210i = ubVar11;
        ub ubVar12 = new ub("UINT32", 12, vbVar2, 0);
        ub ubVar13 = new ub("ENUM", 13, vb.ENUM, 0);
        f27211m = ubVar13;
        f27212n = new ub[]{ubVar, ubVar2, ubVar3, ubVar4, ubVar5, ubVar6, ubVar7, ubVar8, qbVar, ubVar9, ubVar10, ubVar11, ubVar12, ubVar13, new ub("SFIXED32", 14, vbVar2, 5), new ub("SFIXED64", 15, vbVar, 1), new ub("SINT32", 16, vbVar2, 0), new ub("SINT64", 17, vbVar, 0)};
    }

    public ub(String str, int i16, vb vbVar, int i17) {
        super(str, i16);
        this.f27213d = vbVar;
        this.f27214e = i17;
    }

    public static ub valueOf(String str) {
        return (ub) Enum.valueOf(ub.class, str);
    }

    public static ub[] values() {
        return (ub[]) f27212n.clone();
    }

    public boolean h() {
        return !(this instanceof qb);
    }
}
