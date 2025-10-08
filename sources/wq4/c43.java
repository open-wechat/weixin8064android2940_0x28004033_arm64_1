package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396142d;

    /* renamed from: e, reason: collision with root package name */
    public int f396143e;

    /* renamed from: f, reason: collision with root package name */
    public ew f396144f;

    /* renamed from: g, reason: collision with root package name */
    public String f396145g;

    /* renamed from: h, reason: collision with root package name */
    public int f396146h;

    /* renamed from: m, reason: collision with root package name */
    public int f396148m;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f396147i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f396149n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c43)) {
            return false;
        }
        c43 c43Var = (c43) fVar;
        return oy0.f.a(this.BaseResponse, c43Var.BaseResponse) && oy0.f.a(this.f396142d, c43Var.f396142d) && oy0.f.a(Integer.valueOf(this.f396143e), Integer.valueOf(c43Var.f396143e)) && oy0.f.a(this.f396144f, c43Var.f396144f) && oy0.f.a(this.f396145g, c43Var.f396145g) && oy0.f.a(Integer.valueOf(this.f396146h), Integer.valueOf(c43Var.f396146h)) && oy0.f.a(this.f396147i, c43Var.f396147i) && oy0.f.a(Integer.valueOf(this.f396148m), Integer.valueOf(c43Var.f396148m)) && oy0.f.a(this.f396149n, c43Var.f396149n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396149n;
        LinkedList linkedList2 = this.f396147i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f396142d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396143e);
            ew ewVar = this.f396144f;
            if (ewVar != null) {
                aVar.i(4, ewVar.computeSize());
                this.f396144f.writeFields(aVar);
            }
            String str2 = this.f396145g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f396146h);
            aVar.g(7, 8, linkedList2);
            aVar.e(8, this.f396148m);
            aVar.g(9, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f396142d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f396143e);
            ew ewVar2 = this.f396144f;
            if (ewVar2 != null) {
                iE += gl5.a.i(4, ewVar2.computeSize());
            }
            String str4 = this.f396145g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f396146h) + gl5.a.g(7, 8, linkedList2) + gl5.a.e(8, this.f396148m) + gl5.a.g(9, 8, linkedList);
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
        c43 c43Var = (c43) objArr[1];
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
                    c43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                c43Var.f396142d = aVar3.k(iIntValue);
                return 0;
            case 3:
                c43Var.f396143e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ew ewVar3 = new ew();
                    if (bArr3 != null && bArr3.length > 0) {
                        ewVar3.parseFrom(bArr3);
                    }
                    c43Var.f396144f = ewVar3;
                }
                return 0;
            case 5:
                c43Var.f396145g = aVar3.k(iIntValue);
                return 0;
            case 6:
                c43Var.f396146h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    c43Var.f396147i.add(oh5Var);
                }
                return 0;
            case 8:
                c43Var.f396148m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var2 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var2.b(bArr5);
                    }
                    c43Var.f396149n.add(oh5Var2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
