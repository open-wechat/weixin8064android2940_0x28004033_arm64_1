package ug1;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class b extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f372777d;

    /* renamed from: e, reason: collision with root package name */
    public String f372778e;

    /* renamed from: f, reason: collision with root package name */
    public int f372779f;

    /* renamed from: g, reason: collision with root package name */
    public int f372780g;

    /* renamed from: h, reason: collision with root package name */
    public String f372781h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.BaseResponse, bVar.BaseResponse) && oy0.f.a(this.f372777d, bVar.f372777d) && oy0.f.a(this.f372778e, bVar.f372778e) && oy0.f.a(Integer.valueOf(this.f372779f), Integer.valueOf(bVar.f372779f)) && oy0.f.a(Integer.valueOf(this.f372780g), Integer.valueOf(bVar.f372780g)) && oy0.f.a(this.f372781h, bVar.f372781h);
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
            String str = this.f372777d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f372778e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f372779f);
            aVar.e(5, this.f372780g);
            String str3 = this.f372781h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f372777d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f372778e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f372779f) + gl5.a.e(5, this.f372780g);
            String str6 = this.f372781h;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        b bVar = (b) objArr[1];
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
                    bVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bVar.f372777d = aVar3.k(iIntValue);
                return 0;
            case 3:
                bVar.f372778e = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f372779f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bVar.f372780g = aVar3.g(iIntValue);
                return 0;
            case 6:
                bVar.f372781h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
