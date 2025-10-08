package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ss extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410138d;

    /* renamed from: e, reason: collision with root package name */
    public int f410139e;

    /* renamed from: f, reason: collision with root package name */
    public String f410140f;

    /* renamed from: g, reason: collision with root package name */
    public String f410141g;

    /* renamed from: h, reason: collision with root package name */
    public String f410142h;

    /* renamed from: i, reason: collision with root package name */
    public String f410143i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f410144m;

    /* renamed from: n, reason: collision with root package name */
    public ll f410145n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ss)) {
            return false;
        }
        ss ssVar = (ss) fVar;
        return oy0.f.a(Integer.valueOf(this.f410138d), Integer.valueOf(ssVar.f410138d)) && oy0.f.a(Integer.valueOf(this.f410139e), Integer.valueOf(ssVar.f410139e)) && oy0.f.a(this.f410140f, ssVar.f410140f) && oy0.f.a(this.f410141g, ssVar.f410141g) && oy0.f.a(this.f410142h, ssVar.f410142h) && oy0.f.a(this.f410143i, ssVar.f410143i) && oy0.f.a(Boolean.valueOf(this.f410144m), Boolean.valueOf(ssVar.f410144m)) && oy0.f.a(this.f410145n, ssVar.f410145n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410138d);
            aVar.e(2, this.f410139e);
            String str = this.f410140f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410141g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410142h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410143i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.f410144m);
            ll llVar = this.f410145n;
            if (llVar != null) {
                aVar.i(8, llVar.computeSize());
                this.f410145n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410138d) + 0 + gl5.a.e(2, this.f410139e);
            String str5 = this.f410140f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f410141g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f410142h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f410143i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            int iA = iE + gl5.a.a(7, this.f410144m);
            ll llVar2 = this.f410145n;
            return llVar2 != null ? iA + gl5.a.i(8, llVar2.computeSize()) : iA;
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
        ss ssVar = (ss) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ssVar.f410138d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ssVar.f410139e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ssVar.f410140f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ssVar.f410141g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ssVar.f410142h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ssVar.f410143i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ssVar.f410144m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ll llVar3 = new ll();
                    if (bArr != null && bArr.length > 0) {
                        llVar3.parseFrom(bArr);
                    }
                    ssVar.f410145n = llVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
