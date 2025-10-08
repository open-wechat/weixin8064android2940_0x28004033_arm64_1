package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class et extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398490d;

    /* renamed from: e, reason: collision with root package name */
    public String f398491e;

    /* renamed from: f, reason: collision with root package name */
    public String f398492f;

    /* renamed from: g, reason: collision with root package name */
    public String f398493g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f398494h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f398495i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof et)) {
            return false;
        }
        et etVar = (et) fVar;
        return oy0.f.a(this.BaseResponse, etVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398490d), Integer.valueOf(etVar.f398490d)) && oy0.f.a(this.f398491e, etVar.f398491e) && oy0.f.a(this.f398492f, etVar.f398492f) && oy0.f.a(this.f398493g, etVar.f398493g) && oy0.f.a(this.f398494h, etVar.f398494h) && oy0.f.a(Integer.valueOf(this.f398495i), Integer.valueOf(etVar.f398495i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398494h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398490d);
            String str = this.f398491e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f398492f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398493g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f398495i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398490d);
            String str4 = this.f398491e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f398492f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f398493g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            return i17 + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f398495i);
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
        et etVar = (et) objArr[1];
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
                    etVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                etVar.f398490d = aVar3.g(iIntValue);
                return 0;
            case 3:
                etVar.f398491e = aVar3.k(iIntValue);
                return 0;
            case 4:
                etVar.f398492f = aVar3.k(iIntValue);
                return 0;
            case 5:
                etVar.f398493g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pj0 pj0Var = new pj0();
                    if (bArr3 != null && bArr3.length > 0) {
                        pj0Var.parseFrom(bArr3);
                    }
                    etVar.f398494h.add(pj0Var);
                }
                return 0;
            case 7:
                etVar.f398495i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
