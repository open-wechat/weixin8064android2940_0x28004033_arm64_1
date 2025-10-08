package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386803d;

    /* renamed from: e, reason: collision with root package name */
    public String f386804e;

    /* renamed from: f, reason: collision with root package name */
    public String f386805f;

    /* renamed from: g, reason: collision with root package name */
    public String f386806g;

    /* renamed from: h, reason: collision with root package name */
    public String f386807h;

    /* renamed from: i, reason: collision with root package name */
    public String f386808i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f386809m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f386810n;

    /* renamed from: o, reason: collision with root package name */
    public q3 f386811o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) fVar;
        return oy0.f.a(this.f386803d, u2Var.f386803d) && oy0.f.a(this.f386804e, u2Var.f386804e) && oy0.f.a(this.f386805f, u2Var.f386805f) && oy0.f.a(this.f386806g, u2Var.f386806g) && oy0.f.a(this.f386807h, u2Var.f386807h) && oy0.f.a(this.f386808i, u2Var.f386808i) && oy0.f.a(Boolean.valueOf(this.f386809m), Boolean.valueOf(u2Var.f386809m)) && oy0.f.a(Boolean.valueOf(this.f386810n), Boolean.valueOf(u2Var.f386810n)) && oy0.f.a(this.f386811o, u2Var.f386811o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386803d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386804e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386805f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386806g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386807h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f386808i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.a(7, this.f386809m);
            aVar.a(8, this.f386810n);
            q3 q3Var = this.f386811o;
            if (q3Var != null) {
                aVar.i(9, q3Var.computeSize());
                this.f386811o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f386803d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f386804e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f386805f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f386806g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f386807h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f386808i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            int iA = iJ + gl5.a.a(7, this.f386809m) + gl5.a.a(8, this.f386810n);
            q3 q3Var2 = this.f386811o;
            return q3Var2 != null ? iA + gl5.a.i(9, q3Var2.computeSize()) : iA;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        u2 u2Var = (u2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u2Var.f386803d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u2Var.f386804e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u2Var.f386805f = aVar3.k(iIntValue);
                return 0;
            case 4:
                u2Var.f386806g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u2Var.f386807h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u2Var.f386808i = aVar3.k(iIntValue);
                return 0;
            case 7:
                u2Var.f386809m = aVar3.c(iIntValue);
                return 0;
            case 8:
                u2Var.f386810n = aVar3.c(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q3 q3Var3 = new q3();
                    if (bArr != null && bArr.length > 0) {
                        q3Var3.parseFrom(bArr);
                    }
                    u2Var.f386811o = q3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
