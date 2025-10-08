package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class jw4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402722d;

    /* renamed from: e, reason: collision with root package name */
    public String f402723e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f402724f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public long f402725g;

    /* renamed from: h, reason: collision with root package name */
    public String f402726h;

    /* renamed from: i, reason: collision with root package name */
    public tc f402727i;

    /* renamed from: m, reason: collision with root package name */
    public String f402728m;

    /* renamed from: n, reason: collision with root package name */
    public String f402729n;

    /* renamed from: o, reason: collision with root package name */
    public int f402730o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw4)) {
            return false;
        }
        jw4 jw4Var = (jw4) fVar;
        return oy0.f.a(this.BaseResponse, jw4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402722d), Integer.valueOf(jw4Var.f402722d)) && oy0.f.a(this.f402723e, jw4Var.f402723e) && oy0.f.a(this.f402724f, jw4Var.f402724f) && oy0.f.a(Long.valueOf(this.f402725g), Long.valueOf(jw4Var.f402725g)) && oy0.f.a(this.f402726h, jw4Var.f402726h) && oy0.f.a(this.f402727i, jw4Var.f402727i) && oy0.f.a(this.f402728m, jw4Var.f402728m) && oy0.f.a(this.f402729n, jw4Var.f402729n) && oy0.f.a(Integer.valueOf(this.f402730o), Integer.valueOf(jw4Var.f402730o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402724f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402722d);
            String str = this.f402723e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            aVar.h(5, this.f402725g);
            String str2 = this.f402726h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            tc tcVar = this.f402727i;
            if (tcVar != null) {
                aVar.i(7, tcVar.computeSize());
                this.f402727i.writeFields(aVar);
            }
            String str3 = this.f402728m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f402729n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f402730o);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402722d);
            String str5 = this.f402723e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList) + gl5.a.h(5, this.f402725g);
            String str6 = this.f402726h;
            if (str6 != null) {
                iG += gl5.a.j(6, str6);
            }
            tc tcVar2 = this.f402727i;
            if (tcVar2 != null) {
                iG += gl5.a.i(7, tcVar2.computeSize());
            }
            String str7 = this.f402728m;
            if (str7 != null) {
                iG += gl5.a.j(8, str7);
            }
            String str8 = this.f402729n;
            if (str8 != null) {
                iG += gl5.a.j(9, str8);
            }
            return iG + gl5.a.e(10, this.f402730o);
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
        jw4 jw4Var = (jw4) objArr[1];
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
                    jw4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                jw4Var.f402722d = aVar3.g(iIntValue);
                return 0;
            case 3:
                jw4Var.f402723e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kw4 kw4Var = new kw4();
                    if (bArr3 != null && bArr3.length > 0) {
                        kw4Var.parseFrom(bArr3);
                    }
                    jw4Var.f402724f.add(kw4Var);
                }
                return 0;
            case 5:
                jw4Var.f402725g = aVar3.i(iIntValue);
                return 0;
            case 6:
                jw4Var.f402726h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    tc tcVar3 = new tc();
                    if (bArr4 != null && bArr4.length > 0) {
                        tcVar3.parseFrom(bArr4);
                    }
                    jw4Var.f402727i = tcVar3;
                }
                return 0;
            case 8:
                jw4Var.f402728m = aVar3.k(iIntValue);
                return 0;
            case 9:
                jw4Var.f402729n = aVar3.k(iIntValue);
                return 0;
            case 10:
                jw4Var.f402730o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
