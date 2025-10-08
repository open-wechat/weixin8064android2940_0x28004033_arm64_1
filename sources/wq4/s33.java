package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s33 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public au f409560d;

    /* renamed from: e, reason: collision with root package name */
    public String f409561e;

    /* renamed from: f, reason: collision with root package name */
    public String f409562f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f409563g;

    /* renamed from: h, reason: collision with root package name */
    public int f409564h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s33)) {
            return false;
        }
        s33 s33Var = (s33) fVar;
        return oy0.f.a(this.f409560d, s33Var.f409560d) && oy0.f.a(this.f409561e, s33Var.f409561e) && oy0.f.a(this.f409562f, s33Var.f409562f) && oy0.f.a(Boolean.valueOf(this.f409563g), Boolean.valueOf(s33Var.f409563g)) && oy0.f.a(Integer.valueOf(this.f409564h), Integer.valueOf(s33Var.f409564h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            au auVar = this.f409560d;
            if (auVar != null) {
                aVar.i(1, auVar.computeSize());
                this.f409560d.writeFields(aVar);
            }
            String str = this.f409561e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409562f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f409563g);
            aVar.e(5, this.f409564h);
            return 0;
        }
        if (i16 == 1) {
            au auVar2 = this.f409560d;
            int i17 = auVar2 != null ? 0 + gl5.a.i(1, auVar2.computeSize()) : 0;
            String str3 = this.f409561e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f409562f;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.a(4, this.f409563g) + gl5.a.e(5, this.f409564h);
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
        s33 s33Var = (s33) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                au auVar3 = new au();
                if (bArr != null && bArr.length > 0) {
                    auVar3.parseFrom(bArr);
                }
                s33Var.f409560d = auVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            s33Var.f409561e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s33Var.f409562f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            s33Var.f409563g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        s33Var.f409564h = aVar3.g(iIntValue);
        return 0;
    }
}
