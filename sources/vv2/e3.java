package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386363d;

    /* renamed from: e */
    public String f386364e;

    /* renamed from: f */
    public String f386365f;

    /* renamed from: g */
    public String f386366g;

    /* renamed from: h */
    public s3 f386367h;

    /* renamed from: i */
    public String f386368i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) fVar;
        return oy0.f.a(this.f386363d, e3Var.f386363d) && oy0.f.a(this.f386364e, e3Var.f386364e) && oy0.f.a(this.f386365f, e3Var.f386365f) && oy0.f.a(this.f386366g, e3Var.f386366g) && oy0.f.a(this.f386367h, e3Var.f386367h) && oy0.f.a(this.f386368i, e3Var.f386368i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386363d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386364e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386365f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386366g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            s3 s3Var = this.f386367h;
            if (s3Var != null) {
                aVar.i(5, s3Var.computeSize());
                this.f386367h.writeFields(aVar);
            }
            String str5 = this.f386368i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386363d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f386364e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f386365f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f386366g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            s3 s3Var2 = this.f386367h;
            if (s3Var2 != null) {
                iJ += gl5.a.i(5, s3Var2.computeSize());
            }
            String str10 = this.f386368i;
            return str10 != null ? iJ + gl5.a.j(6, str10) : iJ;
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
        e3 e3Var = (e3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e3Var.f386363d = aVar3.k(iIntValue);
                return 0;
            case 2:
                e3Var.f386364e = aVar3.k(iIntValue);
                return 0;
            case 3:
                e3Var.f386365f = aVar3.k(iIntValue);
                return 0;
            case 4:
                e3Var.f386366g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    s3 s3Var3 = new s3();
                    if (bArr != null && bArr.length > 0) {
                        s3Var3.parseFrom(bArr);
                    }
                    e3Var.f386367h = s3Var3;
                }
                return 0;
            case 6:
                e3Var.f386368i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
