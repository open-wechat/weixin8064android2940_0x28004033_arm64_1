package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class op6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406720d;

    /* renamed from: e, reason: collision with root package name */
    public long f406721e;

    /* renamed from: f, reason: collision with root package name */
    public int f406722f;

    /* renamed from: g, reason: collision with root package name */
    public int f406723g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f406724h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f406725i;

    /* renamed from: m, reason: collision with root package name */
    public int f406726m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof op6)) {
            return false;
        }
        op6 op6Var = (op6) fVar;
        return oy0.f.a(this.BaseResponse, op6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406720d), Integer.valueOf(op6Var.f406720d)) && oy0.f.a(Long.valueOf(this.f406721e), Long.valueOf(op6Var.f406721e)) && oy0.f.a(Integer.valueOf(this.f406722f), Integer.valueOf(op6Var.f406722f)) && oy0.f.a(Integer.valueOf(this.f406723g), Integer.valueOf(op6Var.f406723g)) && oy0.f.a(this.f406724h, op6Var.f406724h) && oy0.f.a(this.f406725i, op6Var.f406725i) && oy0.f.a(Integer.valueOf(this.f406726m), Integer.valueOf(op6Var.f406726m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406724h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f406720d);
            aVar.h(3, this.f406721e);
            aVar.e(4, this.f406722f);
            aVar.e(6, this.f406723g);
            aVar.g(7, 8, linkedList);
            String str = this.f406725i;
            if (str != null) {
                aVar.j(8, str);
            }
            aVar.e(9, this.f406726m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406720d) + gl5.a.h(3, this.f406721e) + gl5.a.e(4, this.f406722f) + gl5.a.e(6, this.f406723g) + gl5.a.g(7, 8, linkedList);
            String str2 = this.f406725i;
            if (str2 != null) {
                i17 += gl5.a.j(8, str2);
            }
            return i17 + gl5.a.e(9, this.f406726m);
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
        op6 op6Var = (op6) objArr[1];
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
                    op6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                op6Var.f406720d = aVar3.g(iIntValue);
                return 0;
            case 3:
                op6Var.f406721e = aVar3.i(iIntValue);
                return 0;
            case 4:
                op6Var.f406722f = aVar3.g(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                op6Var.f406723g = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sq6 sq6Var = new sq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        sq6Var.parseFrom(bArr3);
                    }
                    op6Var.f406724h.add(sq6Var);
                }
                return 0;
            case 8:
                op6Var.f406725i = aVar3.k(iIntValue);
                return 0;
            case 9:
                op6Var.f406726m = aVar3.g(iIntValue);
                return 0;
        }
    }
}
