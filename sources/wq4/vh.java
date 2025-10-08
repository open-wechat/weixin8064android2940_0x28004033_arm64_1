package wq4;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vh extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412512d;

    /* renamed from: e, reason: collision with root package name */
    public String f412513e;

    /* renamed from: f, reason: collision with root package name */
    public String f412514f;

    /* renamed from: g, reason: collision with root package name */
    public GoodsObject f412515g;

    /* renamed from: h, reason: collision with root package name */
    public long f412516h;

    /* renamed from: i, reason: collision with root package name */
    public int f412517i;

    /* renamed from: m, reason: collision with root package name */
    public int f412518m;

    /* renamed from: n, reason: collision with root package name */
    public String f412519n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) fVar;
        return oy0.f.a(this.BaseResponse, vhVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412512d), Integer.valueOf(vhVar.f412512d)) && oy0.f.a(this.f412513e, vhVar.f412513e) && oy0.f.a(this.f412514f, vhVar.f412514f) && oy0.f.a(this.f412515g, vhVar.f412515g) && oy0.f.a(Long.valueOf(this.f412516h), Long.valueOf(vhVar.f412516h)) && oy0.f.a(Integer.valueOf(this.f412517i), Integer.valueOf(vhVar.f412517i)) && oy0.f.a(Integer.valueOf(this.f412518m), Integer.valueOf(vhVar.f412518m)) && oy0.f.a(this.f412519n, vhVar.f412519n);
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
            aVar.e(2, this.f412512d);
            String str = this.f412513e;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f412514f;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            GoodsObject goodsObject = this.f412515g;
            if (goodsObject != null) {
                aVar.i(9, goodsObject.computeSize());
                this.f412515g.writeFields(aVar);
            }
            aVar.h(11, this.f412516h);
            aVar.e(14, this.f412517i);
            aVar.e(15, this.f412518m);
            String str3 = this.f412519n;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412512d);
            String str4 = this.f412513e;
            if (str4 != null) {
                i17 += gl5.a.j(7, str4);
            }
            String str5 = this.f412514f;
            if (str5 != null) {
                i17 += gl5.a.j(8, str5);
            }
            GoodsObject goodsObject2 = this.f412515g;
            if (goodsObject2 != null) {
                i17 += gl5.a.i(9, goodsObject2.computeSize());
            }
            int iH = i17 + gl5.a.h(11, this.f412516h) + gl5.a.e(14, this.f412517i) + gl5.a.e(15, this.f412518m);
            String str6 = this.f412519n;
            return str6 != null ? iH + gl5.a.j(21, str6) : iH;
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
        vh vhVar = (vh) objArr[1];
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
                vhVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            vhVar.f412512d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 7) {
            vhVar.f412513e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 8) {
            vhVar.f412514f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 9) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                GoodsObject goodsObject3 = new GoodsObject();
                if (bArr2 != null && bArr2.length > 0) {
                    goodsObject3.parseFrom(bArr2);
                }
                vhVar.f412515g = goodsObject3;
            }
            return 0;
        }
        if (iIntValue == 11) {
            vhVar.f412516h = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 21) {
            vhVar.f412519n = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 14) {
            vhVar.f412517i = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 15) {
            return -1;
        }
        vhVar.f412518m = aVar3.g(iIntValue);
        return 0;
    }
}
