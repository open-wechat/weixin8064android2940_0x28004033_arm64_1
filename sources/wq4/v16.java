package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v16 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412156d;

    /* renamed from: e, reason: collision with root package name */
    public int f412157e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412158f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f412159g;

    /* renamed from: h, reason: collision with root package name */
    public long f412160h;

    /* renamed from: i, reason: collision with root package name */
    public int f412161i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v16)) {
            return false;
        }
        v16 v16Var = (v16) fVar;
        return oy0.f.a(this.BaseResponse, v16Var.BaseResponse) && oy0.f.a(this.f412156d, v16Var.f412156d) && oy0.f.a(Integer.valueOf(this.f412157e), Integer.valueOf(v16Var.f412157e)) && oy0.f.a(this.f412158f, v16Var.f412158f) && oy0.f.a(Integer.valueOf(this.f412159g), Integer.valueOf(v16Var.f412159g)) && oy0.f.a(Long.valueOf(this.f412160h), Long.valueOf(v16Var.f412160h)) && oy0.f.a(Integer.valueOf(this.f412161i), Integer.valueOf(v16Var.f412161i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412158f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f412156d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412157e);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f412159g);
            aVar.h(6, this.f412160h);
            aVar.e(7, this.f412161i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f412156d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f412157e) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f412159g) + gl5.a.h(6, this.f412160h) + gl5.a.e(7, this.f412161i);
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
        v16 v16Var = (v16) objArr[1];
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
                    v16Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                v16Var.f412156d = aVar3.k(iIntValue);
                return 0;
            case 3:
                v16Var.f412157e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    t16 t16Var = new t16();
                    if (bArr3 != null && bArr3.length > 0) {
                        t16Var.parseFrom(bArr3);
                    }
                    v16Var.f412158f.add(t16Var);
                }
                return 0;
            case 5:
                v16Var.f412159g = aVar3.g(iIntValue);
                return 0;
            case 6:
                v16Var.f412160h = aVar3.i(iIntValue);
                return 0;
            case 7:
                v16Var.f412161i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
