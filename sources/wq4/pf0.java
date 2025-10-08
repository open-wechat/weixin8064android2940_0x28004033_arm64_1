package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f407332d;

    /* renamed from: e */
    public int f407333e;

    /* renamed from: f */
    public int f407334f;

    /* renamed from: g */
    public String f407335g;

    /* renamed from: h */
    public String f407336h;

    /* renamed from: i */
    public qf0 f407337i;

    static {
        new pf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public pf0 parseFrom(byte[] bArr) {
        return (pf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pf0)) {
            return false;
        }
        pf0 pf0Var = (pf0) fVar;
        return oy0.f.a(this.f407332d, pf0Var.f407332d) && oy0.f.a(Integer.valueOf(this.f407333e), Integer.valueOf(pf0Var.f407333e)) && oy0.f.a(Integer.valueOf(this.f407334f), Integer.valueOf(pf0Var.f407334f)) && oy0.f.a(this.f407335g, pf0Var.f407335g) && oy0.f.a(this.f407336h, pf0Var.f407336h) && oy0.f.a(this.f407337i, pf0Var.f407337i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407332d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f407333e);
            aVar.e(3, this.f407334f);
            String str2 = this.f407335g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f407336h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            qf0 qf0Var = this.f407337i;
            if (qf0Var != null) {
                aVar.i(6, qf0Var.computeSize());
                this.f407337i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f407332d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f407333e) + gl5.a.e(3, this.f407334f);
            String str5 = this.f407335g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f407336h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            qf0 qf0Var2 = this.f407337i;
            return qf0Var2 != null ? iJ + gl5.a.i(6, qf0Var2.computeSize()) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f407332d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f407333e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f407334f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f407335g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f407336h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qf0 qf0Var3 = new qf0();
                    if (bArr != null && bArr.length > 0) {
                        qf0Var3.parseFrom(bArr);
                    }
                    this.f407337i = qf0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
