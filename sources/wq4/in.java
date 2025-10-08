package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class in extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401728d;

    /* renamed from: e, reason: collision with root package name */
    public String f401729e;

    /* renamed from: f, reason: collision with root package name */
    public long f401730f;

    /* renamed from: g, reason: collision with root package name */
    public fl5.c f401731g;

    /* renamed from: h, reason: collision with root package name */
    public long f401732h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f401733i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f401734m;

    /* renamed from: n, reason: collision with root package name */
    public int f401735n;

    /* renamed from: o, reason: collision with root package name */
    public String f401736o;

    /* renamed from: p, reason: collision with root package name */
    public String f401737p;

    /* renamed from: q, reason: collision with root package name */
    public String f401738q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f401739r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof in)) {
            return false;
        }
        in inVar = (in) fVar;
        return oy0.f.a(this.BaseResponse, inVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401728d), Integer.valueOf(inVar.f401728d)) && oy0.f.a(this.f401729e, inVar.f401729e) && oy0.f.a(Long.valueOf(this.f401730f), Long.valueOf(inVar.f401730f)) && oy0.f.a(this.f401731g, inVar.f401731g) && oy0.f.a(Long.valueOf(this.f401732h), Long.valueOf(inVar.f401732h)) && oy0.f.a(this.f401733i, inVar.f401733i) && oy0.f.a(Integer.valueOf(this.f401734m), Integer.valueOf(inVar.f401734m)) && oy0.f.a(Integer.valueOf(this.f401735n), Integer.valueOf(inVar.f401735n)) && oy0.f.a(this.f401736o, inVar.f401736o) && oy0.f.a(this.f401737p, inVar.f401737p) && oy0.f.a(this.f401738q, inVar.f401738q) && oy0.f.a(Boolean.valueOf(this.f401739r), Boolean.valueOf(inVar.f401739r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f401728d);
            String str = this.f401729e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f401730f);
            fl5.c cVar = this.f401731g;
            if (cVar != null) {
                aVar.i(5, cVar.computeSize());
                this.f401731g.writeFields(aVar);
            }
            aVar.h(6, this.f401732h);
            aVar.g(7, 1, this.f401733i);
            aVar.e(8, this.f401734m);
            aVar.e(9, this.f401735n);
            String str2 = this.f401736o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f401737p;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f401738q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.a(13, this.f401739r);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401728d);
            String str5 = this.f401729e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iH = i17 + gl5.a.h(4, this.f401730f);
            fl5.c cVar2 = this.f401731g;
            if (cVar2 != null) {
                iH += gl5.a.i(5, cVar2.computeSize());
            }
            int iH2 = iH + gl5.a.h(6, this.f401732h) + gl5.a.g(7, 1, this.f401733i) + gl5.a.e(8, this.f401734m) + gl5.a.e(9, this.f401735n);
            String str6 = this.f401736o;
            if (str6 != null) {
                iH2 += gl5.a.j(10, str6);
            }
            String str7 = this.f401737p;
            if (str7 != null) {
                iH2 += gl5.a.j(11, str7);
            }
            String str8 = this.f401738q;
            if (str8 != null) {
                iH2 += gl5.a.j(12, str8);
            }
            return iH2 + gl5.a.a(13, this.f401739r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401733i.clear();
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
        in inVar = (in) objArr[1];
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
                    inVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                inVar.f401728d = aVar3.g(iIntValue);
                return 0;
            case 3:
                inVar.f401729e = aVar3.k(iIntValue);
                return 0;
            case 4:
                inVar.f401730f = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fl5.c cVar3 = new fl5.c();
                    if (bArr3 != null && bArr3.length > 0) {
                        cVar3.parseFrom(bArr3);
                    }
                    inVar.f401731g = cVar3;
                }
                return 0;
            case 6:
                inVar.f401732h = aVar3.i(iIntValue);
                return 0;
            case 7:
                inVar.f401733i.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                inVar.f401734m = aVar3.g(iIntValue);
                return 0;
            case 9:
                inVar.f401735n = aVar3.g(iIntValue);
                return 0;
            case 10:
                inVar.f401736o = aVar3.k(iIntValue);
                return 0;
            case 11:
                inVar.f401737p = aVar3.k(iIntValue);
                return 0;
            case 12:
                inVar.f401738q = aVar3.k(iIntValue);
                return 0;
            case 13:
                inVar.f401739r = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
