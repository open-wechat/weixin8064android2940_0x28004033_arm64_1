package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fr0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399319d;

    /* renamed from: e, reason: collision with root package name */
    public int f399320e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399321f;

    /* renamed from: g, reason: collision with root package name */
    public float f399322g;

    /* renamed from: h, reason: collision with root package name */
    public float f399323h;

    /* renamed from: i, reason: collision with root package name */
    public long f399324i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399325m;

    /* renamed from: o, reason: collision with root package name */
    public String f399327o;

    /* renamed from: p, reason: collision with root package name */
    public String f399328p;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f399326n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f399329q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr0)) {
            return false;
        }
        fr0 fr0Var = (fr0) fVar;
        return oy0.f.a(this.BaseRequest, fr0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399319d), Integer.valueOf(fr0Var.f399319d)) && oy0.f.a(Integer.valueOf(this.f399320e), Integer.valueOf(fr0Var.f399320e)) && oy0.f.a(this.f399321f, fr0Var.f399321f) && oy0.f.a(Float.valueOf(this.f399322g), Float.valueOf(fr0Var.f399322g)) && oy0.f.a(Float.valueOf(this.f399323h), Float.valueOf(fr0Var.f399323h)) && oy0.f.a(Long.valueOf(this.f399324i), Long.valueOf(fr0Var.f399324i)) && oy0.f.a(this.f399325m, fr0Var.f399325m) && oy0.f.a(this.f399326n, fr0Var.f399326n) && oy0.f.a(this.f399327o, fr0Var.f399327o) && oy0.f.a(this.f399328p, fr0Var.f399328p) && oy0.f.a(this.f399329q, fr0Var.f399329q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399326n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f399319d);
            aVar.e(3, this.f399320e);
            com.tencent.mm.protobuf.g gVar = this.f399321f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.d(31, this.f399322g);
            aVar.d(32, this.f399323h);
            aVar.h(33, this.f399324i);
            com.tencent.mm.protobuf.g gVar2 = this.f399325m;
            if (gVar2 != null) {
                aVar.b(34, gVar2);
            }
            aVar.g(35, 1, linkedList);
            String str = this.f399327o;
            if (str != null) {
                aVar.j(36, str);
            }
            String str2 = this.f399328p;
            if (str2 != null) {
                aVar.j(81, str2);
            }
            aVar.g(91, 8, this.f399329q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f399319d) + gl5.a.e(3, this.f399320e);
            com.tencent.mm.protobuf.g gVar3 = this.f399321f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            int iD = i17 + gl5.a.d(31, this.f399322g) + gl5.a.d(32, this.f399323h) + gl5.a.h(33, this.f399324i);
            com.tencent.mm.protobuf.g gVar4 = this.f399325m;
            if (gVar4 != null) {
                iD += gl5.a.b(34, gVar4);
            }
            int iG = iD + gl5.a.g(35, 1, linkedList);
            String str3 = this.f399327o;
            if (str3 != null) {
                iG += gl5.a.j(36, str3);
            }
            String str4 = this.f399328p;
            if (str4 != null) {
                iG += gl5.a.j(81, str4);
            }
            return iG + gl5.a.g(91, 8, this.f399329q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f399329q.clear();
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
        fr0 fr0Var = (fr0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                fr0Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            fr0Var.f399319d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fr0Var.f399320e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fr0Var.f399321f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 81) {
            fr0Var.f399328p = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 91) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                la laVar = new la();
                if (bArr3 != null && bArr3.length > 0) {
                    laVar.parseFrom(bArr3);
                }
                fr0Var.f399329q.add(laVar);
            }
            return 0;
        }
        switch (iIntValue) {
            case 31:
                fr0Var.f399322g = aVar3.f(iIntValue);
                return 0;
            case 32:
                fr0Var.f399323h = aVar3.f(iIntValue);
                return 0;
            case 33:
                fr0Var.f399324i = aVar3.i(iIntValue);
                return 0;
            case 34:
                fr0Var.f399325m = aVar3.d(iIntValue);
                return 0;
            case 35:
                fr0Var.f399326n.add(aVar3.k(iIntValue));
                return 0;
            case 36:
                fr0Var.f399327o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
