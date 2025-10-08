package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class fq6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399302d;

    /* renamed from: e, reason: collision with root package name */
    public long f399303e;

    /* renamed from: f, reason: collision with root package name */
    public int f399304f;

    /* renamed from: g, reason: collision with root package name */
    public int f399305g;

    /* renamed from: h, reason: collision with root package name */
    public int f399306h;

    /* renamed from: m, reason: collision with root package name */
    public int f399308m;

    /* renamed from: n, reason: collision with root package name */
    public int f399309n;

    /* renamed from: p, reason: collision with root package name */
    public int f399311p;

    /* renamed from: q, reason: collision with root package name */
    public int f399312q;

    /* renamed from: r, reason: collision with root package name */
    public long f399313r;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f399307i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f399310o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fq6)) {
            return false;
        }
        fq6 fq6Var = (fq6) fVar;
        return oy0.f.a(this.BaseRequest, fq6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399302d), Integer.valueOf(fq6Var.f399302d)) && oy0.f.a(Long.valueOf(this.f399303e), Long.valueOf(fq6Var.f399303e)) && oy0.f.a(Integer.valueOf(this.f399304f), Integer.valueOf(fq6Var.f399304f)) && oy0.f.a(Integer.valueOf(this.f399305g), Integer.valueOf(fq6Var.f399305g)) && oy0.f.a(Integer.valueOf(this.f399306h), Integer.valueOf(fq6Var.f399306h)) && oy0.f.a(this.f399307i, fq6Var.f399307i) && oy0.f.a(Integer.valueOf(this.f399308m), Integer.valueOf(fq6Var.f399308m)) && oy0.f.a(Integer.valueOf(this.f399309n), Integer.valueOf(fq6Var.f399309n)) && oy0.f.a(this.f399310o, fq6Var.f399310o) && oy0.f.a(Integer.valueOf(this.f399311p), Integer.valueOf(fq6Var.f399311p)) && oy0.f.a(Integer.valueOf(this.f399312q), Integer.valueOf(fq6Var.f399312q)) && oy0.f.a(Long.valueOf(this.f399313r), Long.valueOf(fq6Var.f399313r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399307i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f399302d);
            aVar.h(3, this.f399303e);
            aVar.e(4, this.f399304f);
            aVar.e(5, this.f399305g);
            aVar.e(6, this.f399306h);
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f399308m);
            aVar.e(9, this.f399309n);
            aVar.g(10, 8, this.f399310o);
            aVar.e(11, this.f399311p);
            aVar.e(12, this.f399312q);
            aVar.h(14, this.f399313r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f399302d) + gl5.a.h(3, this.f399303e) + gl5.a.e(4, this.f399304f) + gl5.a.e(5, this.f399305g) + gl5.a.e(6, this.f399306h) + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f399308m) + gl5.a.e(9, this.f399309n) + gl5.a.g(10, 8, this.f399310o) + gl5.a.e(11, this.f399311p) + gl5.a.e(12, this.f399312q) + gl5.a.h(14, this.f399313r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f399310o.clear();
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
        fq6 fq6Var = (fq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    fq6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fq6Var.f399302d = aVar3.g(iIntValue);
                return 0;
            case 3:
                fq6Var.f399303e = aVar3.i(iIntValue);
                return 0;
            case 4:
                fq6Var.f399304f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fq6Var.f399305g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fq6Var.f399306h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    iq6 iq6Var = new iq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        iq6Var.parseFrom(bArr3);
                    }
                    fq6Var.f399307i.add(iq6Var);
                }
                return 0;
            case 8:
                fq6Var.f399308m = aVar3.g(iIntValue);
                return 0;
            case 9:
                fq6Var.f399309n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    yh4 yh4Var = new yh4();
                    if (bArr4 != null && bArr4.length > 0) {
                        yh4Var.parseFrom(bArr4);
                    }
                    fq6Var.f399310o.add(yh4Var);
                }
                return 0;
            case 11:
                fq6Var.f399311p = aVar3.g(iIntValue);
                return 0;
            case 12:
                fq6Var.f399312q = aVar3.g(iIntValue);
                return 0;
            case 13:
            default:
                return -1;
            case 14:
                fq6Var.f399313r = aVar3.i(iIntValue);
                return 0;
        }
    }
}
