package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class oz2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406906d;

    /* renamed from: e, reason: collision with root package name */
    public int f406907e;

    /* renamed from: f, reason: collision with root package name */
    public int f406908f;

    /* renamed from: g, reason: collision with root package name */
    public int f406909g;

    /* renamed from: h, reason: collision with root package name */
    public String f406910h;

    /* renamed from: i, reason: collision with root package name */
    public String f406911i;

    /* renamed from: m, reason: collision with root package name */
    public int f406912m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f406913n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f406914o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oz2)) {
            return false;
        }
        oz2 oz2Var = (oz2) fVar;
        return oy0.f.a(this.BaseRequest, oz2Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f406906d), Integer.valueOf(oz2Var.f406906d)) && oy0.f.a(Integer.valueOf(this.f406907e), Integer.valueOf(oz2Var.f406907e)) && oy0.f.a(Integer.valueOf(this.f406908f), Integer.valueOf(oz2Var.f406908f)) && oy0.f.a(Integer.valueOf(this.f406909g), Integer.valueOf(oz2Var.f406909g)) && oy0.f.a(this.f406910h, oz2Var.f406910h) && oy0.f.a(this.f406911i, oz2Var.f406911i) && oy0.f.a(Integer.valueOf(this.f406912m), Integer.valueOf(oz2Var.f406912m)) && oy0.f.a(this.f406913n, oz2Var.f406913n) && oy0.f.a(this.f406914o, oz2Var.f406914o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406913n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f406906d);
            aVar.e(3, this.f406907e);
            aVar.e(4, this.f406908f);
            aVar.e(5, this.f406909g);
            String str = this.f406910h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f406911i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f406912m);
            aVar.g(9, 8, linkedList);
            aVar.g(10, 6, this.f406914o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406906d) + gl5.a.e(3, this.f406907e) + gl5.a.e(4, this.f406908f) + gl5.a.e(5, this.f406909g);
            String str3 = this.f406910h;
            if (str3 != null) {
                i17 += gl5.a.j(6, str3);
            }
            String str4 = this.f406911i;
            if (str4 != null) {
                i17 += gl5.a.j(7, str4);
            }
            return i17 + gl5.a.e(8, this.f406912m) + gl5.a.g(9, 8, linkedList) + gl5.a.g(10, 6, this.f406914o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f406914o.clear();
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
        oz2 oz2Var = (oz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    oz2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                oz2Var.f406906d = aVar3.g(iIntValue);
                return 0;
            case 3:
                oz2Var.f406907e = aVar3.g(iIntValue);
                return 0;
            case 4:
                oz2Var.f406908f = aVar3.g(iIntValue);
                return 0;
            case 5:
                oz2Var.f406909g = aVar3.g(iIntValue);
                return 0;
            case 6:
                oz2Var.f406910h = aVar3.k(iIntValue);
                return 0;
            case 7:
                oz2Var.f406911i = aVar3.k(iIntValue);
                return 0;
            case 8:
                oz2Var.f406912m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nz2 nz2Var = new nz2();
                    if (bArr3 != null && bArr3.length > 0) {
                        nz2Var.parseFrom(bArr3);
                    }
                    oz2Var.f406913n.add(nz2Var);
                }
                return 0;
            case 10:
                oz2Var.f406914o.add(aVar3.d(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
