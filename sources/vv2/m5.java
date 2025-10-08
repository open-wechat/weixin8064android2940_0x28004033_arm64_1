package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386619d;

    /* renamed from: e, reason: collision with root package name */
    public String f386620e;

    /* renamed from: f, reason: collision with root package name */
    public String f386621f;

    /* renamed from: g, reason: collision with root package name */
    public String f386622g;

    /* renamed from: h, reason: collision with root package name */
    public String f386623h;

    /* renamed from: i, reason: collision with root package name */
    public p3 f386624i;

    /* renamed from: m, reason: collision with root package name */
    public String f386625m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) fVar;
        return oy0.f.a(this.f386619d, m5Var.f386619d) && oy0.f.a(this.f386620e, m5Var.f386620e) && oy0.f.a(this.f386621f, m5Var.f386621f) && oy0.f.a(this.f386622g, m5Var.f386622g) && oy0.f.a(this.f386623h, m5Var.f386623h) && oy0.f.a(this.f386624i, m5Var.f386624i) && oy0.f.a(this.f386625m, m5Var.f386625m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386619d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386620e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386621f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386622g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386623h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            p3 p3Var = this.f386624i;
            if (p3Var != null) {
                aVar.i(6, p3Var.computeSize());
                this.f386624i.writeFields(aVar);
            }
            String str6 = this.f386625m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f386619d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f386620e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f386621f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f386622g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f386623h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            p3 p3Var2 = this.f386624i;
            if (p3Var2 != null) {
                iJ += gl5.a.i(6, p3Var2.computeSize());
            }
            String str12 = this.f386625m;
            return str12 != null ? iJ + gl5.a.j(7, str12) : iJ;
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
        m5 m5Var = (m5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m5Var.f386619d = aVar3.k(iIntValue);
                return 0;
            case 2:
                m5Var.f386620e = aVar3.k(iIntValue);
                return 0;
            case 3:
                m5Var.f386621f = aVar3.k(iIntValue);
                return 0;
            case 4:
                m5Var.f386622g = aVar3.k(iIntValue);
                return 0;
            case 5:
                m5Var.f386623h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p3 p3Var3 = new p3();
                    if (bArr != null && bArr.length > 0) {
                        p3Var3.parseFrom(bArr);
                    }
                    m5Var.f386624i = p3Var3;
                }
                return 0;
            case 7:
                m5Var.f386625m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
