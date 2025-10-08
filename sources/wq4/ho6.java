package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ho6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400935d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f400936e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f400937f;

    /* renamed from: g, reason: collision with root package name */
    public int f400938g;

    /* renamed from: h, reason: collision with root package name */
    public int f400939h;

    /* renamed from: i, reason: collision with root package name */
    public int f400940i;

    /* renamed from: m, reason: collision with root package name */
    public int f400941m;

    /* renamed from: n, reason: collision with root package name */
    public String f400942n;

    /* renamed from: o, reason: collision with root package name */
    public String f400943o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ho6)) {
            return false;
        }
        ho6 ho6Var = (ho6) fVar;
        return oy0.f.a(this.BaseResponse, ho6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400935d), Integer.valueOf(ho6Var.f400935d)) && oy0.f.a(this.f400936e, ho6Var.f400936e) && oy0.f.a(Integer.valueOf(this.f400937f), Integer.valueOf(ho6Var.f400937f)) && oy0.f.a(Integer.valueOf(this.f400938g), Integer.valueOf(ho6Var.f400938g)) && oy0.f.a(Integer.valueOf(this.f400939h), Integer.valueOf(ho6Var.f400939h)) && oy0.f.a(Integer.valueOf(this.f400940i), Integer.valueOf(ho6Var.f400940i)) && oy0.f.a(Integer.valueOf(this.f400941m), Integer.valueOf(ho6Var.f400941m)) && oy0.f.a(this.f400942n, ho6Var.f400942n) && oy0.f.a(this.f400943o, ho6Var.f400943o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400936e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400935d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f400937f);
            aVar.e(5, this.f400938g);
            aVar.e(6, this.f400939h);
            aVar.e(7, this.f400940i);
            aVar.e(8, this.f400941m);
            String str = this.f400942n;
            if (str != null) {
                aVar.j(9, str);
            }
            String str2 = this.f400943o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400935d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f400937f) + gl5.a.e(5, this.f400938g) + gl5.a.e(6, this.f400939h) + gl5.a.e(7, this.f400940i) + gl5.a.e(8, this.f400941m);
            String str3 = this.f400942n;
            if (str3 != null) {
                i17 += gl5.a.j(9, str3);
            }
            String str4 = this.f400943o;
            return str4 != null ? i17 + gl5.a.j(10, str4) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        ho6 ho6Var = (ho6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ho6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ho6Var.f400935d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    eo6 eo6Var = new eo6();
                    if (bArr3 != null && bArr3.length > 0) {
                        eo6Var.parseFrom(bArr3);
                    }
                    ho6Var.f400936e.add(eo6Var);
                }
                return 0;
            case 4:
                ho6Var.f400937f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ho6Var.f400938g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ho6Var.f400939h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ho6Var.f400940i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ho6Var.f400941m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ho6Var.f400942n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ho6Var.f400943o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
