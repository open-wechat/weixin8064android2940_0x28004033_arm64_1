package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class tu4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411063d;

    /* renamed from: e, reason: collision with root package name */
    public String f411064e;

    /* renamed from: f, reason: collision with root package name */
    public wu4 f411065f;

    /* renamed from: g, reason: collision with root package name */
    public iu4 f411066g;

    /* renamed from: i, reason: collision with root package name */
    public int f411068i;

    /* renamed from: n, reason: collision with root package name */
    public int f411070n;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f411067h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f411069m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tu4)) {
            return false;
        }
        tu4 tu4Var = (tu4) fVar;
        return oy0.f.a(this.BaseResponse, tu4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411063d), Integer.valueOf(tu4Var.f411063d)) && oy0.f.a(this.f411064e, tu4Var.f411064e) && oy0.f.a(this.f411065f, tu4Var.f411065f) && oy0.f.a(this.f411066g, tu4Var.f411066g) && oy0.f.a(this.f411067h, tu4Var.f411067h) && oy0.f.a(Integer.valueOf(this.f411068i), Integer.valueOf(tu4Var.f411068i)) && oy0.f.a(this.f411069m, tu4Var.f411069m) && oy0.f.a(Integer.valueOf(this.f411070n), Integer.valueOf(tu4Var.f411070n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411069m;
        LinkedList linkedList2 = this.f411067h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411063d);
            String str = this.f411064e;
            if (str != null) {
                aVar.j(3, str);
            }
            wu4 wu4Var = this.f411065f;
            if (wu4Var != null) {
                aVar.i(4, wu4Var.computeSize());
                this.f411065f.writeFields(aVar);
            }
            iu4 iu4Var = this.f411066g;
            if (iu4Var != null) {
                aVar.i(5, iu4Var.computeSize());
                this.f411066g.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList2);
            aVar.e(7, this.f411068i);
            aVar.g(8, 8, linkedList);
            aVar.e(9, this.f411070n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411063d);
            String str2 = this.f411064e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            wu4 wu4Var2 = this.f411065f;
            if (wu4Var2 != null) {
                i17 += gl5.a.i(4, wu4Var2.computeSize());
            }
            iu4 iu4Var2 = this.f411066g;
            if (iu4Var2 != null) {
                i17 += gl5.a.i(5, iu4Var2.computeSize());
            }
            return i17 + gl5.a.g(6, 8, linkedList2) + gl5.a.e(7, this.f411068i) + gl5.a.g(8, 8, linkedList) + gl5.a.e(9, this.f411070n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        tu4 tu4Var = (tu4) objArr[1];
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
                    tu4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                tu4Var.f411063d = aVar3.g(iIntValue);
                return 0;
            case 3:
                tu4Var.f411064e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    wu4 wu4Var3 = new wu4();
                    if (bArr3 != null && bArr3.length > 0) {
                        wu4Var3.parseFrom(bArr3);
                    }
                    tu4Var.f411065f = wu4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    iu4 iu4Var3 = new iu4();
                    if (bArr4 != null && bArr4.length > 0) {
                        iu4Var3.parseFrom(bArr4);
                    }
                    tu4Var.f411066g = iu4Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    hu4 hu4Var = new hu4();
                    if (bArr5 != null && bArr5.length > 0) {
                        hu4Var.parseFrom(bArr5);
                    }
                    tu4Var.f411067h.add(hu4Var);
                }
                return 0;
            case 7:
                tu4Var.f411068i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    ct5 ct5Var = new ct5();
                    if (bArr6 != null && bArr6.length > 0) {
                        ct5Var.parseFrom(bArr6);
                    }
                    tu4Var.f411069m.add(ct5Var);
                }
                return 0;
            case 9:
                tu4Var.f411070n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
