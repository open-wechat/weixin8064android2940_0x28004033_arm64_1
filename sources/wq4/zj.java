package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zj extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416048d;

    /* renamed from: e, reason: collision with root package name */
    public int f416049e;

    /* renamed from: f, reason: collision with root package name */
    public int f416050f;

    /* renamed from: g, reason: collision with root package name */
    public String f416051g;

    /* renamed from: h, reason: collision with root package name */
    public int f416052h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zj)) {
            return false;
        }
        zj zjVar = (zj) fVar;
        return oy0.f.a(this.BaseRequest, zjVar.BaseRequest) && oy0.f.a(this.f416048d, zjVar.f416048d) && oy0.f.a(Integer.valueOf(this.f416049e), Integer.valueOf(zjVar.f416049e)) && oy0.f.a(Integer.valueOf(this.f416050f), Integer.valueOf(zjVar.f416050f)) && oy0.f.a(this.f416051g, zjVar.f416051g) && oy0.f.a(Integer.valueOf(this.f416052h), Integer.valueOf(zjVar.f416052h));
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
            com.tencent.mm.protobuf.g gVar = this.f416048d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f416049e);
            aVar.e(4, this.f416050f);
            String str = this.f416051g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f416052h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f416048d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(3, this.f416049e) + gl5.a.e(4, this.f416050f);
            String str2 = this.f416051g;
            if (str2 != null) {
                iE += gl5.a.j(5, str2);
            }
            return iE + gl5.a.e(6, this.f416052h);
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
        zj zjVar = (zj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    zjVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                zjVar.f416048d = aVar3.d(iIntValue);
                return 0;
            case 3:
                zjVar.f416049e = aVar3.g(iIntValue);
                return 0;
            case 4:
                zjVar.f416050f = aVar3.g(iIntValue);
                return 0;
            case 5:
                zjVar.f416051g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zjVar.f416052h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
