package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k60 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f402924d;

    /* renamed from: e, reason: collision with root package name */
    public int f402925e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f402926f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f402927g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f402928h;

    /* renamed from: i, reason: collision with root package name */
    public String f402929i;

    /* renamed from: m, reason: collision with root package name */
    public String f402930m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) fVar;
        return oy0.f.a(this.BaseRequest, k60Var.BaseRequest) && oy0.f.a(this.f402924d, k60Var.f402924d) && oy0.f.a(Integer.valueOf(this.f402925e), Integer.valueOf(k60Var.f402925e)) && oy0.f.a(this.f402926f, k60Var.f402926f) && oy0.f.a(Integer.valueOf(this.f402927g), Integer.valueOf(k60Var.f402927g)) && oy0.f.a(this.f402928h, k60Var.f402928h) && oy0.f.a(this.f402929i, k60Var.f402929i) && oy0.f.a(this.f402930m, k60Var.f402930m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            oh5 oh5Var = this.f402924d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f402924d.writeFields(aVar);
            }
            aVar.e(3, this.f402925e);
            aVar.g(4, 8, this.f402926f);
            aVar.e(5, this.f402927g);
            nh5 nh5Var = this.f402928h;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f402928h.writeFields(aVar);
            }
            String str = this.f402929i;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f402930m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            oh5 oh5Var2 = this.f402924d;
            if (oh5Var2 != null) {
                i17 += gl5.a.i(2, oh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f402925e) + gl5.a.g(4, 8, this.f402926f) + gl5.a.e(5, this.f402927g);
            nh5 nh5Var2 = this.f402928h;
            if (nh5Var2 != null) {
                iE += gl5.a.i(6, nh5Var2.computeSize());
            }
            String str3 = this.f402929i;
            if (str3 != null) {
                iE += gl5.a.j(7, str3);
            }
            String str4 = this.f402930m;
            return str4 != null ? iE + gl5.a.j(8, str4) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402926f.clear();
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
        k60 k60Var = (k60) objArr[1];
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
                    k60Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var3 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var3.b(bArr3);
                    }
                    k60Var.f402924d = oh5Var3;
                }
                return 0;
            case 3:
                k60Var.f402925e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    r94 r94Var = new r94();
                    if (bArr4 != null && bArr4.length > 0) {
                        r94Var.parseFrom(bArr4);
                    }
                    k60Var.f402926f.add(r94Var);
                }
                return 0;
            case 5:
                k60Var.f402927g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var3 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var3.b(bArr5);
                    }
                    k60Var.f402928h = nh5Var3;
                }
                return 0;
            case 7:
                k60Var.f402929i = aVar3.k(iIntValue);
                return 0;
            case 8:
                k60Var.f402930m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
