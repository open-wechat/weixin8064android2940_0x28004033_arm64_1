package qg1;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336820d;

    /* renamed from: e, reason: collision with root package name */
    public long f336821e;

    /* renamed from: f, reason: collision with root package name */
    public long f336822f;

    /* renamed from: g, reason: collision with root package name */
    public long f336823g;

    /* renamed from: h, reason: collision with root package name */
    public p f336824h;

    /* renamed from: i, reason: collision with root package name */
    public long f336825i;

    /* renamed from: m, reason: collision with root package name */
    public int f336826m;

    /* renamed from: n, reason: collision with root package name */
    public String f336827n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.f336820d, qVar.f336820d) && oy0.f.a(Long.valueOf(this.f336821e), Long.valueOf(qVar.f336821e)) && oy0.f.a(Long.valueOf(this.f336822f), Long.valueOf(qVar.f336822f)) && oy0.f.a(Long.valueOf(this.f336823g), Long.valueOf(qVar.f336823g)) && oy0.f.a(this.f336824h, qVar.f336824h) && oy0.f.a(Long.valueOf(this.f336825i), Long.valueOf(qVar.f336825i)) && oy0.f.a(Integer.valueOf(this.f336826m), Integer.valueOf(qVar.f336826m)) && oy0.f.a(this.f336827n, qVar.f336827n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336820d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336821e);
            aVar.h(3, this.f336822f);
            aVar.h(4, this.f336823g);
            p pVar = this.f336824h;
            if (pVar != null) {
                aVar.i(5, pVar.computeSize());
                this.f336824h.writeFields(aVar);
            }
            aVar.h(6, this.f336825i);
            aVar.e(7, this.f336826m);
            String str2 = this.f336827n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f336820d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f336821e) + gl5.a.h(3, this.f336822f) + gl5.a.h(4, this.f336823g);
            p pVar2 = this.f336824h;
            if (pVar2 != null) {
                iJ += gl5.a.i(5, pVar2.computeSize());
            }
            int iH = iJ + gl5.a.h(6, this.f336825i) + gl5.a.e(7, this.f336826m);
            String str4 = this.f336827n;
            return str4 != null ? iH + gl5.a.j(8, str4) : iH;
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
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qVar.f336820d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qVar.f336821e = aVar3.i(iIntValue);
                return 0;
            case 3:
                qVar.f336822f = aVar3.i(iIntValue);
                return 0;
            case 4:
                qVar.f336823g = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p pVar3 = new p();
                    if (bArr != null && bArr.length > 0) {
                        pVar3.parseFrom(bArr);
                    }
                    qVar.f336824h = pVar3;
                }
                return 0;
            case 6:
                qVar.f336825i = aVar3.i(iIntValue);
                return 0;
            case 7:
                qVar.f336826m = aVar3.g(iIntValue);
                return 0;
            case 8:
                qVar.f336827n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
