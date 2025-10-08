package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ow5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406854d;

    /* renamed from: e, reason: collision with root package name */
    public String f406855e;

    /* renamed from: f, reason: collision with root package name */
    public int f406856f;

    /* renamed from: g, reason: collision with root package name */
    public String f406857g;

    /* renamed from: h, reason: collision with root package name */
    public String f406858h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f406859i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ow5)) {
            return false;
        }
        ow5 ow5Var = (ow5) fVar;
        return oy0.f.a(this.f406854d, ow5Var.f406854d) && oy0.f.a(this.f406855e, ow5Var.f406855e) && oy0.f.a(Integer.valueOf(this.f406856f), Integer.valueOf(ow5Var.f406856f)) && oy0.f.a(this.f406857g, ow5Var.f406857g) && oy0.f.a(this.f406858h, ow5Var.f406858h) && oy0.f.a(this.f406859i, ow5Var.f406859i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406854d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406855e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f406856f);
            String str3 = this.f406857g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f406858h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.g(6, 8, this.f406859i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f406854d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f406855e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f406856f);
            String str7 = this.f406857g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f406858h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.g(6, 8, this.f406859i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406859i.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ow5 ow5Var = (ow5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ow5Var.f406854d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ow5Var.f406855e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ow5Var.f406856f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ow5Var.f406857g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ow5Var.f406858h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    pw5 pw5Var = new pw5();
                    if (bArr2 != null && bArr2.length > 0) {
                        pw5Var.parseFrom(bArr2);
                    }
                    ow5Var.f406859i.add(pw5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
