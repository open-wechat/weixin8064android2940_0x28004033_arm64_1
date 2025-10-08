package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f63945d;

    /* renamed from: e, reason: collision with root package name */
    public long f63946e;

    /* renamed from: f, reason: collision with root package name */
    public String f63947f;

    /* renamed from: g, reason: collision with root package name */
    public int f63948g;

    /* renamed from: h, reason: collision with root package name */
    public String f63949h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f63950i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f63951m;

    /* renamed from: n, reason: collision with root package name */
    public String f63952n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Long.valueOf(this.f63945d), Long.valueOf(bVar.f63945d)) && oy0.f.a(Long.valueOf(this.f63946e), Long.valueOf(bVar.f63946e)) && oy0.f.a(this.f63947f, bVar.f63947f) && oy0.f.a(Integer.valueOf(this.f63948g), Integer.valueOf(bVar.f63948g)) && oy0.f.a(this.f63949h, bVar.f63949h) && oy0.f.a(this.f63950i, bVar.f63950i) && oy0.f.a(this.f63951m, bVar.f63951m) && oy0.f.a(this.f63952n, bVar.f63952n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f63950i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f63945d);
            aVar.h(2, this.f63946e);
            String str = this.f63947f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f63948g);
            String str2 = this.f63949h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 8, linkedList);
            String str3 = this.f63951m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f63952n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f63945d) + 0 + gl5.a.h(2, this.f63946e);
            String str5 = this.f63947f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            int iE = iH + gl5.a.e(4, this.f63948g);
            String str6 = this.f63949h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList);
            String str7 = this.f63951m;
            if (str7 != null) {
                iG += gl5.a.j(7, str7);
            }
            String str8 = this.f63952n;
            return str8 != null ? iG + gl5.a.j(8, str8) : iG;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bVar.f63945d = aVar3.i(iIntValue);
                return 0;
            case 2:
                bVar.f63946e = aVar3.i(iIntValue);
                return 0;
            case 3:
                bVar.f63947f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f63948g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bVar.f63949h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    c cVar = new c();
                    if (bArr2 != null && bArr2.length > 0) {
                        cVar.parseFrom(bArr2);
                    }
                    bVar.f63950i.add(cVar);
                }
                return 0;
            case 7:
                bVar.f63951m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f63952n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
