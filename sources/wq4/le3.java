package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class le3 extends yf5 {

    /* renamed from: g, reason: collision with root package name */
    public String f404002g;

    /* renamed from: h, reason: collision with root package name */
    public int f404003h;

    /* renamed from: i, reason: collision with root package name */
    public String f404004i;

    /* renamed from: n, reason: collision with root package name */
    public int f404006n;

    /* renamed from: o, reason: collision with root package name */
    public long f404007o;

    /* renamed from: p, reason: collision with root package name */
    public int f404008p;

    /* renamed from: q, reason: collision with root package name */
    public String f404009q;

    /* renamed from: d, reason: collision with root package name */
    public int f403999d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f404000e = "ok";

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f404001f = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f404005m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof le3)) {
            return false;
        }
        le3 le3Var = (le3) fVar;
        return oy0.f.a(this.BaseResponse, le3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403999d), Integer.valueOf(le3Var.f403999d)) && oy0.f.a(this.f404000e, le3Var.f404000e) && oy0.f.a(this.f404001f, le3Var.f404001f) && oy0.f.a(this.f404002g, le3Var.f404002g) && oy0.f.a(Integer.valueOf(this.f404003h), Integer.valueOf(le3Var.f404003h)) && oy0.f.a(this.f404004i, le3Var.f404004i) && oy0.f.a(this.f404005m, le3Var.f404005m) && oy0.f.a(Integer.valueOf(this.f404006n), Integer.valueOf(le3Var.f404006n)) && oy0.f.a(Long.valueOf(this.f404007o), Long.valueOf(le3Var.f404007o)) && oy0.f.a(Integer.valueOf(this.f404008p), Integer.valueOf(le3Var.f404008p)) && oy0.f.a(this.f404009q, le3Var.f404009q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404005m;
        LinkedList linkedList2 = this.f404001f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f403999d);
            String str = this.f404000e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList2);
            String str2 = this.f404002g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f404003h);
            String str3 = this.f404004i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.g(8, 1, linkedList);
            aVar.e(9, this.f404006n);
            aVar.h(10, this.f404007o);
            aVar.e(11, this.f404008p);
            String str4 = this.f404009q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f403999d);
            String str5 = this.f404000e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList2);
            String str6 = this.f404002g;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            int iE = iG + gl5.a.e(6, this.f404003h);
            String str7 = this.f404004i;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            int iG2 = iE + gl5.a.g(8, 1, linkedList) + gl5.a.e(9, this.f404006n) + gl5.a.h(10, this.f404007o) + gl5.a.e(11, this.f404008p);
            String str8 = this.f404009q;
            return str8 != null ? iG2 + gl5.a.j(12, str8) : iG2;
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
        le3 le3Var = (le3) objArr[1];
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
                    le3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                le3Var.f403999d = aVar3.g(iIntValue);
                return 0;
            case 3:
                le3Var.f404000e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    em3 em3Var = new em3();
                    if (bArr3 != null && bArr3.length > 0) {
                        em3Var.parseFrom(bArr3);
                    }
                    le3Var.f404001f.add(em3Var);
                }
                return 0;
            case 5:
                le3Var.f404002g = aVar3.k(iIntValue);
                return 0;
            case 6:
                le3Var.f404003h = aVar3.g(iIntValue);
                return 0;
            case 7:
                le3Var.f404004i = aVar3.k(iIntValue);
                return 0;
            case 8:
                le3Var.f404005m.add(aVar3.k(iIntValue));
                return 0;
            case 9:
                le3Var.f404006n = aVar3.g(iIntValue);
                return 0;
            case 10:
                le3Var.f404007o = aVar3.i(iIntValue);
                return 0;
            case 11:
                le3Var.f404008p = aVar3.g(iIntValue);
                return 0;
            case 12:
                le3Var.f404009q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
