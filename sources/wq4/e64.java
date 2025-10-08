package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e64 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397970d;

    /* renamed from: e, reason: collision with root package name */
    public int f397971e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397972f;

    /* renamed from: g, reason: collision with root package name */
    public float f397973g;

    /* renamed from: h, reason: collision with root package name */
    public float f397974h;

    /* renamed from: m, reason: collision with root package name */
    public long f397976m;

    /* renamed from: n, reason: collision with root package name */
    public long f397977n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397978o;

    /* renamed from: q, reason: collision with root package name */
    public String f397980q;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f397975i = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f397979p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e64)) {
            return false;
        }
        e64 e64Var = (e64) fVar;
        return oy0.f.a(this.BaseRequest, e64Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f397970d), Integer.valueOf(e64Var.f397970d)) && oy0.f.a(Integer.valueOf(this.f397971e), Integer.valueOf(e64Var.f397971e)) && oy0.f.a(this.f397972f, e64Var.f397972f) && oy0.f.a(Float.valueOf(this.f397973g), Float.valueOf(e64Var.f397973g)) && oy0.f.a(Float.valueOf(this.f397974h), Float.valueOf(e64Var.f397974h)) && oy0.f.a(this.f397975i, e64Var.f397975i) && oy0.f.a(Long.valueOf(this.f397976m), Long.valueOf(e64Var.f397976m)) && oy0.f.a(Long.valueOf(this.f397977n), Long.valueOf(e64Var.f397977n)) && oy0.f.a(this.f397978o, e64Var.f397978o) && oy0.f.a(this.f397979p, e64Var.f397979p) && oy0.f.a(this.f397980q, e64Var.f397980q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397979p;
        LinkedList linkedList2 = this.f397975i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f397970d);
            aVar.e(3, this.f397971e);
            com.tencent.mm.protobuf.g gVar = this.f397972f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.d(5, this.f397973g);
            aVar.d(6, this.f397974h);
            aVar.g(7, 6, linkedList2);
            aVar.h(8, this.f397976m);
            aVar.h(9, this.f397977n);
            com.tencent.mm.protobuf.g gVar2 = this.f397978o;
            if (gVar2 != null) {
                aVar.b(10, gVar2);
            }
            aVar.g(11, 1, linkedList);
            String str = this.f397980q;
            if (str != null) {
                aVar.j(12, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f397970d) + gl5.a.e(3, this.f397971e);
            com.tencent.mm.protobuf.g gVar3 = this.f397972f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            int iD = i17 + gl5.a.d(5, this.f397973g) + gl5.a.d(6, this.f397974h) + gl5.a.g(7, 6, linkedList2) + gl5.a.h(8, this.f397976m) + gl5.a.h(9, this.f397977n);
            com.tencent.mm.protobuf.g gVar4 = this.f397978o;
            if (gVar4 != null) {
                iD += gl5.a.b(10, gVar4);
            }
            int iG = iD + gl5.a.g(11, 1, linkedList);
            String str2 = this.f397980q;
            return str2 != null ? iG + gl5.a.j(12, str2) : iG;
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
        e64 e64Var = (e64) objArr[1];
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
                    e64Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                e64Var.f397970d = aVar3.g(iIntValue);
                return 0;
            case 3:
                e64Var.f397971e = aVar3.g(iIntValue);
                return 0;
            case 4:
                e64Var.f397972f = aVar3.d(iIntValue);
                return 0;
            case 5:
                e64Var.f397973g = aVar3.f(iIntValue);
                return 0;
            case 6:
                e64Var.f397974h = aVar3.f(iIntValue);
                return 0;
            case 7:
                e64Var.f397975i.add(aVar3.d(iIntValue));
                return 0;
            case 8:
                e64Var.f397976m = aVar3.i(iIntValue);
                return 0;
            case 9:
                e64Var.f397977n = aVar3.i(iIntValue);
                return 0;
            case 10:
                e64Var.f397978o = aVar3.d(iIntValue);
                return 0;
            case 11:
                e64Var.f397979p.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                e64Var.f397980q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
