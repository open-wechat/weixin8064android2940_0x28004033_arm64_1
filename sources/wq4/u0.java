package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f411204d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f411205e;

    /* renamed from: f, reason: collision with root package name */
    public String f411206f;

    /* renamed from: g, reason: collision with root package name */
    public String f411207g;

    /* renamed from: h, reason: collision with root package name */
    public int f411208h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) fVar;
        return oy0.f.a(this.BaseRequest, u0Var.BaseRequest) && oy0.f.a(this.f411204d, u0Var.f411204d) && oy0.f.a(Integer.valueOf(this.f411205e), Integer.valueOf(u0Var.f411205e)) && oy0.f.a(this.f411206f, u0Var.f411206f) && oy0.f.a(this.f411207g, u0Var.f411207g) && oy0.f.a(Integer.valueOf(this.f411208h), Integer.valueOf(u0Var.f411208h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, this.f411204d);
            aVar.e(3, this.f411205e);
            String str = this.f411206f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f411207g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f411208h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, this.f411204d) + gl5.a.e(3, this.f411205e);
            String str3 = this.f411206f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f411207g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            return i17 + gl5.a.e(6, this.f411208h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411204d.clear();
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
        u0 u0Var = (u0) objArr[1];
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
                    u0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pr prVar = new pr();
                    if (bArr3 != null && bArr3.length > 0) {
                        prVar.parseFrom(bArr3);
                    }
                    u0Var.f411204d.add(prVar);
                }
                return 0;
            case 3:
                u0Var.f411205e = aVar3.g(iIntValue);
                return 0;
            case 4:
                u0Var.f411206f = aVar3.k(iIntValue);
                return 0;
            case 5:
                u0Var.f411207g = aVar3.k(iIntValue);
                return 0;
            case 6:
                u0Var.f411208h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
