package qg1;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class r extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336828d;

    /* renamed from: e, reason: collision with root package name */
    public long f336829e;

    /* renamed from: f, reason: collision with root package name */
    public long f336830f;

    /* renamed from: g, reason: collision with root package name */
    public int f336831g;

    /* renamed from: h, reason: collision with root package name */
    public int f336832h;

    /* renamed from: i, reason: collision with root package name */
    public long f336833i;

    /* renamed from: m, reason: collision with root package name */
    public p f336834m;

    /* renamed from: n, reason: collision with root package name */
    public int f336835n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.f336828d, rVar.f336828d) && oy0.f.a(Long.valueOf(this.f336829e), Long.valueOf(rVar.f336829e)) && oy0.f.a(Long.valueOf(this.f336830f), Long.valueOf(rVar.f336830f)) && oy0.f.a(Integer.valueOf(this.f336831g), Integer.valueOf(rVar.f336831g)) && oy0.f.a(Integer.valueOf(this.f336832h), Integer.valueOf(rVar.f336832h)) && oy0.f.a(Long.valueOf(this.f336833i), Long.valueOf(rVar.f336833i)) && oy0.f.a(this.f336834m, rVar.f336834m) && oy0.f.a(Integer.valueOf(this.f336835n), Integer.valueOf(rVar.f336835n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336828d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336829e);
            aVar.h(3, this.f336830f);
            aVar.e(4, this.f336831g);
            aVar.e(5, this.f336832h);
            aVar.h(6, this.f336833i);
            p pVar = this.f336834m;
            if (pVar != null) {
                aVar.i(7, pVar.computeSize());
                this.f336834m.writeFields(aVar);
            }
            aVar.e(8, this.f336835n);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336828d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f336829e) + gl5.a.h(3, this.f336830f) + gl5.a.e(4, this.f336831g) + gl5.a.e(5, this.f336832h) + gl5.a.h(6, this.f336833i);
            p pVar2 = this.f336834m;
            if (pVar2 != null) {
                iJ += gl5.a.i(7, pVar2.computeSize());
            }
            return iJ + gl5.a.e(8, this.f336835n);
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
        r rVar = (r) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rVar.f336828d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rVar.f336829e = aVar3.i(iIntValue);
                return 0;
            case 3:
                rVar.f336830f = aVar3.i(iIntValue);
                return 0;
            case 4:
                rVar.f336831g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rVar.f336832h = aVar3.g(iIntValue);
                return 0;
            case 6:
                rVar.f336833i = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p pVar3 = new p();
                    if (bArr != null && bArr.length > 0) {
                        pVar3.parseFrom(bArr);
                    }
                    rVar.f336834m = pVar3;
                }
                return 0;
            case 8:
                rVar.f336835n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
