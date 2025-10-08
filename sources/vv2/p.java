package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386663d;

    /* renamed from: e */
    public int f386664e;

    /* renamed from: f */
    public c f386665f;

    /* renamed from: g */
    public f5 f386666g;

    /* renamed from: h */
    public int f386667h;

    /* renamed from: i */
    public String f386668i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f386663d, pVar.f386663d) && oy0.f.a(Integer.valueOf(this.f386664e), Integer.valueOf(pVar.f386664e)) && oy0.f.a(this.f386665f, pVar.f386665f) && oy0.f.a(this.f386666g, pVar.f386666g) && oy0.f.a(Integer.valueOf(this.f386667h), Integer.valueOf(pVar.f386667h)) && oy0.f.a(this.f386668i, pVar.f386668i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386663d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f386664e);
            c cVar = this.f386665f;
            if (cVar != null) {
                aVar.i(3, cVar.computeSize());
                this.f386665f.writeFields(aVar);
            }
            f5 f5Var = this.f386666g;
            if (f5Var != null) {
                aVar.i(4, f5Var.computeSize());
                this.f386666g.writeFields(aVar);
            }
            aVar.e(5, this.f386667h);
            String str2 = this.f386668i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f386663d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f386664e);
            c cVar2 = this.f386665f;
            if (cVar2 != null) {
                iJ += gl5.a.i(3, cVar2.computeSize());
            }
            f5 f5Var2 = this.f386666g;
            if (f5Var2 != null) {
                iJ += gl5.a.i(4, f5Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(5, this.f386667h);
            String str4 = this.f386668i;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pVar.f386663d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pVar.f386664e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c cVar3 = new c();
                    if (bArr != null && bArr.length > 0) {
                        cVar3.parseFrom(bArr);
                    }
                    pVar.f386665f = cVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    f5 f5Var3 = new f5();
                    if (bArr2 != null && bArr2.length > 0) {
                        f5Var3.parseFrom(bArr2);
                    }
                    pVar.f386666g = f5Var3;
                }
                return 0;
            case 5:
                pVar.f386667h = aVar3.g(iIntValue);
                return 0;
            case 6:
                pVar.f386668i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
