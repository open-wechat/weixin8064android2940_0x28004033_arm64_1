package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class oh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f406569d;

    /* renamed from: e */
    public long f406570e;

    /* renamed from: f */
    public String f406571f;

    /* renamed from: g */
    public long f406572g;

    /* renamed from: h */
    public String f406573h;

    /* renamed from: i */
    public final LinkedList f406574i = new LinkedList();

    /* renamed from: m */
    public final LinkedList f406575m = new LinkedList();

    /* renamed from: n */
    public String f406576n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oh4)) {
            return false;
        }
        oh4 oh4Var = (oh4) fVar;
        return oy0.f.a(Long.valueOf(this.f406569d), Long.valueOf(oh4Var.f406569d)) && oy0.f.a(Long.valueOf(this.f406570e), Long.valueOf(oh4Var.f406570e)) && oy0.f.a(this.f406571f, oh4Var.f406571f) && oy0.f.a(Long.valueOf(this.f406572g), Long.valueOf(oh4Var.f406572g)) && oy0.f.a(this.f406573h, oh4Var.f406573h) && oy0.f.a(this.f406574i, oh4Var.f406574i) && oy0.f.a(this.f406575m, oh4Var.f406575m) && oy0.f.a(this.f406576n, oh4Var.f406576n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406575m;
        LinkedList linkedList2 = this.f406574i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f406569d);
            aVar.h(2, this.f406570e);
            String str = this.f406571f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f406572g);
            String str2 = this.f406573h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 1, linkedList2);
            aVar.g(7, 8, linkedList);
            String str3 = this.f406576n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f406569d) + 0 + gl5.a.h(2, this.f406570e);
            String str4 = this.f406571f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            int iH2 = iH + gl5.a.h(4, this.f406572g);
            String str5 = this.f406573h;
            if (str5 != null) {
                iH2 += gl5.a.j(5, str5);
            }
            int iG = iH2 + gl5.a.g(6, 1, linkedList2) + gl5.a.g(7, 8, linkedList);
            String str6 = this.f406576n;
            return str6 != null ? iG + gl5.a.j(8, str6) : iG;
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
        oh4 oh4Var = (oh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oh4Var.f406569d = aVar3.i(iIntValue);
                return 0;
            case 2:
                oh4Var.f406570e = aVar3.i(iIntValue);
                return 0;
            case 3:
                oh4Var.f406571f = aVar3.k(iIntValue);
                return 0;
            case 4:
                oh4Var.f406572g = aVar3.i(iIntValue);
                return 0;
            case 5:
                oh4Var.f406573h = aVar3.k(iIntValue);
                return 0;
            case 6:
                oh4Var.f406574i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    w64 w64Var = new w64();
                    if (bArr2 != null && bArr2.length > 0) {
                        w64Var.parseFrom(bArr2);
                    }
                    oh4Var.f406575m.add(w64Var);
                }
                return 0;
            case 8:
                oh4Var.f406576n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
