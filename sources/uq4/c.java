package uq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375083d;

    /* renamed from: e, reason: collision with root package name */
    public int f375084e;

    /* renamed from: f, reason: collision with root package name */
    public int f375085f;

    /* renamed from: g, reason: collision with root package name */
    public o f375086g;

    /* renamed from: h, reason: collision with root package name */
    public o f375087h;

    /* renamed from: i, reason: collision with root package name */
    public int f375088i;

    /* renamed from: m, reason: collision with root package name */
    public int f375089m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Integer.valueOf(this.f375083d), Integer.valueOf(cVar.f375083d)) && oy0.f.a(Integer.valueOf(this.f375084e), Integer.valueOf(cVar.f375084e)) && oy0.f.a(Integer.valueOf(this.f375085f), Integer.valueOf(cVar.f375085f)) && oy0.f.a(this.f375086g, cVar.f375086g) && oy0.f.a(this.f375087h, cVar.f375087h) && oy0.f.a(Integer.valueOf(this.f375088i), Integer.valueOf(cVar.f375088i)) && oy0.f.a(Integer.valueOf(this.f375089m), Integer.valueOf(cVar.f375089m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375083d);
            aVar.e(2, this.f375084e);
            aVar.e(3, this.f375085f);
            o oVar = this.f375086g;
            if (oVar != null) {
                aVar.i(4, oVar.computeSize());
                this.f375086g.writeFields(aVar);
            }
            o oVar2 = this.f375087h;
            if (oVar2 != null) {
                aVar.i(5, oVar2.computeSize());
                this.f375087h.writeFields(aVar);
            }
            aVar.e(6, this.f375088i);
            aVar.e(7, this.f375089m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375083d) + 0 + gl5.a.e(2, this.f375084e) + gl5.a.e(3, this.f375085f);
            o oVar3 = this.f375086g;
            if (oVar3 != null) {
                iE += gl5.a.i(4, oVar3.computeSize());
            }
            o oVar4 = this.f375087h;
            if (oVar4 != null) {
                iE += gl5.a.i(5, oVar4.computeSize());
            }
            return iE + gl5.a.e(6, this.f375088i) + gl5.a.e(7, this.f375089m);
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f375083d = aVar3.g(iIntValue);
                return 0;
            case 2:
                cVar.f375084e = aVar3.g(iIntValue);
                return 0;
            case 3:
                cVar.f375085f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    o oVar5 = new o();
                    if (bArr != null && bArr.length > 0) {
                        oVar5.parseFrom(bArr);
                    }
                    cVar.f375086g = oVar5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o oVar6 = new o();
                    if (bArr2 != null && bArr2.length > 0) {
                        oVar6.parseFrom(bArr2);
                    }
                    cVar.f375087h = oVar6;
                }
                return 0;
            case 6:
                cVar.f375088i = aVar3.g(iIntValue);
                return 0;
            case 7:
                cVar.f375089m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
