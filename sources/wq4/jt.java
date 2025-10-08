package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jt extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402680d;

    /* renamed from: e, reason: collision with root package name */
    public String f402681e;

    /* renamed from: f, reason: collision with root package name */
    public long f402682f;

    /* renamed from: g, reason: collision with root package name */
    public fl5.c f402683g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jt)) {
            return false;
        }
        jt jtVar = (jt) fVar;
        return oy0.f.a(this.BaseResponse, jtVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402680d), Integer.valueOf(jtVar.f402680d)) && oy0.f.a(this.f402681e, jtVar.f402681e) && oy0.f.a(Long.valueOf(this.f402682f), Long.valueOf(jtVar.f402682f)) && oy0.f.a(this.f402683g, jtVar.f402683g);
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
            aVar.e(2, this.f402680d);
            String str = this.f402681e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f402682f);
            fl5.c cVar = this.f402683g;
            if (cVar != null) {
                aVar.i(5, cVar.computeSize());
                this.f402683g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402680d);
            String str2 = this.f402681e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iH = i17 + gl5.a.h(4, this.f402682f);
            fl5.c cVar2 = this.f402683g;
            return cVar2 != null ? iH + gl5.a.i(5, cVar2.computeSize()) : iH;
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
        jt jtVar = (jt) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                jtVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jtVar.f402680d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jtVar.f402681e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jtVar.f402682f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            fl5.c cVar3 = new fl5.c();
            if (bArr2 != null && bArr2.length > 0) {
                cVar3.parseFrom(bArr2);
            }
            jtVar.f402683g = cVar3;
        }
        return 0;
    }
}
