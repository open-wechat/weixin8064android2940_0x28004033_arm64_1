package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405553d;

    /* renamed from: e, reason: collision with root package name */
    public String f405554e;

    /* renamed from: f, reason: collision with root package name */
    public String f405555f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f405556g;

    /* renamed from: h, reason: collision with root package name */
    public String f405557h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nb3)) {
            return false;
        }
        nb3 nb3Var = (nb3) fVar;
        return oy0.f.a(this.BaseResponse, nb3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405553d), Integer.valueOf(nb3Var.f405553d)) && oy0.f.a(this.f405554e, nb3Var.f405554e) && oy0.f.a(this.f405555f, nb3Var.f405555f) && oy0.f.a(Boolean.valueOf(this.f405556g), Boolean.valueOf(nb3Var.f405556g)) && oy0.f.a(this.f405557h, nb3Var.f405557h);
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
            aVar.e(2, this.f405553d);
            String str = this.f405554e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405555f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f405556g);
            String str3 = this.f405557h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405553d);
            String str4 = this.f405554e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f405555f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iA = i17 + gl5.a.a(5, this.f405556g);
            String str6 = this.f405557h;
            return str6 != null ? iA + gl5.a.j(6, str6) : iA;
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
        nb3 nb3Var = (nb3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    nb3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nb3Var.f405553d = aVar3.g(iIntValue);
                return 0;
            case 3:
                nb3Var.f405554e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nb3Var.f405555f = aVar3.k(iIntValue);
                return 0;
            case 5:
                nb3Var.f405556g = aVar3.c(iIntValue);
                return 0;
            case 6:
                nb3Var.f405557h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
