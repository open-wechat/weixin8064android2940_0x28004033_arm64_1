package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f408722d;

    /* renamed from: e, reason: collision with root package name */
    public String f408723e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f408724f;

    /* renamed from: g, reason: collision with root package name */
    public long f408725g;

    /* renamed from: h, reason: collision with root package name */
    public String f408726h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f408727i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public y50 f408728m;

    /* renamed from: n, reason: collision with root package name */
    public y50 f408729n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r43)) {
            return false;
        }
        r43 r43Var = (r43) fVar;
        return oy0.f.a(this.BaseResponse, r43Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f408722d), Long.valueOf(r43Var.f408722d)) && oy0.f.a(this.f408723e, r43Var.f408723e) && oy0.f.a(Boolean.valueOf(this.f408724f), Boolean.valueOf(r43Var.f408724f)) && oy0.f.a(Long.valueOf(this.f408725g), Long.valueOf(r43Var.f408725g)) && oy0.f.a(this.f408726h, r43Var.f408726h) && oy0.f.a(this.f408727i, r43Var.f408727i) && oy0.f.a(this.f408728m, r43Var.f408728m) && oy0.f.a(this.f408729n, r43Var.f408729n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408727i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f408722d);
            String str = this.f408723e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f408724f);
            aVar.h(5, this.f408725g);
            String str2 = this.f408726h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            y50 y50Var = this.f408728m;
            if (y50Var != null) {
                aVar.i(8, y50Var.computeSize());
                this.f408728m.writeFields(aVar);
            }
            y50 y50Var2 = this.f408729n;
            if (y50Var2 != null) {
                aVar.i(9, y50Var2.computeSize());
                this.f408729n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f408722d);
            String str3 = this.f408723e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iA = i17 + gl5.a.a(4, this.f408724f) + gl5.a.h(5, this.f408725g);
            String str4 = this.f408726h;
            if (str4 != null) {
                iA += gl5.a.j(6, str4);
            }
            int iG = iA + gl5.a.g(7, 8, linkedList);
            y50 y50Var3 = this.f408728m;
            if (y50Var3 != null) {
                iG += gl5.a.i(8, y50Var3.computeSize());
            }
            y50 y50Var4 = this.f408729n;
            return y50Var4 != null ? iG + gl5.a.i(9, y50Var4.computeSize()) : iG;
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
        r43 r43Var = (r43) objArr[1];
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
                    r43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                r43Var.f408722d = aVar3.i(iIntValue);
                return 0;
            case 3:
                r43Var.f408723e = aVar3.k(iIntValue);
                return 0;
            case 4:
                r43Var.f408724f = aVar3.c(iIntValue);
                return 0;
            case 5:
                r43Var.f408725g = aVar3.i(iIntValue);
                return 0;
            case 6:
                r43Var.f408726h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr frVar = new fr();
                    if (bArr3 != null && bArr3.length > 0) {
                        frVar.parseFrom(bArr3);
                    }
                    r43Var.f408727i.add(frVar);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    y50 y50Var5 = new y50();
                    if (bArr4 != null && bArr4.length > 0) {
                        y50Var5.parseFrom(bArr4);
                    }
                    r43Var.f408728m = y50Var5;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    y50 y50Var6 = new y50();
                    if (bArr5 != null && bArr5.length > 0) {
                        y50Var6.parseFrom(bArr5);
                    }
                    r43Var.f408729n = y50Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
