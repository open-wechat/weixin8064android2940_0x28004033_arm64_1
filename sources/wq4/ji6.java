package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ji6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f402416d;

    /* renamed from: e, reason: collision with root package name */
    public String f402417e;

    /* renamed from: f, reason: collision with root package name */
    public String f402418f;

    /* renamed from: g, reason: collision with root package name */
    public String f402419g;

    /* renamed from: h, reason: collision with root package name */
    public long f402420h;

    /* renamed from: i, reason: collision with root package name */
    public c64 f402421i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ji6)) {
            return false;
        }
        ji6 ji6Var = (ji6) fVar;
        return oy0.f.a(Long.valueOf(this.f402416d), Long.valueOf(ji6Var.f402416d)) && oy0.f.a(this.f402417e, ji6Var.f402417e) && oy0.f.a(this.f402418f, ji6Var.f402418f) && oy0.f.a(this.f402419g, ji6Var.f402419g) && oy0.f.a(Long.valueOf(this.f402420h), Long.valueOf(ji6Var.f402420h)) && oy0.f.a(this.f402421i, ji6Var.f402421i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f402416d);
            String str = this.f402417e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402418f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402419g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.h(5, this.f402420h);
            c64 c64Var = this.f402421i;
            if (c64Var != null) {
                aVar.i(6, c64Var.computeSize());
                this.f402421i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f402416d) + 0;
            String str4 = this.f402417e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f402418f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f402419g;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            int iH2 = iH + gl5.a.h(5, this.f402420h);
            c64 c64Var2 = this.f402421i;
            return c64Var2 != null ? iH2 + gl5.a.i(6, c64Var2.computeSize()) : iH2;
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
        ji6 ji6Var = (ji6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ji6Var.f402416d = aVar3.i(iIntValue);
                return 0;
            case 2:
                ji6Var.f402417e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ji6Var.f402418f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ji6Var.f402419g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ji6Var.f402420h = aVar3.i(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c64 c64Var3 = new c64();
                    if (bArr != null && bArr.length > 0) {
                        c64Var3.parseFrom(bArr);
                    }
                    ji6Var.f402421i = c64Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
